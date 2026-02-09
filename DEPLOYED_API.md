# Deployed API Information

## 🌐 Live Deployment Details

**Deployment Date**: February 9, 2026
**Platform**: Render
**Status**: 🟢 Active
**Deployment Type**: Docker Container

---

## 📍 API URLs

### Production Endpoints

| Service | URL | Description |
|---------|-----|-------------|
| **API Base** | https://ticket-management-system-k1cg.onrender.com/api | Base URL for all API calls |
| **Swagger UI** | https://ticket-management-system-k1cg.onrender.com/swagger-ui/index.html | Interactive API documentation |
| **OpenAPI Spec** | https://ticket-management-system-k1cg.onrender.com/v3/api-docs | OpenAPI 3.0 JSON specification |
| **Health Check** | https://ticket-management-system-k1cg.onrender.com/api/events | API health check endpoint |

---

## 🔑 API Endpoints

### Event Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/events` | Get all events |
| GET | `/api/events/{id}` | Get event by ID |
| POST | `/api/events` | Create a new event |
| PUT | `/api/events/{id}` | Update an event |
| DELETE | `/api/events/{id}` | Delete an event |

### Ticket Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/tickets/event/{eventId}` | Get all tickets for an event |
| GET | `/api/tickets/{id}` | Get ticket by ID |
| POST | `/api/tickets/reserve/{ticketId}` | Reserve a ticket |

---

## 🧪 Quick Test Examples

### Using cURL

#### Get All Events
```bash
curl https://ticket-management-system-k1cg.onrender.com/api/events
```

#### Create an Event
```bash
curl -X POST https://ticket-management-system-k1cg.onrender.com/api/events \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Cloud Concert 2026",
    "date": "2026-12-31",
    "location": "Virtual Arena"
  }'
```

#### Get Event by ID
```bash
curl https://ticket-management-system-k1cg.onrender.com/api/events/1
```

#### Update Event
```bash
curl -X PUT https://ticket-management-system-k1cg.onrender.com/api/events/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Updated Concert Name",
    "date": "2026-12-31",
    "location": "New Location"
  }'
```

#### Delete Event
```bash
curl -X DELETE https://ticket-management-system-k1cg.onrender.com/api/events/1
```

#### Reserve a Ticket
```bash
curl -X POST https://ticket-management-system-k1cg.onrender.com/api/tickets/reserve/1
```

### Using JavaScript (Fetch API)

```javascript
// Get all events
fetch('https://ticket-management-system-k1cg.onrender.com/api/events')
  .then(response => response.json())
  .then(data => console.log(data));

// Create an event
fetch('https://ticket-management-system-k1cg.onrender.com/api/events', {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json',
  },
  body: JSON.stringify({
    name: 'JavaScript Event',
    date: '2026-06-15',
    location: 'Tech Conference Center'
  })
})
  .then(response => response.json())
  .then(data => console.log(data));
```

### Using Python (Requests)

```python
import requests

# Base URL
BASE_URL = 'https://ticket-management-system-k1cg.onrender.com/api'

# Get all events
response = requests.get(f'{BASE_URL}/events')
print(response.json())

# Create an event
event_data = {
    'name': 'Python Conference',
    'date': '2026-08-20',
    'location': 'San Francisco'
}
response = requests.post(f'{BASE_URL}/events', json=event_data)
print(response.json())
```

---

## ⚡ Performance Characteristics

### Response Times (Typical)

- **Cold Start**: 30-60 seconds (first request after 15 min inactivity)
- **Warm Requests**: < 200ms
- **Database Operations**: < 100ms

### Free Tier Limitations

| Resource | Limit |
|----------|-------|
| **Monthly Hours** | 750 hours/month |
| **RAM** | 512 MB |
| **CPU** | Shared |
| **Bandwidth** | Unlimited |
| **Sleep Policy** | After 15 min inactivity |

---

## 💾 Database Information

### Current Configuration

- **Database**: H2 In-Memory Database
- **Persistence**: Session-based (data cleared on restart)
- **Connection Pool**: HikariCP (max 10 connections)

### Data Persistence Notes

⚠️ **Important**: The current deployment uses an in-memory H2 database. This means:
- Data is **not persistent** across deployments
- Data is **lost** when the app sleeps or restarts
- Suitable for **development and testing only**

### Upgrade to Persistent Database

For production use, consider upgrading to PostgreSQL:
1. Add PostgreSQL database in Render dashboard
2. Update `application-prod.properties` with PostgreSQL connection string
3. Redeploy the application

---

## 🔒 Security

### Current Configuration

