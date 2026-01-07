# spring-ioc-beans-from-scratch

A minimal demonstration project showing how Spring XML-based IoC (Inversion of Control) config wires simple beans. The project contains a UserConfig bean and a UserService that is intended to be wired from an XML Spring context.

## Repository structure

- build.gradle - Gradle build file
- gradlew / gradlew.bat - Gradle wrapper
- src/main/java - Java sources
  - com.example.springbootproject.bean.UserConfig - simple POJO with name and className
  - com.example.springbootproject.service.UserService - service that depends on UserConfig
  - com.example.springbootproject.SpringBootProjectApplication - application entry point
- src/main/resources
  - application.properties
  - applicationContext.xml - Spring XML bean definitions

## How to build and run

Prerequisites
- JDK 11+ (or as required by the build.gradle in the repo)
- Git

Build

Unix / macOS:

```bash
./gradlew clean build
