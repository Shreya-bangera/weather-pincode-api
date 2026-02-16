# Weather Pincode API

Spring Boot REST API to fetch weather information using pincode and date.

## Tech Stack
- Java 17
- Spring Boot
- MySQL
- JPA / Hibernate

## API Endpoint

GET /weather?pincode=411014&for_date=2020-10-15

## Sample Response

{
  "pincode": "411014",
  "date": "2020-10-15",
  "temperature": 30.5,
  "humidity": 65,
  "description": "clear sky",
  "source": "DATABASE"
}

## Run

mvn spring-boot:run
