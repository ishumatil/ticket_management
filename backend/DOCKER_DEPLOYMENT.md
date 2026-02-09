# Docker Deployment Guide

Complete guide for deploying the Ticket Management API using Docker.

## 📋 Table of Contents

- [Prerequisites](#prerequisites)
- [Quick Start](#quick-start)
- [Docker Files Overview](#docker-files-overview)
- [Local Deployment](#local-deployment)
- [Cloud Deployment](#cloud-deployment)
- [Configuration](#configuration)
- [Troubleshooting](#troubleshooting)

## Prerequisites

### Required Software

1. **Docker Desktop** (Recommended)
   - **Windows**: [Download Docker Desktop](https://docs.docker.com/desktop/install/windows-install/)
   - **Mac**: [Download Docker Desktop](https://docs.docker.com/desktop/install/mac-install/)
   - **Linux**: [Install Docker Engine](https://docs.docker.com/engine/install/)

2. **Docker Compose** (Included in Docker Desktop)
   - Verify installation: `docker-compose --version`

### System Requirements

- **RAM**: Minimum 4GB available
- **Disk Space**: 2GB free space
- **OS**: Windows 10+, macOS 10.15+, or Linux

## Quick Start

### Option 1: Using Automated Script (Recommended)

#### Windows
```bash
cd backend
docker-deploy.bat
```

#### Mac/Linux
```bash
cd backend
chmod +x docker-deploy.sh
./docker-deploy.sh
```

### Option 2: Manual Docker Commands

```bash
# Navigate to backend directory
cd backend

# Build the Docker image
docker-compose build

# Start the container
docker-compose up -d

# View logs
docker-compose logs -f
```

### Access Your Application

Once deployed, access these URLs:

- **API Base**: http://localhost:8080
- **Swagger UI**: http://localhost:8080/swagger-ui/index.html
- **API Docs**: http://localhost:8080/v3/api-docs
- **Health Check**: http://localhost:8080/api/events

## Docker Files Overview

### 1. Dockerfile

Multi-stage build for optimal image size:

**Stage 1 - Build**:
- Uses Maven to compile and package the application
- Downloads dependencies
- Creates the JAR file

**Stage 2 - Runtime**:
- Uses lightweight JRE (Alpine Linux)
- Copies only the JAR file
- Runs as non-root user for security
- Total image size: ~200MB

### 2. docker-compose.yml

Orchestrates the application:
- Defines the backend service
- Sets up networking
- Configures volumes for data persistence
- Includes health checks
- Optional PostgreSQL database configuration

### 3. .dockerignore

Excludes unnecessary files from Docker build:
- IDE configurations
- Documentation files
- Git files
- Local test data

## Local Deployment

### Step-by-Step Instructions

#### 1. Clone the Repository

```bash
git clone https://github.com/ishumatil/ticket_management.git
cd ticket_management/backend
```

#### 2. Build the Docker Image

```bash
docker-compose build
```

This will:
- Download the base Java image
- Install Maven
- Download dependencies
- Compile the application
- Create a production-ready image

**Expected time**: 5-10 minutes (first build)

#### 3. Start the Container

```bash
docker-compose up -d
```

The `-d` flag runs containers in detached mode (background).

#### 4. Verify Deployment

Check container status:
```bash
docker-compose ps
```

View logs:
```bash
docker-compose logs -f backend
```

Look for this line in logs:
```
Started EventApplication in X.XXX seconds
```

#### 5. Test the API

```bash
# Test with curl
curl http://localhost:8080/api/events

# Create a test event
curl -X POST http://localhost:8080/api/events \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Docker Test Event",
    "date": "2026-12-31",
    "location": "Container City"
  }'
```

### Managing the Container

#### View Logs
```bash
# Follow logs
docker-compose logs -f

# View last 100 lines
docker-compose logs --tail=100

# View specific service logs
docker-compose logs backend
```

#### Stop the Application
```bash
docker-compose down
```

#### Restart the Application
```bash
docker-compose restart
```

#### Rebuild After Code Changes
```bash
docker-compose down
docker-compose build --no-cache
docker-compose up -d
```

#### Access Container Shell
```bash
docker-compose exec backend sh
```

## Cloud Deployment

### Deploy to Any Docker-Compatible Platform

#### 1. Render

**Using Dockerfile**:

1. Sign up at [render.com](https://render.com)
2. Create new "Web Service"
3. Connect your GitHub repository
4. Configure:
   - **Root Directory**: `backend`
   - **Docker Command**: Leave empty (uses Dockerfile)
   - **Instance Type**: Free

Render will automatically detect and use your Dockerfile.

#### 2. Railway

**Using Docker**:

1. Sign up at [railway.app](https://railway.app)
2. Create new project from GitHub
3. Select your repository
4. Railway auto-detects Dockerfile
5. Set Root Directory: `backend`
6. Deploy automatically

#### 3. Google Cloud Run

**Deploy with one command**:

```bash
# Build and push to Google Container Registry
gcloud builds submit --tag gcr.io/PROJECT_ID/ticket-management-api

# Deploy to Cloud Run
gcloud run deploy ticket-management-api \
  --image gcr.io/PROJECT_ID/ticket-management-api \
  --platform managed \
  --region us-central1 \
  --allow-unauthenticated
```

#### 4. AWS Elastic Container Service (ECS)

1. **Build and push to Amazon ECR**:
```bash
# Authenticate Docker to ECR
aws ecr get-login-password --region us-east-1 | docker login --username AWS --password-stdin ACCOUNT_ID.dkr.ecr.us-east-1.amazonaws.com

# Build image
docker build -t ticket-management-api .

# Tag image
docker tag ticket-management-api:latest ACCOUNT_ID.dkr.ecr.us-east-1.amazonaws.com/ticket-management-api:latest

# Push to ECR
docker push ACCOUNT_ID.dkr.ecr.us-east-1.amazonaws.com/ticket-management-api:latest
```

2. **Create ECS Service** using AWS Console or CLI

#### 5. Azure Container Instances

```bash
# Login to Azure
az login

# Create resource group
az group create --name ticket-management-rg --location eastus

# Build and push to Azure Container Registry
az acr build --registry myregistry --image ticket-management-api:latest .

# Deploy to Azure Container Instances
az container create \
  --resource-group ticket-management-rg \
  --name ticket-management-api \
  --image myregistry.azurecr.io/ticket-management-api:latest \
  --dns-name-label ticket-mgmt-api \
  --ports 8080
```

#### 6. DigitalOcean App Platform

1. Push code to GitHub
2. Create new App in DigitalOcean
3. Select your repository
4. Choose "Dockerfile" as build method
5. Set HTTP port: 8080
6. Deploy

#### 7. Heroku Container Registry

```bash
# Login to Heroku Container Registry
heroku container:login

# Create Heroku app
heroku create ticket-management-api

# Push Docker image
heroku container:push web -a ticket-management-api

# Release the image
heroku container:release web -a ticket-management-api

# Open the app
heroku open -a ticket-management-api
```

## Configuration

### Environment Variables

Configure the application using environment variables in `docker-compose.yml`:

```yaml
environment:
  - SPRING_PROFILES_ACTIVE=prod
  - PORT=8080
  - JAVA_OPTS=-Xmx512m -Xms256m
  - DB_PASSWORD=your_secure_password
```

### Using PostgreSQL Instead of H2

1. **Uncomment PostgreSQL service** in `docker-compose.yml`

2. **Update backend environment**:
```yaml
backend:
  environment:
    - SPRING_PROFILES_ACTIVE=prod
    - SPRING_DATASOURCE_URL=jdbc:postgresql://postgres:5432/ticketdb
    - SPRING_DATASOURCE_USERNAME=ticketuser
    - SPRING_DATASOURCE_PASSWORD=ticketpass
```

3. **Update application-prod.properties**:
```properties
spring.datasource.url=${SPRING_DATASOURCE_URL}
spring.datasource.username=${SPRING_DATASOURCE_USERNAME}
spring.datasource.password=${SPRING_DATASOURCE_PASSWORD}
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
```

4. **Restart containers**:
```bash
docker-compose down
docker-compose up -d
```

### Custom Port

Change the port mapping in `docker-compose.yml`:

```yaml
ports:
  - "9090:8080"  # External:Internal
```

Access at: http://localhost:9090

### Memory Limits

Limit container memory usage:

```yaml
backend:
  deploy:
    resources:
      limits:
        memory: 1G
      reservations:
        memory: 512M
```

## Data Persistence

### H2 Database Persistence

Data is automatically persisted in a Docker volume:

```bash
# List volumes
docker volume ls

# Inspect volume
docker volume inspect backend_h2-data

# Backup data
docker run --rm -v backend_h2-data:/data -v $(pwd):/backup alpine tar czf /backup/h2-backup.tar.gz /data

# Restore data
docker run --rm -v backend_h2-data:/data -v $(pwd):/backup alpine tar xzf /backup/h2-backup.tar.gz -C /
```

### PostgreSQL Persistence

PostgreSQL data is stored in `postgres-data` volume.

**Backup**:
```bash
docker-compose exec postgres pg_dump -U ticketuser ticketdb > backup.sql
```

**Restore**:
```bash
docker-compose exec -T postgres psql -U ticketuser ticketdb < backup.sql
```

## Troubleshooting

### Container Won't Start

**Check logs**:
```bash
docker-compose logs backend
```

**Common issues**:
- Port 8080 already in use
  - Solution: Stop other services or change port
- Insufficient memory
  - Solution: Increase Docker memory limit
- Build failed
  - Solution: Run `docker-compose build --no-cache`

### API Not Responding

**Check container status**:
```bash
docker-compose ps
```

**Verify health**:
```bash
docker-compose exec backend curl http://localhost:8080/api/events
```

**Restart container**:
```bash
docker-compose restart backend
```

### Out of Memory

**Increase Java heap size**:
```yaml
environment:
  - JAVA_OPTS=-Xmx1024m -Xms512m
```

**Increase Docker memory limit** in Docker Desktop settings.

### Build Takes Too Long

**Use build cache**:
```bash
docker-compose build
```

**Clear cache and rebuild**:
```bash
docker system prune -a
docker-compose build --no-cache
```

### Database Connection Issues

**Check database container**:
```bash
docker-compose logs postgres
```

**Verify network**:
```bash
docker network ls
docker network inspect backend_ticket-network
```

### Permission Denied Errors

**On Linux**, you might need to use sudo:
```bash
sudo docker-compose up -d
```

Or add your user to docker group:
```bash
sudo usermod -aG docker $USER
```
Then log out and back in.

## Docker Commands Reference

### Basic Commands

```bash
# Build image
docker-compose build

# Start containers
docker-compose up -d

# Stop containers
docker-compose down

# View logs
docker-compose logs -f

# List containers
docker-compose ps

# Restart service
docker-compose restart backend

# Execute command in container
docker-compose exec backend sh
```

### Advanced Commands

```bash
# Scale service (multiple instances)
docker-compose up -d --scale backend=3

# Remove volumes
docker-compose down -v

# Rebuild without cache
docker-compose build --no-cache

# Pull latest images
docker-compose pull

# View resource usage
docker stats

# Inspect service
docker-compose config
```

### Cleaning Up

```bash
# Remove stopped containers
docker container prune

# Remove unused images
docker image prune -a

# Remove unused volumes
docker volume prune

# Remove everything
docker system prune -a --volumes
```

## Best Practices

### Development

1. Use `docker-compose` for local development
2. Mount source code as volume for hot reload (optional)
3. Use `.env` file for environment variables
4. Keep Dockerfile optimized with multi-stage builds

### Production

1. Use specific image tags, not `latest`
2. Run as non-root user (already configured)
3. Set resource limits
4. Use secrets management for sensitive data
5. Implement proper logging
6. Set up monitoring and alerts
7. Regular security updates
8. Use managed databases for production

## Performance Optimization

### Image Size

Current optimizations:
- Multi-stage build: ~200MB
- Alpine base image
- Only JRE (not full JDK)
- Dependency caching

### Runtime Performance

1. **JVM Tuning**:
```yaml
JAVA_OPTS: "-XX:+UseContainerSupport -XX:MaxRAMPercentage=75.0"
```

2. **Health Checks**:
```yaml
healthcheck:
  interval: 30s
  timeout: 10s
  retries: 3
```

3. **Restart Policy**:
```yaml
restart: unless-stopped
```

## Security Considerations

✅ **Implemented**:
- Non-root user
- Multi-stage build (smaller attack surface)
- Health checks
- Resource limits

⚠️ **Additional Recommendations**:
- Scan images for vulnerabilities: `docker scan ticket-management-api`
- Use secrets for sensitive data
- Enable TLS/HTTPS in production
- Regular security updates
- Network isolation
- Read-only file system where possible

## Monitoring

### View Resource Usage

```bash
# Real-time stats
docker stats

# Container processes
docker-compose top
```

### Log Management

```bash
# Follow logs
docker-compose logs -f

# Last 100 lines
docker-compose logs --tail=100

# Logs since timestamp
docker-compose logs --since 2024-01-01T00:00:00
```

### Integration with Monitoring Tools

- **Prometheus**: Add Spring Boot Actuator
- **Grafana**: Visualize metrics
- **ELK Stack**: Centralized logging
- **Datadog**: Full observability

## Next Steps

1. ✅ Deploy locally with Docker
2. ✅ Test all API endpoints
3. 🔄 Deploy to cloud platform
4. 📊 Set up monitoring
5. 🔒 Implement security measures
6. 🚀 Set up CI/CD pipeline

## Additional Resources

- [Docker Documentation](https://docs.docker.com/)
- [Docker Compose Documentation](https://docs.docker.com/compose/)
- [Spring Boot Docker Guide](https://spring.io/guides/topicals/spring-boot-docker/)
- [Docker Best Practices](https://docs.docker.com/develop/dev-best-practices/)

---

**Ready to deploy!** 🐳

For questions or issues, please create an issue in the GitHub repository.
