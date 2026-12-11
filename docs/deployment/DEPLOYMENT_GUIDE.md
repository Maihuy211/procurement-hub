# Deployment Guide

Each microservice packages an independent Spring Boot JAR and minimal non-root `eclipse-temurin:21-jre-alpine` Dockerfile (or `python:3.12-slim` for `ai-service`). Initial staging/production targets Ubuntu VPS with Nginx TLS termination and Docker Compose.
