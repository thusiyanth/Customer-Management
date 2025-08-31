# Customer-Management
# Customer Management Backend

## Overview
This is a **RESTful API backend** for the Customer Management system.  
It provides endpoints to **add, view, and delete customer records**, and works seamlessly with an Angular frontend.

## Features
- Create a new customer with details:
  - Name, Email, Phone, Mobile, Address, City ID, Identification Number
  - Legal Entity and Existing Customer flags
- Retrieve all customers
- Retrieve a single customer by ID
- Delete a customer by ID
- CORS enabled for `http://localhost:4200` to work with Angular frontend

## Tech Stack
- **Java 17+**
- **Spring Boot 3+**
- **Spring Data JPA**
- ** Oracle Database**
- **Lombok** for reducing boilerplate code
- **Validation** using `javax.validation`
- **REST API** for frontend integration

## Database Setup
By default, uses **H2 in-memory database** for easy testing.


