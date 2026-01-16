# Deployment Checklist

## Pre-Deployment Verification

### Environment Setup
- [ ] Java 17 installed and verified (`java -version`)
- [ ] Maven 3.6+ installed and verified (`mvn -version`)
- [ ] PostgreSQL 12+ installed and running
- [ ] Git installed (for version control)

### Database Setup
- [ ] PostgreSQL server running
- [ ] Database `inventory_db` created
- [ ] Database credentials updated in application.properties
- [ ] Test database connection
- [ ] Schema successfully created (check with `\dt` in psql)
- [ ] Sample data loaded (optional)

### Application Configuration
- [ ] Review `application.properties`
- [ ] Update database URL, username, password
- [ ] Configure server port (default 8080)
- [ ] Review security settings
- [ ] Configure logging levels
- [ ] Set batch job schedule if needed

### Build and Test
- [ ] Run `mvn clean install` successfully
- [ ] Run `mvn test` - all tests pass
- [ ] Review build warnings and errors
- [ ] Check target/ directory for generated JAR

## Deployment Steps

### Local Development
- [ ] Run `mvn spring-boot:run`
- [ ] Verify application starts without errors
- [ ] Check console for startup messages
- [ ] Access http://localhost:8080
- [ ] Login with default credentials
- [ ] Verify dashboard loads

### API Testing
- [ ] Test GET /api/products (should return empty or sample data)
- [ ] Test authentication with cURL or Postman
- [ ] Create a test product via POST /api/products
- [ ] Verify product creation
- [ ] Test product search functionality
- [ ] Test low stock endpoints
- [ ] Verify role-based access control

### Database Verification
```sql
-- Connect to database
psql -U postgres -d inventory_db

-- Verify tables exist
\dt

-- Check table structures
\d products
\d inventory_movements
\d suppliers
\d purchase_orders
\d purchase_order_items
\d sales_data
\d reorder_configurations

-- Verify sample data
SELECT COUNT(*) FROM products;
SELECT COUNT(*) FROM suppliers;

-- Test queries
SELECT * FROM products WHERE current_stock <= reorder_point;
```

