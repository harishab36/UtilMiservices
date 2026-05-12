# Weather Microservice - Architecture & Implementation Guide

## 📐 System Architecture

```
┌─────────────┐
│   Client    │ (Browser, cURL, Postman, Mobile App)
└──────┬──────┘
       │ HTTP Request
       ▼
┌──────────────────────────┐
│  REST Controller         │ (WeatherController)
│  - Validates requests    │
│  - Routes to service     │
└──────┬───────────────────┘
       │ Business Logic Call
       ▼
┌──────────────────────────┐
│  Service Layer           │ (WeatherService)
│  - Builds API requests   │
│  - Maps responses to DTO │
│  - Error handling        │
└──────┬───────────────────┘
       │ HTTP Request
       ▼
┌──────────────────────────┐
│  External 3rd-Party API  │ (OpenWeatherMap)
│  - Current Weather Data  │
└──────────────────────────┘
       │ JSON Response
       ▼
┌──────────────────────────┐
│  Response Mapping        │
│  - Parse JSON            │
│  - Map to DTO            │
│  - Return to client      │
└──────┬───────────────────┘
       │ JSON Response
       ▼
┌─────────────┐
│   Client    │
└─────────────┘
```

## 🏗️ Component Details

### 1. **Main.java** - Application Entry Point
```java
@SpringBootApplication
public class Main {
    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }
}
```
- Entry point for the Spring Boot application
- `@SpringBootApplication` enables component scanning, auto-configuration
- Starts embedded Tomcat server on port 8080

### 2. **WeatherController.java** - REST Endpoints

**Responsibilities:**
- Expose HTTP endpoints
- Validate incoming requests
- Route requests to service layer
- Return HTTP responses

**Endpoints:**
| Method | Endpoint | Query Params | Description |
|--------|----------|--------------|-------------|
| GET | /api/weather/city | name | Get weather by city name |
| GET | /api/weather/coordinates | latitude, longitude | Get weather by coordinates |
| GET | /api/weather/zipcode | code, country | Get weather by zip code |
| GET | /api/weather/health | - | Health check |

**Request Flow Example:**
```
GET /api/weather/city?name=London
    ↓
WeatherController.getWeatherByCity("London")
    ↓
Returns: ResponseEntity<WeatherDTO>
    ↓
HTTP 200 OK + JSON body
```

### 3. **WeatherService.java** - Business Logic Layer

**Responsibilities:**
- Build API URLs with query parameters
- Call external OpenWeatherMap API
- Parse JSON responses
- Map API response to DTO
- Handle errors and exceptions
- Logging

**Key Methods:**
```java
// Get weather by city name
WeatherDTO getWeatherByCity(String cityName)

// Get weather by geographic coordinates
WeatherDTO getWeatherByCoordinates(Double latitude, Double longitude)

// Get weather by zip code
WeatherDTO getWeatherByZipCode(String zipCode, String countryCode)

// Map API response to DTO (internal)
WeatherDTO mapWeatherResponseToDTO(WeatherResponse response)
```

**URL Building Example:**
```
Base URL: https://api.openweathermap.org/data/2.5/weather
Parameters:
  - q=London
  - appid=ABC123DEF456
  - units=metric

Final URL: https://api.openweathermap.org/data/2.5/weather?q=London&appid=ABC123DEF456&units=metric
```

### 4. **WeatherResponse.java** - API Response Model (Incoming)

Represents the JSON structure from OpenWeatherMap API:
```json
{
  "coord": {"lon": -0.1257, "lat": 51.5085},
  "weather": [{"id": 803, "main": "Clouds", "description": "broken clouds", "icon": "04d"}],
  "main": {"temp": 15.5, "feels_like": 14.8, "temp_min": 13.2, "temp_max": 17.1, "humidity": 72},
  "wind": {"speed": 4.5, "deg": 230},
  "clouds": {"all": 75},
  "dt": 1693756800,
  "sys": {"country": "GB", "sunrise": 1693756800, "sunset": 1693810800},
  "name": "London"
}
```

**Nested Classes:**
- `Coordinates` - Geographic location
- `Weather` - Weather conditions
- `MainWeatherInfo` - Temperature, humidity, pressure
- `Wind` - Wind information
- `Clouds` - Cloud coverage
- `SystemData` - System information (country, sunrise, sunset)

### 5. **WeatherDTO.java** - Response DTO (Outgoing)

Simplified version sent to client with only essential fields:
```java
@Data
@Builder
public class WeatherDTO {
    private String cityName;
    private String country;
    private Double latitude;
    private Double longitude;
    private Double temperature;
    private Double feelsLike;
    // ... more fields
}
```

**Why DTO?**
- Hide implementation details
- Serialize only needed fields
- Decouple API response from domain model
- Version control API response independently

### 6. **RestTemplateConfig.java** - Spring Configuration

```java
@Configuration
public class RestTemplateConfig {
    @Bean
    public RestTemplate restTemplate(RestTemplateBuilder builder) {
        return builder.build();
    }
}
```

**Purpose:**
- Define Spring beans (reusable components)
- Configure `RestTemplate` for HTTP calls
- Provides dependency injection

### 7. **application.properties** - Application Configuration

```properties
spring.application.name=UtilMicroservices
server.port=8080
weather.api.url=https://api.openweathermap.org/data/2.5/weather
weather.api.key=${WEATHER_API_KEY:your_api_key_here}
logging.level.org.example=DEBUG
```

**Key Properties:**
- `server.port` - HTTP port
- `weather.api.key` - OpenWeatherMap API key (from environment)
- `logging.level` - Log verbosity

