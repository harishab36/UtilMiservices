# 🚀 Weather Microservice - Deployment Checklist

## Pre-Deployment Checklist

### 1. Prerequisites Setup
- [ ] Java 21+ installed (`java -version`)
- [ ] Maven installed (`mvn -version`)
- [ ] OpenWeatherMap API key obtained
- [ ] Environment variable `WEATHER_API_KEY` set
- [ ] Project cloned/downloaded

### 2. Build & Compilation
- [ ] Project builds successfully: `mvn clean install`
- [ ] No compilation errors
- [ ] No test failures
- [ ] JAR file created in target/ directory
- [ ] All dependencies downloaded

### 3. Configuration
- [ ] application.properties configured
- [ ] API key set correctly
- [ ] Server port configured (default: 8080)
- [ ] Logging level set appropriately
- [ ] No hardcoded secrets in code

### 4. Code Quality
- [ ] All Java classes created and functional
- [ ] No TODO or FIXME comments left
- [ ] Code follows Spring Boot best practices
- [ ] Error handling implemented
- [ ] Logging statements added

### 5. Testing
- [ ] Health endpoint responds: `curl http://localhost:8080/api/weather/health`
- [ ] City weather endpoint works
- [ ] Coordinates weather endpoint works
- [ ] Zip code weather endpoint works
- [ ] Error handling tested (invalid city, bad coordinates, etc.)

### 6. Documentation
- [ ] README.md created and complete
- [ ] QUICKSTART.md created for setup instructions
- [ ] ARCHITECTURE.md created with technical details
- [ ] PROJECT_SUMMARY.md created with overview
- [ ] Code comments added where necessary
- [ ] Sample curl commands provided

### 7. Docker Deployment (Optional)
- [ ] Dockerfile created
- [ ] docker-compose.yml created
- [ ] .env.example created
- [ ] Docker image builds: `docker build -t weather-microservice .`
- [ ] Container runs successfully: `docker-compose up -d`

### 8. Security Review
- [ ] No API keys in source code
- [ ] No sensitive data in logs
- [ ] Environment variables used for secrets
- [ ] Error messages don't expose system details
- [ ] Input validation implemented
- [ ] HTTPS ready (in production)

### 9. Performance Optimization
- [ ] Application starts in reasonable time (< 5 seconds)
- [ ] API responses quick (< 1 second)
- [ ] Memory usage acceptable (< 512MB)
- [ ] No memory leaks
- [ ] Ready for production load

### 10. Final Verification
- [ ] Project structure organized
- [ ] All endpoints documented
- [ ] Response format consistent
- [ ] Error responses consistent
- [ ] Ready for deployment

## Deployment to Different Environments

### Local Development
```bash
# Prerequisites: Java 21, Maven, API Key

# Set API Key (PowerShell)
$env:WEATHER_API_KEY="your_key_here"

# Build & Run
mvn clean install
mvn spring-boot:run

# Access: http://localhost:8080/api/weather/
```

### Docker Local
```bash
# Build image
docker build -t weather-microservice .

# Run container
docker run -e WEATHER_API_KEY=your_key -p 8080:8080 weather-microservice

# Or with docker-compose
docker-compose up -d
```

### AWS Elasticbean Stalk
```bash
# Create .ebextensions/java.config
# Deploy:
eb init -p "Java 21"
eb create weather-microservice
eb deploy
```

### Google Cloud Run
```bash
# Build & push
gcloud builds submit --tag gcr.io/PROJECT/weather-microservice

# Deploy
gcloud run deploy weather-microservice \
  --image gcr.io/PROJECT/weather-microservice \
  --set-env-vars WEATHER_API_KEY=your_key
```

### Azure App Service
```bash
# Package
mvn clean package

# Deploy via Azure CLI
az webapp deployment source config-zip \
  --resource-group myGroup \
  --name myService \
  --src target/app.zip
```

