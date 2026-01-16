# Quick Start Guide

## Prerequisites Check

Before running the application, ensure you have:

1. ✅ Java 17 installed
   ```bash
   java -version
   ```

2. ✅ Maven installed
   ```bash
   mvn -version
   ```

3. ✅ PostgreSQL installed and running
   ```bash
   psql --version
   ```

## Step-by-Step Setup

### 1. Create PostgreSQL Database

```sql
-- Connect to PostgreSQL
psql -U postgres

-- Create database
CREATE DATABASE inventory_db;

-- Verify database creation
\l

-- Exit
\q
```

### 2. Update Database Configuration

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/inventory_db
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

### 3. Build the Project

```bash
cd Java_inventory_management
mvn clean install
```

### 4. Run the Application

```bash
mvn spring-boot:run
```

Or run the JAR file:

```bash
java -jar target/smart-inventory-management-1.0.0.jar
```

### 5. Access the Application

- **Web Interface**: http://localhost:8080
- **Login Page**: http://localhost:8080/login
- **Dashboard**: http://localhost:8080/dashboard

### 6. Test Credentials

**Admin User:**
- Username: `admin`
- Password: `admin123`
- Roles: ADMIN, USER

**Regular User:**
- Username: `user`
- Password: `user123`
- Roles: USER

## Testing the API

### Using cURL

```bash
# Get all products
curl -u admin:admin123 http://localhost:8080/api/products

# Get products below reorder point
curl -u admin:admin123 http://localhost:8080/api/products/below-reorder-point

# Create a new product (Admin only)
curl -u admin:admin123 -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "sku": "PROD-006",
    "name": "New Product",
    "description": "Product description",
    "unitPrice": 99.99,
    "currentStock": 100,
    "reorderPoint": 30,
    "safetyStock": 10,
    "leadTimeDays": 5
  }'
```

### Using Postman

1. Import the base URL: `http://localhost:8080`
2. Set authentication:
   - Type: Basic Auth
   - Username: admin
   - Password: admin123
3. Test endpoints from the API documentation

## Verify Installation

Check that all tables were created:

```sql
-- Connect to the database
psql -U postgres -d inventory_db

-- List all tables
\dt

-- View products table structure
\d products

-- Check sample data
SELECT * FROM products;
SELECT * FROM suppliers;
```

## Common Issues

### Issue 1: Port 8080 Already in Use

Change the port in `application.properties`:
```properties
server.port=8081
```

### Issue 2: PostgreSQL Connection Failed

Verify PostgreSQL is running:
```bash
# Windows
pg_ctl status

# Linux/Mac
sudo systemctl status postgresql
```

### Issue 3: Database Not Found

Ensure the database exists:
```sql
CREATE DATABASE inventory_db;
```

### Issue 4: Authentication Failed

Check credentials in application.properties match your PostgreSQL user.

## Next Steps

1. ✅ Explore the REST API endpoints
2. ✅ Create products, suppliers, and purchase orders
3. ✅ Test inventory movements
4. ✅ Review the Spring Batch job for automated checks
5. ✅ Customize the application for your needs

## Development Mode

For development with auto-reload:

```bash
mvn spring-boot:run -Dspring-boot.run.jvmArguments="-Dspring.devtools.restart.enabled=true"
```

## Production Deployment

1. Build production JAR:
   ```bash
   mvn clean package -DskipTests
   ```

2. Run with production profile:
   ```bash
   java -jar target/smart-inventory-management-1.0.0.jar --spring.profiles.active=prod
   ```

3. Consider:
   - Use environment variables for sensitive data
   - Enable HTTPS
   - Configure proper database connection pooling
   - Set up logging and monitoring
   - Use a reverse proxy (nginx/Apache)

## Support

For issues or questions:
- Check the README.md file
- Review application logs in the console
- Check PostgreSQL logs

## Project Structure Overview

```
Java_inventory_management/
├── src/
│   ├── main/
│   │   ├── java/com/inventory/management/
│   │   │   ├── batch/              # Batch processing jobs
│   │   │   ├── config/             # Configuration classes
│   │   │   ├── controller/         # REST controllers
│   │   │   ├── dto/                # Data Transfer Objects
│   │   │   ├── model/              # JPA entities
│   │   │   ├── repository/         # Data repositories
│   │   │   ├── security/           # Security config
│   │   │   └── service/            # Business logic
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── schema.sql
│   │       ├── data.sql
│   │       └── templates/          # Thymeleaf templates
│   └── test/                       # Test classes
├── pom.xml                         # Maven configuration
└── README.md                       # Documentation
```

Happy coding! 🚀
