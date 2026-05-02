# Reminder Application - Setup Guide

## Prerequisites
- Java 17+
- MySQL Server
- Maven

## Database Setup
1. Create a database named `reminder_db` in MySQL:
   ```sql
   CREATE DATABASE reminder_db;
   ```
2. The application is configured to use `root` as username and `password` as password. Update `src/main/resources/application.properties` if your credentials are different.

## Running the Application
1. Navigate to the project root:
   ```bash
   cd Remainder
   ```
2. Build the project:
   ```bash
   mvn clean install
   ```
3. Run the application:
   ```bash
   mvn spring-boot:run
   ```
4. Access the app at: `http://localhost:8080`

## Features & Usage
- **Registration**: Create a new account at `register.html`.
- **Dashboard**: Manage your reminders.
- **Notifications**:
  - **Browser**: You will be asked for permission. Alerts trigger when the reminder time is reached.
  - **Email**: Configure your SMTP settings in `application.properties` for this to work.

## Sample Data (Optional)
The table `users` and `reminders` will be created automatically. You can start by registering via the UI, or import the [sample_data.sql](file:///c:/Users/Smart%20Computer/OneDrive/Desktop/Remainder/sample_data.sql) file into your database to get started with test accounts.
