# Parking Lot LLD

A simple Low Level Design (LLD) implementation of a Parking Lot System using Java and Spring Boot.

## Features
- Park vehicle
- Vacate parking spot
- Find available parking spot
- Fetch parking spot details
- Support for different vehicle and parking spot types

## Tech Stack
- Java
- Spring Boot
- REST APIs
- Lombok

## Design Concepts Used
- Abstraction
- Inheritance
- Polymorphism
- Enums
- Service Layer Design
- 

## APIs
- `POST /parking/park`
- `POST /parking/find`
- `PUT /parking/vacate/{spotNumber}`
- `GET /parking/{spotNumber}`

## Future Improvements
- Multi-floor parking
- Ticket generation
- Payment integration
- Slot reservation
- Admin dashboard