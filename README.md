# Log Analytics & Monitoring Platform

A REST API monitoring platform built using **Java and Spring Boot** to track API requests, monitor response times, analyze HTTP status codes, and visualize performance metrics through a custom dashboard.

## Technologies Used

- **Backend:** Java, Spring Boot
- **Monitoring:** Micrometer, Prometheus
- **Frontend:** HTML, CSS, JavaScript
- **Build Tool:** Maven
- **Logging:** SLF4J, Jackson

## Features

- Tracks API requests using Spring Boot filters.
- Records HTTP methods, endpoints, status codes, and response times.
- Maintains request history in memory.
- Stores structured JSON logs in a log file.
- Collects API performance metrics using Micrometer.
- Integrates Prometheus for metrics collection.
- Custom dashboard displaying:
  - Total and successful requests
  - Failed requests and success rate
  - Average, fastest, and slowest response times
  - HTTP status code distribution
  - API failure analysis
  - Endpoint response-time analysis

## Architecture

1. Client sends an HTTP request.
2. Spring Boot Logging Filter intercepts the request.
3. The controller processes the request and returns a response.
4. The filter records request details and response time.
5. Request data is logged as JSON and stored in memory.
6. Micrometer collects API performance metrics.
7. Prometheus scrapes and stores the metrics.
8. The custom dashboard retrieves request history and displays analytics.

## Project Structure

```text
src/main/java/com/loganalytics/log_monitoring/
    controller/
    filter/
    model/
    service/
    util/

src/main/resources/
    static/
        index.html
        style.css
        script.js
    application.properties
```

## How to Run

### 1. Clone the repository

```bash
git clone https://github.com/Dheemanth30/log-analytics-monitoring-platform.git
```

### 2. Navigate to the project

```bash
cd log-analytics-monitoring-platform
```

### 3. Start the Spring Boot application

Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

### 4. Open the dashboard

```text
http://localhost:8080
```

### 5. Test the APIs

```text
GET http://localhost:8080/api/hello
GET http://localhost:8080/api/users
GET http://localhost:8080/api/logs
```

### 6. View Prometheus metrics

```text
http://localhost:8080/actuator/prometheus
```

Prometheus must be configured and running separately to collect and store metrics.

## Future Improvements

- Persistent storage for request history.
- Real-time dashboard updates.
- API failure alerts and anomaly detection.

---

**Developed by Dheemanth**  
[GitHub](https://github.com/Dheemanth30)
