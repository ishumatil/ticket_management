# Backend Deployment Guide

This guide will help you deploy the Ticket Management API to free cloud platforms.

## Recommended Free Cloud Platforms

1. **Render** (Recommended) - Easy setup, free tier available
2. **Railway** - Good for Java apps, free tier
3. **Fly.io** - Free tier available
4. **Heroku** - No longer has a free tier

## Option 1: Deploy to Render (Recommended)

### Prerequisites
- GitHub account
- Render account (sign up at https://render.com - free)

### Step-by-Step Deployment

#### 1. Sign Up for Render
1. Go to https://render.com
2. Sign up with your GitHub account
3. Authorize Render to access your repositories

#### 2. Create New Web Service

1. **From Render Dashboard**:
   - Click "New +" button
   - Select "Web Service"

2. **Connect Repository**:
   - Select "Build and deploy from a Git repository"
   - Click "Connect" next to your `ticket_management` repository
   - If not listed, click "Configure account" and grant access

3. **Configure Service**:

   **Basic Settings**:
   - **Name**: `ticket-management-api` (or your preferred name)
   - **Region**: Choose closest to your location
   - **Branch**: `master` (or `main`)
   - **Root Directory**: `backend`

   **Build Settings**:
   - **Runtime**: `Java`
   - **Build Command**:
     ```bash
     mvn clean package -DskipTests
     ```
   - **Start Command**:
     ```bash
     java -Dserver.port=$PORT -Dspring.profiles.active=prod -jar target/ticket_management-1.0-SNAPSHOT.jar
     ```

4. **Environment Settings**:
   - **Instance Type**: Free
   - **Environment Variables** (Optional):
     - `JAVA_TOOL_OPTIONS`: `-Xmx512m`
     - `SPRING_PROFILES_ACTIVE`: `prod`

5. **Advanced Settings** (Optional):
   - **Health Check Path**: `/api/events`

6. **Create Web Service**:
   - Click "Create Web Service"
   - Wait for deployment (5-10 minutes first time)

#### 3. Access Your Deployed API

Once deployment is complete, Render will provide you with a URL like:
```
https://ticket-management-api.onrender.com
```

**API Endpoints**:
- Swagger UI: `https://your-app.onrender.com/swagger-ui/index.html`
- API Docs: `https://your-app.onrender.com/v3/api-docs`
- Events API: `https://your-app.onrender.com/api/events`

#### 4. Test Your Deployment

```bash
# Get all events
curl https://your-app.onrender.com/api/events

# Create an event
curl -X POST https://your-app.onrender.com/api/events \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Live Concert",
    "date": "2026-12-31",
    "location": "New York"
  }'
```

### Important Notes for Render Free Tier

1. **Cold Starts**: Free tier services spin down after 15 minutes of inactivity
   - First request after inactivity may take 30-60 seconds
   - Subsequent requests will be fast

2. **Data Persistence**:
   - Current setup uses file-based H2 database
   - Data persists across deployments
   - For better reliability, consider upgrading to PostgreSQL

3. **Monthly Limits**:
   - 750 hours/month of runtime (free)
   - Plenty for development and testing

### Troubleshooting Render Deployment

**Build Fails**:
- Check build logs in Render dashboard
- Ensure `pom.xml` is valid
- Verify Java version (17) in `system.properties`

**App Crashes on Start**:
- Check application logs
- Verify `PORT` environment variable is being used
- Check `application-prod.properties` configuration

**API Not Responding**:
- Wait 60 seconds for cold start
- Check health check path is correct
- Verify CORS settings in SecurityConfig

## Option 2: Deploy to Railway

### Prerequisites
- GitHub account
- Railway account (sign up at https://railway.app - free)

### Step-by-Step Deployment

1. **Sign Up for Railway**:
   - Go to https://railway.app
   - Sign in with GitHub

2. **Create New Project**:
   - Click "New Project"
   - Select "Deploy from GitHub repo"
   - Choose `ticket_management` repository

3. **Configure Service**:
   - **Root Directory**: `backend`
   - **Build Command**: `mvn clean package -DskipTests`
   - **Start Command**: `java -Dserver.port=$PORT -Dspring.profiles.active=prod -jar target/ticket_management-1.0-SNAPSHOT.jar`

4. **Environment Variables**:
   - `PORT`: Auto-assigned by Railway
   - `SPRING_PROFILES_ACTIVE`: `prod`

5. **Deploy**:
   - Railway will auto-deploy
   - Check logs for any issues

6. **Get Domain**:
   - Go to Settings
   - Generate Domain
   - Copy your public URL

### Railway Notes

- **Free Tier**: $5 credit/month (sufficient for small apps)
- **Better Performance**: Generally faster than Render
- **Automatic SSL**: HTTPS enabled by default

## Option 3: Deploy to Fly.io

### Prerequisites
- Fly.io account (https://fly.io)
- Fly CLI installed

### Quick Deploy

1. **Install Fly CLI**:
```bash
# Windows (PowerShell)
iwr https://fly.io/install.ps1 -useb | iex

# Mac/Linux
curl -L https://fly.io/install.sh | sh
```

2. **Login**:
```bash
fly auth login
```

3. **Launch App** (from backend directory):
```bash
cd backend
fly launch
```

4. **Follow Prompts**:
   - App name: Choose unique name
   - Region: Select closest
   - PostgreSQL: No (using H2)
   - Deploy: Yes

5. **Access**:
```bash
fly open
```

## Database Options

### Current Setup (H2 File-based)
- **Pros**: No additional setup, works out of box
- **Cons**: Limited scalability, file-based storage
- **Best for**: Development, testing, small projects

### Upgrade to PostgreSQL (Recommended for Production)

Most platforms offer free PostgreSQL:

#### Render PostgreSQL (Free)
1. In Render dashboard, create new PostgreSQL database
2. Copy connection string
3. Update `application-prod.properties`:
```properties
spring.datasource.url=${DATABASE_URL}
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
```

#### Railway PostgreSQL (Free)
1. In Railway project, add PostgreSQL plugin
2. Connection string auto-injected
3. Update properties similarly

## CORS Configuration for Frontend

Update `SecurityConfig.java` to allow your frontend domain:

```java
@Bean
SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
        .cors(cors -> cors.configurationSource(request -> {
            CorsConfiguration config = new CorsConfiguration();
            config.setAllowedOrigins(Arrays.asList(
                "http://localhost:4200",
                "https://your-frontend-domain.com"
            ));
            config.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE"));
            config.setAllowedHeaders(Arrays.asList("*"));
            return config;
        }))
        .authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
        .csrf(csrf -> csrf.disable());
    return http.build();
}
```

## Environment Variables Reference

| Variable | Description | Default |
|----------|-------------|---------|
| `PORT` | Server port | 8080 |
| `SPRING_PROFILES_ACTIVE` | Active profile | prod |
| `DB_PASSWORD` | Database password | password |
| `JAVA_TOOL_OPTIONS` | JVM options | -Xmx512m |

## Monitoring Your Deployment

### Render
- **Logs**: Dashboard → Your Service → Logs
- **Metrics**: Dashboard → Your Service → Metrics
- **Events**: View deployment history

### Railway
- **Logs**: Project → Deployments → View Logs
- **Metrics**: Built-in metrics dashboard
- **Alerts**: Configure via settings

### Health Check Endpoints

Add to your API for monitoring:
- `/actuator/health` (if Spring Actuator is added)
- `/api/events` (current check endpoint)

## Continuous Deployment

Both Render and Railway support automatic deployment:

1. **Push to GitHub**:
```bash
git add .
git commit -m "Update backend"
git push origin master
```

2. **Auto-Deploy**: Platform automatically rebuilds and deploys

## Cost Considerations

### Free Tier Limits

**Render**:
- 750 hours/month
- Sleeps after 15min inactivity
- 512MB RAM

**Railway**:
- $5 credit/month
- Always on (until credit exhausted)
- 512MB RAM

**Fly.io**:
- 3 shared VMs free
- 256MB RAM each
- Always on

### When to Upgrade

Consider paid tier when:
- Need always-on service (no cold starts)
- Require more RAM (>512MB)
- Need production-grade database
- High traffic volume

## Security Checklist for Production

- [ ] Change default database password
- [ ] Enable HTTPS (auto on most platforms)
- [ ] Configure proper CORS origins
- [ ] Disable H2 console in production
- [ ] Add authentication/authorization
- [ ] Set up proper logging
- [ ] Configure rate limiting
- [ ] Use environment variables for secrets
- [ ] Regular security updates

## Next Steps After Deployment

1. **Test All Endpoints**: Use Postman or cURL
2. **Update Frontend**: Point to production API URL
3. **Monitor Logs**: Check for errors
4. **Set Up Alerts**: Configure platform notifications
5. **Document API**: Share Swagger URL with team
6. **Plan Scaling**: Monitor usage and plan upgrades

## Getting Help

- **Render Docs**: https://render.com/docs
- **Railway Docs**: https://docs.railway.app
- **Fly.io Docs**: https://fly.io/docs
- **Spring Boot Docs**: https://spring.io/guides

## Sample Deployment URLs

After deployment, your API will be available at URLs like:

- Render: `https://ticket-management-api-xxxx.onrender.com`
- Railway: `https://ticket-management-api.up.railway.app`
- Fly.io: `https://ticket-management-api.fly.dev`

Share these URLs with your frontend team or API consumers!

---

**Happy Deploying!** 🚀

For issues or questions, please create an issue in the GitHub repository.