## 🔄 Request/Response Flow Example

### Scenario: Get Weather for London

**Step 1: Client Request**
```bash
curl "http://localhost:8080/api/weather/city?name=London"
```

**Step 2: Controller Receives Request**
```java
@GetMapping("/city")
public ResponseEntity<WeatherDTO> getWeatherByCity(@RequestParam String name) {
    // name = "London"
    WeatherDTO weather = weatherService.getWeatherByCity(name);
    return ResponseEntity.ok(weather);
}
```

**Step 3: Service Builds API URL**
```java
String url = "https://api.openweathermap.org/data/2.5/weather?q=London&appid=KEY&units=metric"
```

**Step 4: Service Makes HTTP Request**
```java
WeatherResponse response = restTemplate.getForObject(url, WeatherResponse.class);
```

**Step 5: RestTemplate Deserializes JSON**
```
OpenWeatherMap API Response (JSON)
    ↓
Jackson (JSON parser)
    ↓
WeatherResponse object
```

**Step 6: Service Maps to DTO**
```java
WeatherDTO dto = WeatherDTO.builder()
    .cityName("London")
    .temperature(15.5)
    .humidity(72)
    // ... map all fields
    .build()
```

**Step 7: Return to Client**
```json
{
  "cityName": "London",
  "country": "GB",
  "temperature": 15.5,
  "humidity": 72,
  ...
}
```

## 📦 Dependency Injection Flow

```
Spring Application Context
    ↓
Scan @Configuration classes
    ↓
Find @Bean methods
    ↓
Create RestTemplate bean
    ↓
Register in context
    ↓
WeatherService requests RestTemplate
    ↓
Spring injects RestTemplate instance
    ↓
WeatherService ready to use
```

## 🔐 Security Considerations

### 1. API Key Management
- **DO:** Use environment variables
- **DON'T:** Hardcode API keys in code
- **DON'T:** Commit .env files to git

### 2. Error Handling
- Catch exceptions from failed API calls
- Return meaningful error messages
- Log errors for debugging
- Don't expose internal stack traces to clients

### 3. Rate Limiting
- OpenWeatherMap API has rate limits
- Monitor API calls in production
- Consider caching responses
- Implement circuit breaker pattern

## 🧪 Testing Strategy

### Unit Tests (Recommended additions)
```java
@Test
public void testGetWeatherByCity() {
    // Mock RestTemplate
    // Call service method
    // Assert results
}
```

### Integration Tests
```java
@SpringBootTest
public class WeatherControllerIT {
    @Autowired
    private TestRestTemplate restTemplate;
    
    @Test
    public void testWeatherEndpoint() {
        // Make actual HTTP request to controller
        // Verify response
    }
}
```

## 📊 Performance Considerations

### 1. **Network Calls**
- Each API call takes 100-500ms
- Consider caching responses
- Implement async calls if needed

### 2. **Memory**
- Current setup uses ~256MB heap
- Can handle ~100 concurrent requests

### 3. **Scalability**
- Add message queue (RabbitMQ, Kafka)
- Use API caching (Redis)
- Load balance with Nginx
- Deploy multiple instances

## 🚀 Deployment Options

### 1. **Local Development**
```bash
mvn spring-boot:run
```

### 2. **Docker Container**
```bash
docker build -t weather-microservice .
docker run -e WEATHER_API_KEY=key -p 8080:8080 weather-microservice
```

### 3. **Container Orchestration**
```bash
docker-compose up -d
```

### 4. **Cloud Platforms**
- AWS Elastic Beanstalk
- Google Cloud Run
- Azure App Service
- Heroku

## 📈 Enhancement Roadmap

1. **Caching Layer** - Redis for frequent queries
2. **Forecasting** - Extend to 5-day, hourly forecasts
3. **Real-time Updates** - WebSocket for live weather updates
4. **Webhooks** - Alert users on weather changes
5. **Multi-language** - Support different languages
6. **Database** - Store weather history
7. **Swagger/OpenAPI** - Auto-generate API documentation
8. **Authentication** - API key authentication for clients
9. **Rate Limiting** - Protect API from abuse
10. **Monitoring** - Metrics, logs, tracing

## 📚 Key Technologies Explained

### Spring Boot
- Simplifies Spring application development
- Auto-configures dependencies
- Provides production-ready features
- Embedded server (Tomcat)

### RestTemplate
- Synchronous HTTP client
- Handles request/response
- Error handling
- Serialization/deserialization

### Lombok
- Reduces boilerplate code
- Annotations: @Data, @Getter, @Setter, @Builder
- Generates getters, setters, constructors
- Improves code readability

### Jackson
- JSON serialization library
- @JsonProperty - Map JSON keys to fields
- Handles complex nested objects
- Supports custom serializers/deserializers

## 🔍 Debugging Tips

### 1. Check Logs
```properties
logging.level.org.example=DEBUG
```

### 2. Add Debug Point
```java
log.debug("API Response: {}", response);
```

### 3. Verify API Key
```bash
# Test API key directly
curl "https://api.openweathermap.org/data/2.5/weather?q=London&appid=YOUR_KEY"
```

### 4. Monitor Network
- Use browser developer tools
- Check network requests
- Verify response status codes

## 📞 Support & Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [OpenWeatherMap API Docs](https://openweathermap.org/api)
- [Lombok Documentation](https://projectlombok.org/)
- [Jackson Documentation](https://github.com/FasterXML/jackson)

---

**Last Updated:** May 12, 2026  
**Document Version:** 1.0

