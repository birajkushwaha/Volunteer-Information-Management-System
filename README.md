# Volunteer Information Management System

## Overview
A Spring Boot REST API for managing volunteer information. The application allows users to create, view, update, and delete volunteer records using MongoDB as the database.

## Features
- Create Volunteer
- Get All Volunteers
- Get Volunteer By ID
- Update Volunteer
- Delete Volunteer

## Tech Stack
- Java
- Spring Boot
- MongoDB
- Maven
- Postman

## API Endpoints

| Method | Endpoint |
|----------|----------|
| POST | /volunteer |
| GET | /volunteer |
| GET | /volunteer/{id} |
| PUT | /volunteer/{id} |
| DELETE | /volunteer/{id} |

## How To Run

1. Clone the repository
2. Start MongoDB
3. Configure application.properties
4. Run the Spring Boot application
5. Test APIs using Postman

## Screenshots

### Create Volunteer
![POST](screenshots/POST.png)

### Get All Volunteers
![GET ALL](screenshots/GET-ALL.png)

### Get Volunteer By ID
![GET BY ID](screenshots/GET-BY-ID.png)

### Update Volunteer
![PUT](screenshots/PUT.png)

### Delete Volunteer
![DELETE](screenshots/DELETE.png)

### MongoDB Database
![MongoDB](screenshots/MongoDB.png)