# Dataset Management API

Spring Boot REST API project using:

- Spring Boot 4.0.2
- Spring Data JPA
- H2 In-Memory Database
- Lombok
- JUnit & Mockito for Testing

---

# 📌 Project Overview

This application allows you to:

- Insert records into a dataset
- Retrieve records by dataset name
- Store dynamic JSON data
- Test APIs using Postman
- Run unit tests using JUnit (TDD approach)

---

# ⚙️ Prerequisites

Make sure you have installed:

- Java 17+
- Maven 3.8+
- Postman (for API testing)
- IntelliJ / VS Code (optional)

---

# 🚀 How to Run the Application

## Step 1: Clone the Project

```bash
git clone <your-repository-url>
cd Assesmen
mvn clean install
mvn spring-boot:run

##Application Details

Base URL: http://localhost:8080

H2 Console: http://localhost:8080/h2-console


## API Endpoints
http://localhost:8080/api/dataset/{datasetName}/record
http://localhost:8080/api/dataset/employee_dataset/record

Request Body (JSON)
{
  "name": "Niraj",
  "age": 25,
  "city": "Pune"
}

Expected Response
{
  "message": "Record added successfully",
  "dataset": "DATASET_RECORDS",
  "recordId": 1
}


Project Structure
src/main/java
 ├── controller
 ├── service
 ├── repository
 ├── entity

src/test/java
 ├── service tests