### Security Verification
- [ ] Cannot access /api/* without authentication
- [ ] Admin user can access all endpoints
- [ ] Regular user has limited access
- [ ] POST/PUT/DELETE require ADMIN role
- [ ] Login page is accessible
- [ ] Logout functionality works
- [ ] CSRF protection enabled

### Performance Testing
- [ ] Monitor database connection pool
- [ ] Check query performance with EXPLAIN
- [ ] Test concurrent API requests
- [ ] Monitor memory usage
- [ ] Check application logs for errors

## Production Deployment

### Security Hardening
- [ ] Change default passwords
- [ ] Use environment variables for sensitive data
- [ ] Enable HTTPS/TLS
- [ ] Configure firewall rules
- [ ] Disable H2 console in production
- [ ] Remove test credentials
- [ ] Set secure cookie flags
- [ ] Configure CORS properly

### Configuration Updates
```properties
# Production application.properties
spring.jpa.hibernate.ddl-auto=validate
spring.sql.init.mode=never
spring.jpa.show-sql=false
logging.level.root=WARN
logging.level.com.inventory.management=INFO
```

### Database Setup (Production)
- [ ] Use separate production database
- [ ] Configure backups
- [ ] Set up database monitoring
- [ ] Configure read replicas if needed
- [ ] Optimize PostgreSQL settings
- [ ] Set up connection pooling limits
- [ ] Configure database SSL

### Application Deployment
- [ ] Build production JAR: `mvn clean package -DskipTests`
- [ ] Copy JAR to server
- [ ] Create systemd service (Linux)
- [ ] Configure reverse proxy (nginx/Apache)
- [ ] Set up load balancer if needed
- [ ] Configure application monitoring
- [ ] Set up log aggregation

### Sample systemd Service (Linux)
```ini
[Unit]
Description=Smart Inventory Management System
After=postgresql.service

[Service]
Type=simple
User=inventory
WorkingDirectory=/opt/inventory
ExecStart=/usr/bin/java -jar /opt/inventory/smart-inventory-management-1.0.0.jar
Restart=always
RestartSec=10

[Install]
WantedBy=multi-user.target
```

### Nginx Configuration Sample
```nginx
server {
    listen 80;
    server_name inventory.example.com;

    location / {
        proxy_pass http://localhost:8080;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto $scheme;
    }
}
```

### Monitoring Setup
- [ ] Set up application metrics (Actuator)
- [ ] Configure health checks
- [ ] Set up alerting (email/Slack)
- [ ] Monitor disk space
- [ ] Monitor database connections
- [ ] Set up log rotation
- [ ] Configure error tracking (Sentry/Bugsnag)

### Backup Strategy
- [ ] Database backup schedule
- [ ] Application configuration backup
- [ ] Test restore procedures
- [ ] Document backup locations
- [ ] Set retention policies

## Post-Deployment

### Verification
- [ ] Application is accessible via domain
- [ ] HTTPS is working
- [ ] All API endpoints respond correctly
- [ ] Database queries are performing well
- [ ] Logs are being written correctly
- [ ] Monitoring is active
- [ ] Alerts are configured

### Documentation
- [ ] Update API documentation
- [ ] Document deployment process
- [ ] Create runbooks for common issues
- [ ] Document backup/restore procedures
- [ ] Create user guide
- [ ] Document configuration options

### Training
- [ ] Train administrators
- [ ] Train end users
- [ ] Provide API documentation to developers
- [ ] Set up support channels

## Maintenance

### Regular Tasks
- [ ] Monitor application logs daily
- [ ] Check database performance weekly
- [ ] Review security alerts
- [ ] Update dependencies monthly
- [ ] Test backup restoration quarterly
- [ ] Review and optimize queries
- [ ] Monitor disk space
- [ ] Check for security updates

### Scaling Considerations
- [ ] Monitor response times
- [ ] Track concurrent users
- [ ] Plan for database growth
- [ ] Consider caching strategy
- [ ] Plan for horizontal scaling
- [ ] Optimize database indexes

## Troubleshooting

### Common Issues

1. **Application won't start**
   - Check Java version
   - Verify database is accessible
   - Check application.properties
   - Review logs in console

2. **Database connection errors**
   - Verify PostgreSQL is running
   - Check credentials
   - Verify network connectivity
   - Check connection pool settings

3. **Authentication issues**
   - Verify user credentials
   - Check Spring Security configuration
   - Review session settings

4. **Performance issues**
   - Check database indexes
   - Review query performance
   - Monitor connection pool
   - Check application memory

### Log Files to Monitor
- Application logs: `logs/application.log`
- PostgreSQL logs: `/var/log/postgresql/`
- System logs: `/var/log/syslog`

### Health Checks
```bash
# Application health
curl http://localhost:8080/actuator/health

# Database connection
psql -U inventory_user -d inventory_db -c "SELECT 1"

# Check running processes
ps aux | grep java
```

## Rollback Plan

If issues occur after deployment:

1. **Immediate Actions**
   - [ ] Stop the application
   - [ ] Restore previous version
   - [ ] Verify database integrity
   - [ ] Restore from backup if needed

2. **Investigation**
   - [ ] Review error logs
   - [ ] Identify root cause
   - [ ] Document the issue
   - [ ] Create fix plan

3. **Recovery**
   - [ ] Apply fixes
   - [ ] Test in staging
   - [ ] Deploy fixed version
   - [ ] Verify functionality

## Contact Information

- **Application Support**: [Your Email]
- **Database Admin**: [DBA Email]
- **System Admin**: [SysAdmin Email]
- **Emergency Contact**: [Phone Number]

## Sign-off

- [ ] Development Team Approved
- [ ] QA Team Verified
- [ ] Security Review Complete
- [ ] Database Admin Approved
- [ ] DevOps Team Ready
- [ ] Stakeholders Notified

---

**Deployment Date**: _____________
**Deployed By**: _____________
**Version**: 1.0.0
**Environment**: _____________
