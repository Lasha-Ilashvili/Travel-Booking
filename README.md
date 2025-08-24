# TravelBooking

TravelBooking is a backend application for managing travel bookings, services, and users. It provides RESTful APIs for booking flights, hotels, tours, and more, with robust validation, logging, and scheduled jobs.

## Tech Stack
- Java 21
- Spring Boot
- Oracle Cloud (deployment)
- Docker
- Maven
- JPA/Hibernate
- Swagger (OpenAPI)

## Setup Instructions

### Running Locally
1. Clone the repository:
   ```bash
   git clone <your-repo-url>
   cd TravelBooking
   ```
2. Build the project:
   ```bash
   ./mvnw clean package
   ```
3. Run with Docker:
   ```bash
   docker-compose up --build
   ```
   Or run locally:
   ```bash
   ./mvnw spring-boot:run
   ```

### Environment Variables
- Configure database and cloud settings in `src/main/resources/application.yaml` and `docker-compose.yml`.

## API Documentation
- **Swagger UI:** [http://84.8.103.217:8080/swagger-ui/index.html#/](http://84.8.103.217:8080/swagger-ui/index.html#/)
- **Postman Workspace:** [https://web.postman.co/workspace/26e7ae3a-4cee-4a43-8161-df28f5915c0e](https://web.postman.co/workspace/26e7ae3a-4cee-4a43-8161-df28f5915c0e)

## Main Features
- User registration, authentication, and management
- Booking creation, filtering, and cancellation
- Travel service management (flights, hotels, tours)
- Scheduled job for expiring services and completing bookings
- Custom validation and global exception handling
- Aspect-based programming for logging and authorization

## Directory Structure
- `src/main/java/com/finalproject/travelbooking/`
  - `booking/` - Booking domain, entities, controllers, mappers
  - `travelservice/` - Travel service domain, entities, controllers, mappers
  - `user/` - User domain, entities, controllers, mappers
  - `util/` - Utilities, jobs, logging, validation
- `src/main/resources/` - Configuration properties

## Contributing
Pull requests are welcome. Addition of any new Travel Service requires updating the `TravelServiceType` enum and minimal changes in relevant flow.

## License
This project is licensed under the MIT License.