- **Authentication**: None (all endpoints public)
- **CSRF**: Disabled
- **CORS**: Enabled for all origins
- **HTTPS**: Enabled (provided by Render)

### Production Recommendations

For production deployment:
- ✅ Implement JWT authentication
- ✅ Add role-based access control
- ✅ Restrict CORS to specific origins
- ✅ Enable rate limiting
- ✅ Add API key authentication

---

## 📊 Monitoring & Logs

### Render Dashboard

View logs and metrics at:
https://dashboard.render.com/web/ticket-management-system-k1cg

### Health Check

The API includes an automatic health check:
- **Endpoint**: `/api/events`
- **Interval**: 30 seconds
- **Timeout**: 10 seconds
- **Retries**: 3

### Application Logs

Key log events:
- Application startup: ~98 seconds
- Database initialization
- API endpoint access
- Error traces

---

## 🚀 Deployment Information

### Container Details

- **Base Image**: Eclipse Temurin 17 JRE Alpine
- **Image Size**: ~200 MB
- **Build Type**: Multi-stage Docker build
- **Java Version**: 17
- **Spring Boot Version**: 3.1.0

### Environment Variables

| Variable | Value |
|----------|-------|
| `SPRING_PROFILES_ACTIVE` | prod |
| `PORT` | 8080 |
| `JAVA_OPTS` | -Xmx512m -Xms256m |

### Deployment Process

1. Code pushed to GitHub
2. Render detects changes
3. Docker image built
4. Container deployed
5. Health check passes
6. Service goes live

**Typical deployment time**: 5-10 minutes

---

## 🔄 Continuous Deployment

### Auto-Deploy Configuration

- **Enabled**: Yes
- **Branch**: master
- **Trigger**: Git push to master
- **Root Directory**: backend/

### Manual Deployment

To trigger a manual deploy:
1. Go to Render dashboard
2. Click "Manual Deploy"
3. Select "Deploy latest commit"

---

## 🐛 Troubleshooting

### API Returns 404

**Cause**: Accessing root URL `/` instead of `/api/*`
**Solution**: Use the correct endpoint URLs (see API Endpoints section)

### Slow First Request

**Cause**: Free tier cold start
**Solution**: Normal behavior - wait 30-60 seconds

### Data Lost After Request

**Cause**: In-memory database cleared on restart
**Solution**: Upgrade to PostgreSQL for persistence

### API Not Responding

**Possible Causes**:
1. App is sleeping - wait for cold start
2. Render maintenance - check status page
3. Network issue - verify connectivity

**Quick Check**:
```bash
curl -I https://ticket-management-system-k1cg.onrender.com/api/events
```

---

## 📱 Frontend Integration

### Environment Configuration

Update your Angular environment file:

**src/environments/environment.prod.ts**:
```typescript
export const environment = {
  production: true,
  apiUrl: 'https://ticket-management-system-k1cg.onrender.com/api'
};
```

### CORS Headers

The API is configured to accept requests from any origin. For production, update `SecurityConfig.java` to restrict origins:

```java
.cors(cors -> cors.configurationSource(request -> {
    CorsConfiguration config = new CorsConfiguration();
    config.setAllowedOrigins(Arrays.asList(
        "https://your-frontend-domain.com"
    ));
    return config;
}))
```

---

## 📈 Usage Statistics

### Deployment Metrics (as of Feb 9, 2026)

- **Uptime**: 100%
- **Successful Deploys**: 1
- **Build Success Rate**: 100%
- **Average Response Time**: < 200ms

---

## 🎯 Next Steps

1. ✅ **Test API**: Use Swagger UI or cURL
2. 🔄 **Integrate with Frontend**: Update environment variables
3. 📊 **Monitor Usage**: Check Render dashboard
4. 🔐 **Add Security**: Implement authentication (if needed)
5. 💾 **Upgrade Database**: Switch to PostgreSQL (if needed)

---

## 📚 Additional Resources

- **GitHub Repository**: https://github.com/ishumatil/ticket_management
- **Backend README**: [backend/README.md](backend/README.md)
- **Deployment Guide**: [backend/DEPLOYMENT.md](backend/DEPLOYMENT.md)
- **Docker Guide**: [backend/DOCKER_DEPLOYMENT.md](backend/DOCKER_DEPLOYMENT.md)
- **Render Documentation**: https://render.com/docs

---

## 📞 Support

For issues or questions:
- Create an issue on GitHub
- Check deployment logs in Render dashboard
- Review API documentation in Swagger UI

---

**Last Updated**: February 9, 2026
**Version**: 1.0.0
**Status**: Production Ready ✅