### Heroku
```bash
# Login
heroku login

# Create app
heroku create weather-microservice

# Set config
heroku config:set WEATHER_API_KEY=your_key -a weather-microservice

# Deploy
git push heroku main
```

## Post-Deployment Verification

### Smoke Tests
```bash
# 1. Health Check
curl http://localhost:8080/api/weather/health

# 2. Get Weather
curl "http://localhost:8080/api/weather/city?name=London"

# 3. Check API Response Time
time curl "http://localhost:8080/api/weather/city?name=London"

# 4. Load Test (basic)
for i in {1..100}; do 
  curl "http://localhost:8080/api/weather/city?name=London"
done
```

### Monitoring Setup
- [ ] Application logs configured
- [ ] Error tracking enabled (e.g., Sentry)
- [ ] Performance monitoring setup (e.g., New Relic)
- [ ] Uptime monitoring configured
- [ ] Alerts configured for errors

### Documentation Links
- [ ] README.md available to team
- [ ] QUICKSTART.md shared for onboarding
- [ ] API documentation accessible
- [ ] Architecture documentation reviewed
- [ ] Troubleshooting guide available

## Rollback Plan

### If Issues Occur
1. Stop current deployment: `java -kill` or `docker stop weather-microservice`
2. Revert to previous version
3. Check logs for error: `tail -f application.log`
4. Verify configuration
5. Redeploy with fixes

### Common Quick Fixes
- Restart application
- Verify API key validity
- Check OpenWeatherMap API status
- Review logs for errors
- Clear cache if applicable

## Performance Targets

| Metric | Target | Acceptable |
|--------|--------|-----------|
| Startup Time | < 3 seconds | < 5 seconds |
| API Response | < 500ms | < 1 second |
| Memory Usage | < 256MB | < 512MB |
| Error Rate | < 0.1% | < 1% |
| Availability | 99.9% | 99% |

## Security Checklist (Production)

- [ ] HTTPS/SSL enabled
- [ ] API key stored in secure vault
- [ ] Rate limiting implemented
- [ ] CORS configured
- [ ] Input validation enforced
- [ ] SQL injection prevention (if DB added)
- [ ] XSS prevention (if web UI added)
- [ ] CSRF protection (if web UI added)
- [ ] Firewall rules configured
- [ ] DDoS protection enabled

## Support & Contacts

- **Technical Lead**: [Your Name]
- **DevOps**: [DevOps Team]
- **Product Owner**: [Product Owner]
- **Documentation**: See README.md, QUICKSTART.md, ARCHITECTURE.md

## Sign-off

- [ ] Development Team Approved
- [ ] QA Testing Completed
- [ ] Security Review Passed
- [ ] Performance Testing Passed
- [ ] Documentation Complete
- [ ] Ready for Production

### Deployment Date: _______________
### Deployed By: _______________
### Verified By: _______________

---

## Quick Reference Commands

```bash
# Build
mvn clean install -DskipTests

# Run Locally
mvn spring-boot:run

# Test Endpoints
curl http://localhost:8080/api/weather/health
curl "http://localhost:8080/api/weather/city?name=London"

# Docker Build & Run
docker build -t weather-microservice .
docker run -e WEATHER_API_KEY=key -p 8080:8080 weather-microservice

# Docker Compose
docker-compose up -d
docker-compose logs -f
docker-compose down

# View Logs
tail -f application.log

# Stop Running Service
pkill -f "java.*UtilMiservices"
# or
docker stop weather-microservice
```

## Useful Links

- [Spring Boot Deployment](https://spring.io/guides/gs/spring-boot-docker/)
- [Docker Documentation](https://docs.docker.com/)
- [OpenWeatherMap API](https://openweathermap.org/api)
- [Monitoring Tools](https://www.jaeger.io/)

---

**Legend:**  
✅ = Complete  
⏭️ = In Progress  
❌ = Not Started  
⚠️ = At Risk  

**Status**: 🟢 Ready for Deployment


