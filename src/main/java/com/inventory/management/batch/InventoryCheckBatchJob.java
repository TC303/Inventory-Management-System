package com.inventory.management.batch;

import com.inventory.management.model.Product;
import com.inventory.management.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.support.ListItemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

import java.util.List;

/**
 * Batch job to check inventory levels and identify products needing reorder
 */
@Configuration
@RequiredArgsConstructor
@Slf4j
public class InventoryCheckBatchJob {

    private final ProductRepository productRepository;

    @Bean
    public Job inventoryCheckJob(JobRepository jobRepository, Step inventoryCheckStep) {
        return new JobBuilder("inventoryCheckJob", jobRepository)
                .incrementer(new RunIdIncrementer())
                .flow(inventoryCheckStep)
                .end()
                .build();
    }

    @Bean
    public Step inventoryCheckStep(
            JobRepository jobRepository,
            PlatformTransactionManager transactionManager,
            ItemReader<Product> inventoryReader,
            ItemProcessor<Product, Product> inventoryProcessor,
            ItemWriter<Product> inventoryWriter) {

        return new StepBuilder("inventoryCheckStep", jobRepository)
                .<Product, Product>chunk(10, transactionManager)
                .reader(inventoryReader)
                .processor(inventoryProcessor)
                .writer(inventoryWriter)
                .build();
    }

    @Bean
    public ItemReader<Product> inventoryReader() {
        List<Product> products = productRepository.findAll();
        log.info("Reading {} products for inventory check", products.size());
        return new ListItemReader<>(products);
    }

    @Bean
    public ItemProcessor<Product, Product> inventoryProcessor() {
        return product -> {
            if (product.getCurrentStock() <= product.getReorderPoint()) {
                log.warn("Product {} (SKU: {}) is below reorder point. Current: {}, Reorder Point: {}",
                        product.getName(), product.getSku(),
                        product.getCurrentStock(), product.getReorderPoint());
                return product;
            }
            return null; // Skip products that don't need attention
        };
    }

    @Bean
    public ItemWriter<Product> inventoryWriter() {
        return items -> {
            if (!items.isEmpty()) {
                log.info("Found {} products needing reorder:", items.size());
                items.forEach(product ->
                        log.info("  - {} (SKU: {}) - Current Stock: {}, Reorder Point: {}",
                                product.getName(), product.getSku(),
                                product.getCurrentStock(), product.getReorderPoint())
                );
            } else {
                log.info("All products have sufficient stock");
            }
        };
    }
}
