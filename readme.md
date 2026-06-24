# BFHL API

A Spring Boot REST API developed for the BFHL Assignment.

## Live API

**POST Endpoint**

https://bfhl-api-production-b1cd.up.railway.app/bfhl

## GitHub Repository

https://github.com/arpitvirk07/bfhl-api

## Tech Stack

- Java 21
- Spring Boot
- Maven
- Railway

## Features

- Separates odd and even numbers
- Identifies alphabets and special characters
- Calculates sum of all numeric values
- Generates concatenated string from alphabets as per assignment requirements
- Returns response in JSON format

## API Endpoint

### POST /bfhl

### Request Body

```json
{
  "data": ["A", "1", "334", "4", "R", "$"]
}
```

### Sample Response

```json
{
  "is_success": true,
  "user_id": "arpit_kaur_24062026",
  "email": "arpitvirk07@gmail.com",
  "roll_number": "2310993789",
  "odd_numbers": [
    "1"
  ],
  "even_numbers": [
    "334",
    "4"
  ],
  "alphabets": [
    "A",
    "R"
  ],
  "special_characters": [
    "$"
  ],
  "sum": "339",
  "concat_string": "Ra"
}
```

## Running Locally

Clone the repository:

```bash
git clone https://github.com/arpitvirk07/bfhl-api.git
```

Navigate to the project directory:

```bash
cd bfhl-api
```

Run the application:

```bash
./mvnw spring-boot:run
```

The application will start on:

```text
http://localhost:8080
```

## Testing

Using Thunder Client or Postman:

**Method:** POST

**URL:**

```text
http://localhost:8080/bfhl
```

**Header:**

```text
Content-Type: application/json
```

**Body:**

```json
{
  "data": ["A", "1", "334", "4", "R", "$"]
}
```

## Deployment

The application is deployed on Railway:

https://bfhl-api-production-b1cd.up.railway.app/bfhl

---

Developed by Arpit Kaur