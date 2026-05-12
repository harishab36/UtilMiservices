# Weather Microservice - Quick Start Guide

## 🚀 Getting Started

Your Spring Boot Weather Microservice has been successfully created! Here's everything you need to know.

## 📋 What Was Created

A fully functional Spring Boot microservice that integrates with the OpenWeatherMap API to provide real-time weather data.

### Project Structure

```
UtilMiservices/
├── src/main/java/org/example/
│   ├── Main.java                    # Spring Boot Application Entry Point
│   ├── controller/
│   │   └── WeatherController.java   # REST API Endpoints
│   ├── service/
│   │   └── WeatherService.java      # Business Logic & API Integration
│   ├── model/
│   │   └── WeatherResponse.java     # OpenWeatherMap API Response Model
│   ├── dto/
│   │   └── WeatherDTO.java          # Simplified Response DTO
│   └── config/
│       └── RestTemplateConfig.java  # Spring Configuration
├── src/main/resources/
│   └── application.properties       # Application Configuration
├── pom.xml                          # Maven Dependencies
├── README.md                        # Detailed Documentation
└── QUICKSTART.md                    # This File
```

## 🔑 Step 1: Get OpenWeatherMap API Key (5 minutes)

1. Visit: https://openweathermap.org/api
2. Click "Sign Up" at: https://home.openweathermap.org/users/register
3. Create free account (no credit card needed)
4. Verify your email
5. Go to API keys section
6. Copy your API key (32-character string)

## ⚙️ Step 2: Configure API Key (1 minute)

### Option A: Set Environment Variable (Recommended)

**Windows PowerShell:**
```powershell
$env:WEATHER_API_KEY="your_32char_api_key_here"
```

**Windows Command Prompt:**
```cmd
set WEATHER_API_KEY=your_32char_api_key_here
```

**Linux/Mac:**
```bash
export WEATHER_API_KEY=your_32char_api_key_here
```

### Option B: Edit application.properties

Edit `src/main/resources/application.properties`:
```properties
weather.api.key=your_32char_api_key_here
```

## 🏃 Step 3: Run the Application (2 minutes)

```bash
# Navigate to project directory
cd C:\Users\MyPC-25\IdeaProjects\UtilMiservices

# Run the application
mvn spring-boot:run
```

You should see output like:
```
2026-05-12 00:35:45 INFO  Main - Started Main in 2.345 seconds (JVM running for 2.890)
```

The application will start on: **http://localhost:8080**

## 📡 API Endpoints (Test These!)

### 1. Get Weather by City Name
```bash
curl "http://localhost:8080/api/weather/city?name=London"
```

### 2. Get Weather by Coordinates
```bash
curl "http://localhost:8080/api/weather/coordinates?latitude=51.5074&longitude=-0.1278"
```

### 3. Get Weather by Zip Code
```bash
curl "http://localhost:8080/api/weather/zipcode?code=10001&country=US"
```

### 4. Health Check
```bash
curl "http://localhost:8080/api/weather/health"
```

## 📊 Sample Response

```json
{
  "cityName": "London",
  "country": "GB",
  "latitude": 51.5085,
  "longitude": -0.1257,
  "temperature": 15.5,
  "feelsLike": 14.8,
  "tempMin": 13.2,
  "tempMax": 17.1,
  "humidity": 72,
  "pressure": 1013,
  "weatherMain": "Clouds",
  "weatherDescription": "overcast clouds",
  "windSpeed": 4.5,
  "cloudPercentage": 90,
  "sunrise": 1693756800,
  "sunset": 1693810800
}
```

## 🛠️ Technologies Used

- **Spring Boot 3.2.0** - Application framework
- **Spring Web** - REST API support
- **Spring WebFlux** - Reactive support
- **Lombok** - Reduces boilerplate code
- **Jackson** - JSON serialization
- **Maven** - Build tool
- **OpenWeatherMap API** - Weather data source

## 📝 Available Weather Data

- Current temperature (actual, feels-like, min, max)
- Humidity percentage
- Atmospheric pressure
- Wind speed
- Cloud coverage percentage
- Weather description (Sunny, Cloudy, Rainy, etc.)
- Sunrise and sunset times
- City name and country code
- Geographic coordinates (latitude/longitude)

## 🔄 Request Flow

```
Client Request
    ↓
WeatherController (REST endpoint)
    ↓
WeatherService (Business logic)
    ↓
RestTemplate (HTTP request)
    ↓
OpenWeatherMap API
    ↓
WeatherResponse (Parse response)
    ↓
WeatherDTO (Map to DTO)
    ↓
Return JSON to Client
```

## ❌ Troubleshooting

### "Invalid API Key" Error
- Verify API key is correct (32 characters)
- Make sure environment variable is set before starting the app
- Check there are no extra spaces in the API key

### "City not found"
- Ensure city name is spelled correctly
- Use full city name (e.g., "San Francisco" instead of just "San")
- Some cities may require country code

### Port 8080 Already in Use
Edit `src/main/resources/application.properties`:
```properties
server.port=8081
```

### Application Won't Start
- Check Java version: `java -version` (should be 21+)
- Check Maven is installed: `mvn --version`
- Try clean rebuild: `mvn clean install`

## 📚 Next Steps

1. **Test the API** using the endpoints above
2. **Explore the code** - Each class is well-documented
3. **Add more features** - See README.md for enhancement ideas
4. **Deploy to production** - Docker, AWS, Heroku support available

## 🚨 Important Notes

- **Free API Tier Limits**: OpenWeatherMap free plan includes: Current weather, Forecasts, Air pollution data
- **Temperature Units**: API returns Celsius by default (can be changed to Fahrenheit)
- **API Calls**: Free tier has rate limits, but sufficient for development
- **Security**: Never commit API keys to version control!

## 📞 Support Resources

- OpenWeatherMap API Docs: https://openweathermap.org/api
- Spring Boot Docs: https://spring.io/projects/spring-boot
- OpenWeatherMap Support: https://github.com/OpenWeatherMap

## ✅ Verification Checklist

- [ ] API key obtained from OpenWeatherMap
- [ ] Environment variable set (or application.properties updated)
- [ ] Maven build successful (`mvn clean install`)
- [ ] Application starts without errors
- [ ] Health endpoint returns 200 OK
- [ ] City weather endpoint returns weather data

## 🎉 You're All Set!

Your weather microservice is ready to use. Start with the health check endpoint, then try getting weather for your city!

```bash
# Quick test command
curl "http://localhost:8080/api/weather/health"
```

Enjoy! 🌤️

