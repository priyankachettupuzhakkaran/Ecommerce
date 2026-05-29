# Ecommerce Microservices Application

This project is a Dockerized Ecommerce Microservices Application built using Spring Boot, MySQL, Kafka, and Docker Compose.

## Services Included

* User Service
* Order Service
* Inventory Service
* Payment Service
* Kafka
* Zookeeper
* MySQL Databases

---

# Prerequisites

Install the following:

* Docker Desktop

Download:

https://www.docker.com/products/docker-desktop/

---

# Running The Application

## Start Containers

Run:

```bash
docker compose -f docker-compose.test.yml up -d
```

This command will:

* Pull images from Docker Hub
* Create containers
* Start all services

---

# Verify Containers

Run:

```bash
docker ps
```

Ensure all containers are in `Up` state.

---

# API Endpoints

## User Service

http://localhost:9095

## Order Service

http://localhost:8081

## Inventory Service

http://localhost:8083

## Payment Service

http://localhost:8084

---

# Stop Application

```bash
docker compose -f docker-compose.test.yml down
```

---

# View Logs

## User Service Logs

```bash
docker logs user-service
```

## Live Logs

```bash
docker logs -f user-service
```

---

# Docker Hub Images

The application uses the following Docker images:

* priyankachettupuzhakkaran/user-service:v1.0
* priyankachettupuzhakkaran/order-service:v1.0
* priyankachettupuzhakkaran/inventory-service:v1.0
* priyankachettupuzhakkaran/payment-service:v1.0

---

# Environment Variables

Copy:

```bash
.env.example
```

to:

```bash
.env
```

and update values if required.

---

# Notes

* Ensure ports are free before starting containers.
* Docker Desktop must be running before executing Docker Compose commands.
* MySQL data is persisted using Docker volumes.
