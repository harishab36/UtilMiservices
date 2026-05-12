# Weather Microservice - Spring Boot Application

A Spring Boot application that integrates with OpenWeatherMap API to provide real-time weather updates based on city name, coordinates, or zip code.

## Features

- ✅ Get current weather by city name
- ✅ Get current weather by geographic coordinates (latitude/longitude)
- ✅ Get current weather by zip code
- ✅ Detailed weather information including temperature, humidity, pressure, wind speed
- ✅ Sunrise and sunset times
- ✅ Cloud coverage percentage
- ✅ RESTful API endpoints

## Prerequisites

- Java 21 or higher
- Maven 3.6 or higher
- OpenWeatherMap API Key (Free)

## Setup Instructions

### 1. Get OpenWeatherMap API Key

1. Visit: https://openweathermap.org/api
2. Sign up for a free account at: https://home.openweathermap.org/users/register
3. Go to API keys section
4. Copy your API key

### 2. Configure API Key

There are two ways to set your API key:

#### Option A: Add to application.properties (Not Recommended for Production)
Edit `src/main/resources/application.properties`:
```properties
weather.api.key=your_api_key_here
```

#### Option B: Set Environment Variable (Recommended)
**Windows (PowerShell):**
```powershell
$env:WEATHER_API_KEY="your_api_key_here"
```

**Windows (Command Prompt):**
```cmd
set WEATHER_API_KEY=your_api_key_here
```

**Linux/Mac:**
```bash
export WEATHER_API_KEY=your_api_key_here
```

### 3. Build and Run

Build the project:
```bash
mvn clean install
```

Run the application:
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

### 1. Get Weather by City Name
**Endpoint:** `GET /api/weather/city`

**Parameters:**
- `name` (required): City name

**Example:**
```bash
curl "http://localhost:8080/api/weather/city?name=London"
```

**Response:**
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

### 2. Get Weather by Coordinates
**Endpoint:** `GET /api/weather/coordinates`

**Parameters:**
- `latitude` (required): Latitude value
- `longitude` (required): Longitude value

**Example:**
```bash
curl "http://localhost:8080/api/weather/coordinates?latitude=51.5074&longitude=-0.1278"
```

### 3. Get Weather by Zip Code
**Endpoint:** `GET /api/weather/zipcode`

**Parameters:**
- `code` (required): Zip code
- `country` (optional): Country code (e.g., US, GB, DE)

**Example:**
```bash
curl "http://localhost:8080/api/weather/zipcode?code=10001&country=US"
```

### 4. Health Check
**Endpoint:** `GET /api/weather/health`

**Example:**
```bash
curl "http://localhost:8080/api/weather/health"
```

## Project Structure

```
UtilMiservices/
├── src/
│   ├── main/
│   │   ├── java/org/example/
│   │   │   ├── Main.java                 # Spring Boot Application Entry Point
│   │   │   ├── controller/
│   │   │   │   └── WeatherController.java  # REST Endpoints
│   │   │   ├── service/
│   │   │   │   └── WeatherService.java     # Business Logic
│   │   │   ├── model/
│   │   │   │   └── WeatherResponse.java    # API Response Models
│   │   │   ├── dto/
│   │   │   │   └── WeatherDTO.java         # Data Transfer Object
│   │   │   └── config/
│   │   │       └── RestTemplateConfig.java # Configuration
│   │   └── resources/
│   │       └── application.properties      # Application Configuration
│   └── test/
│       └── java/
└── pom.xml                                 # Maven Configuration

```

## Dependencies Used

- **Spring Boot Starter Web**: For REST API endpoints
- **Spring Boot Starter WebFlux**: For reactive support
- **Lombok**: To reduce boilerplate code
- **Jackson**: For JSON serialization/deserialization
- **Spring Boot Validation**: For input validation

## Response Fields

| Field | Type | Description |
|-------|------|-------------|
| cityName | String | City name |
| country | String | Country code |
| latitude | Double | Geographic latitude |
| longitude | Double | Geographic longitude |
| temperature | Double | Current temperature in Celsius |
| feelsLike | Double | Perceived temperature in Celsius |
| tempMin | Double | Minimum temperature in Celsius |
| tempMax | Double | Maximum temperature in Celsius |
| humidity | Integer | Humidity percentage (0-100) |
| pressure | Integer | Atmospheric pressure in hPa |
| weatherMain | String | Main weather condition (e.g., Clouds, Rain) |
| weatherDescription | String | Detailed weather description |
| windSpeed | Double | Wind speed in m/s |
| cloudPercentage | Integer | Cloud coverage percentage |
| sunrise | Long | Unix timestamp of sunrise |
| sunset | Long | Unix timestamp of sunset |

## Error Handling

The API returns appropriate HTTP status codes:
- `200 OK`: Successful request
- `400 Bad Request`: Invalid parameters
- `404 Not Found`: City/Location not found
- `500 Internal Server Error`: Server error

## Troubleshooting

### Issue: "Invalid API Key"
**Solution:** Verify your API key is correct and set properly in environment variables or application.properties

### Issue: "City not found"
**Solution:** Ensure the city name is spelled correctly. Try using the full city name

### Issue: Port 8080 already in use
**Solution:** Change port in application.properties:
```properties
server.port=8081
```

### Issue: API Key not being read
**Solution:** Ensure the environment variable is set before starting the application. Restart your IDE or terminal after setting the variable.

## Temperature Units

The API returns temperatures in **Celsius** by default. To modify this, edit the `WeatherService.java` file and change:
```java
.queryParam("units", "metric")  // Use "imperial" for Fahrenheit
```

## Future Enhancements

- [ ] Forecast API integration (5-day forecast, hourly forecast)
- [ ] Caching mechanism for API responses
- [ ] Support for multiple languages
- [ ] Webhook support for weather alerts
- [ ] Database integration to store weather history
- [ ] WebSocket support for real-time updates
- [ ] Swagger/OpenAPI documentation
- [ ] Unit tests and integration tests

## License

MIT License

## Support

For issues or questions, please check:
- OpenWeatherMap API Documentation: https://openweathermap.org/api
- Spring Boot Documentation: https://spring.io/projects/spring-boot


