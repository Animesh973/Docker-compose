
# Docker Compose - Multi-Container Application Deployment

## Project Overview

This project demonstrates multi-container application deployment
using Docker Compose.

It contains three services:

1. Nginx - Web server and reverse proxy.
2. Java Spring Boot - Application server.
3. MySQL - Database server.

## Architecture

User Browser
     |
     v
Nginx Container
     |
     v
Java Spring Boot Container
     |
     v
MySQL Container

## Technologies Used

- Docker
- Docker Compose
- Java 21
- Spring Boot
- Maven
- Nginx
- MySQL 8.0
- Linux Ubuntu

## Project Features

- Multi-container deployment
- Docker bridge networking
- Nginx reverse proxy
- Java application integration
- MySQL database connectivity
- Environment variable configuration
- Persistent Docker volumes
- Container health checks
- Restart policies

## Project Structure

```text
docker-compose-project/
├── compose.yaml
├── .env.example
├── .gitignore
├── README.md
├── app/
│   ├── Dockerfile
│   ├── pom.xml
│   └── src/
│       └── main/
│           ├── java/
│           │   └── com/devops/demo/
│           └── resources/
│               ├── application.properties
│               └── schema.sql
└── nginx/
    └── default.conf
```

## Deployment Steps

### 1. Clone repository

```bash
git clone YOUR_REPOSITORY_URL
```

### 2. Configure environment variables

```bash
cp .env.example .env
nano .env
```

Set your own database passwords.

### 3. Start the application

```bash
docker compose up -d --build
```

### 4. Check containers

```bash
docker compose ps
```

### 5. Access application

```text
http://YOUR_SERVER_PUBLIC_IP:8080
```

### 6. View logs

```bash
docker compose logs -f
```

### 7. Stop application

```bash
docker compose down
```

## Persistent Storage

MySQL data is stored using a named Docker volume:

```text
mysql-data
```

Database records remain available after container recreation
as long as the volume is retained.

## Author

Animesh Jain
