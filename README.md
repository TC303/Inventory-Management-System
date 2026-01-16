# Smart Inventory Management System

A comprehensive inventory management system built with Spring Boot 3.x and Java 17, featuring automated reordering, sales tracking, and supplier management.

## Features

- **Product Management**: Full CRUD operations for products with SKU tracking
- **Inventory Tracking**: Real-time inventory movements (IN, OUT, ADJUSTMENT, RETURN, DAMAGE)
- **Supplier Management**: Manage suppliers with lead time tracking
- **Purchase Orders**: Create and track purchase orders with multiple items
- **Sales Analytics**: Track sales data for demand forecasting
- **Automated Reordering**: Configurable reorder points and safety stock levels
- **Spring Security**: Role-based access control (ADMIN, USER)
- **Spring Batch**: Automated batch processing for inventory operations
- **PostgreSQL**: Robust database with connection pooling via HikariCP

## Technology Stack

- **Java 17**
- **Spring Boot 3.2.1**
- **Spring Data JPA**
- **Spring Security**
- **Spring Batch**
- **PostgreSQL**
- **Thymeleaf**
- **Lombok**
- **HikariCP**
- **Maven**

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- PostgreSQL 12+
- Git

## Database Setup

1. Install PostgreSQL if not already installed

2. Create a new database:
```sql
CREATE DATABASE inventory_db;
```

3. Update database credentials in `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/inventory_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```

## Installation

1. Clone the repository:
```bash
git clone https://github.com/TC303/Project-Smart-Inventory-Management-System-with-Rule-Based-Forecasting.git
cd Java_inventory_management
```

2. Build the project:
```bash
mvn clean install
```

3. Run the application:
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## Default Credentials

- **Admin User**:
  - Username: `admin`
  - Password: `admin123`
  - Roles: ADMIN, USER

- **Regular User**:
  - Username: `user`
  - Password: `user123`
  - Roles: USER

## Database Schema

### Products Table
- `id`: Primary key
- `sku`: Unique product identifier
- `name`: Product name
- `description`: Product description
- `unit_price`: Price per unit
- `current_stock`: Current inventory level
- `reorder_point`: Minimum stock level before reordering
- `safety_stock`: Buffer stock for demand variability
- `lead_time_days`: Days to receive new stock

### Inventory Movements Table
- Tracks all inventory changes (IN, OUT, ADJUSTMENT, RETURN, DAMAGE)
- Links to products with foreign key
- Includes timestamp and reference numbers

### Suppliers Table
- `id`: Primary key
- `name`: Supplier name
- `contact_info`: Contact details
- `email`: Email address
- `phone`: Phone number
- `average_lead_time_days`: Average delivery time

### Purchase Orders Table
- `id`: Primary key
- `supplier_id`: Reference to supplier
- `order_date`: Date of order
- `expected_delivery`: Expected delivery date
- `status`: Order status (DRAFT, PENDING, APPROVED, ORDERED, RECEIVED, CANCELLED)
- `total_amount`: Total order amount
- `approved_by`: Approver name

### Purchase Order Items Table
- Links products to purchase orders
- Includes quantity and unit price

### Sales Data Table
- Tracks daily sales for demand forecasting
- Links to products

### Reorder Configurations Table
- Product-specific reorder settings
- Moving average calculation parameters
- Safety stock multipliers
- Min/max order quantities

## API Endpoints

### Products API

- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID
- `GET /api/products/sku/{sku}` - Get product by SKU
- `GET /api/products/search?name={name}` - Search products by name
- `GET /api/products/below-reorder-point` - Get products needing reorder
- `GET /api/products/below-safety-stock` - Get products below safety stock
- `GET /api/products/low-stock-count` - Count products below reorder point
- `POST /api/products` - Create new product (ADMIN only)
- `PUT /api/products/{id}` - Update product (ADMIN only)
- `PATCH /api/products/{id}/stock?quantity={qty}` - Update stock (ADMIN only)
- `DELETE /api/products/{id}` - Delete product (ADMIN only)

## Project Structure

```
src/main/java/com/inventory/management/
├── batch/              # Spring Batch jobs
├── config/             # Configuration classes
│   ├── BatchConfig.java
│   ├── DatabaseConfig.java
│   └── WebConfig.java
├── controller/         # REST controllers
│   └── ProductController.java
├── dto/                # Data Transfer Objects
│   └── ProductDTO.java
├── model/              # JPA entities
│   ├── Product.java
│   ├── InventoryMovement.java
│   ├── Supplier.java
│   ├── PurchaseOrder.java
│   ├── PurchaseOrderItem.java
│   ├── SalesData.java
│   └── ReorderConfiguration.java
├── repository/         # JPA repositories
│   ├── ProductRepository.java
│   ├── InventoryMovementRepository.java
│   ├── SupplierRepository.java
│   ├── PurchaseOrderRepository.java
│   ├── PurchaseOrderItemRepository.java
│   ├── SalesDataRepository.java
│   └── ReorderConfigurationRepository.java
├── security/           # Security configuration
│   └── SecurityConfig.java
├── service/            # Business logic
│   └── ProductService.java
└── InventoryManagementApplication.java

src/main/resources/
├── application.properties
├── schema.sql          # Database schema
├── data.sql            # Sample data
├── static/             # Static resources
└── templates/          # Thymeleaf templates
```

## Configuration

### Connection Pool (HikariCP)
The application uses HikariCP for database connection pooling with the following default settings:
- Maximum pool size: 10
- Minimum idle: 5
- Connection timeout: 20 seconds
- Idle timeout: 5 minutes
- Max lifetime: 20 minutes

### Security
- Form-based authentication
- Role-based access control
- CSRF protection enabled
- BCrypt password encoding

## Development

### Adding New Entities

1. Create entity class in `model` package
2. Create repository interface in `repository` package
3. Create service class in `service` package
4. Create controller in `controller` package
5. Update `schema.sql` if needed

### Running Tests

```bash
mvn test
```

## Future Enhancements

- [ ] Advanced reporting and analytics dashboard
- [ ] Real-time notifications for low stock
- [ ] Barcode scanning integration
- [ ] Mobile application
- [ ] Multi-warehouse support
- [ ] Automated demand forecasting with ML
- [ ] Integration with e-commerce platforms
- [ ] Advanced batch processing for automated reordering

## License

This project is licensed under the MIT License.

## Support

For issues and questions, please open an issue in the repository.

## Authors

Smart Inventory Management System Development Team
