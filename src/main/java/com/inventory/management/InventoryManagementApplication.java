package com.inventory.management;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class InventoryManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryManagementApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("Smart Inventory Management System Started");
        System.out.println("========================================");
        System.out.println("Access the application at: http://localhost:8080");
        System.out.println("Default credentials:");
        System.out.println("  Admin - Username: admin, Password: admin123");
        System.out.println("  User  - Username: user,  Password: user123");
        System.out.println("========================================\n");
    }
}
