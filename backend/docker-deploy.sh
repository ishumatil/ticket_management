#!/bin/bash

# Docker Deployment Script for Ticket Management API

echo "🚀 Starting Ticket Management API Deployment with Docker..."

# Check if Docker is installed
if ! command -v docker &> /dev/null; then
    echo "❌ Docker is not installed. Please install Docker first."
    echo "Visit: https://docs.docker.com/get-docker/"
    exit 1
fi

# Check if Docker is running
if ! docker info &> /dev/null; then
    echo "❌ Docker is not running. Please start Docker."
    exit 1
fi

echo "✅ Docker is installed and running"

# Stop and remove existing containers
echo "🧹 Cleaning up existing containers..."
docker-compose down

# Remove old images (optional - uncomment to force rebuild)
# docker rmi ticket-management-api 2>/dev/null || true

# Build and start the containers
echo "🔨 Building Docker image..."
docker-compose build

echo "🚀 Starting containers..."
docker-compose up -d

# Wait for the application to start
echo "⏳ Waiting for application to start..."
sleep 10

# Check if the container is running
if docker-compose ps | grep -q "Up"; then
    echo "✅ Application is running!"
    echo ""
    echo "📍 API URL: http://localhost:8080"
    echo "📚 Swagger UI: http://localhost:8080/swagger-ui/index.html"
    echo "📖 API Docs: http://localhost:8080/v3/api-docs"
    echo ""
    echo "🔍 View logs: docker-compose logs -f"
    echo "🛑 Stop application: docker-compose down"
    echo ""

    # Test the API
    echo "🧪 Testing API..."
    sleep 5
    if curl -s http://localhost:8080/api/events > /dev/null 2>&1; then
        echo "✅ API is responding!"
    else
        echo "⚠️  API might still be starting up. Check logs with: docker-compose logs -f"
    fi
else
    echo "❌ Failed to start the application"
    echo "Check logs with: docker-compose logs"
    exit 1
fi
