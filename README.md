# Springboot Docker Kubernetes Project

This project is a backend Employee Management REST API built using Spring Boot and MySQL.  
It provides complete CRUD functionality and is integrated with Swagger UI for API documentation and testing.

The application is containerized using Docker and deployed on Kubernetes to demonstrate real-world containerization and orchestration workflow.



## Tech Stack

Java 21  
Spring Boot  
Spring Data JPA  
MySQL  
Swagger (OpenAPI)  
Maven  
Docker  
Kubernetes  



## Project Overview

In this project, I developed a RESTful API to manage employee data.

The application performs full CRUD operations and connects to a MySQL database using Spring Data JPA. Swagger UI is integrated for testing and documentation of the APIs.

The application is packaged using Maven, containerized using Docker, pushed to Docker Hub, and deployed on a Kubernetes cluster using Deployment and Service configuration files.



## Key Features

- Create, Read, Update, and Delete Employees  
- Fetch employee by ID  
- Fetch employees by city  
- Custom query endpoints  
- MySQL database integration  
- Swagger UI integration  
- Docker image creation and push to Docker Hub  
- Kubernetes Deployment and Service configuration  



## Sample API Endpoints

GET     /api/employees  
GET     /api/employees/{empid}  
POST    /api/employees  
PUT     /api/employees/{empid}  
DELETE  /api/employees/{empid}  

Swagger UI:
http://localhost:8080/swagger-ui/index.html



## Docker Commands

mvn clean package  
docker build -t <your-dockerhub-username>/springboot-docker-kubernetes-project .  
docker login  
docker push <your-dockerhub-username>/springboot-docker-kubernetes-project  



## Kubernetes Deployment

kubectl apply -f docker-k8s-demo.yaml  
kubectl get pods  
kubectl get svc  



## Architecture

Client → Controller → Service → Repository → MySQL  
Application → Docker → Kubernetes  



## Author

Amit  
https://github.com/amit-learner123