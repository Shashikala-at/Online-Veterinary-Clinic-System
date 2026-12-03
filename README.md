# Online Veterinary Clinic System

## Project Overview
The **Online Veterinary Clinic System** is a Java-based desktop application developed using Java Swing and MySQL. It helps manage veterinary clinic activities, including pet registration, appointment scheduling, medical records, inventory management, and user authentication.

The system provides a simple graphical interface to organize clinic operations and maintain pet-related information efficiently.

## Technologies Used
- **Programming Language:** Java
- **GUI:** Java Swing
- **Database:** MySQL
- **Database Connectivity:** JDBC
- **IDE:** NetBeans
- **MySQL Connector:** MySQL Connector/J 5.1.49
- **JDK:** Java 8

## Features
- **User Login:** Secure login interface for users.
- **User Registration:** Register new users.
- **Pet Management:** Add and manage pet details.
- **Appointment Scheduling:** Schedule veterinary appointments.
- **Medical Records:** Maintain pet medical information.
- **Inventory Management:** Add and manage clinic inventory.
- **Database Connectivity:** Store and retrieve information using MySQL.

## Project Structure
```text
Online-Veterinary-Clinic-System/
│
├── lib/
│   └── mysql-connector-java-5.1.49.jar
│
├── nbproject/
│   ├── build-impl.xml
│   ├── project.properties
│   └── project.xml
│
├── src/
│   ├── DBConnection.java
│   └── vetclinic/
│       ├── AddInventoryForm.java
│       ├── AddMedicalRecordForm.java
│       ├── AddPetForm.java
│       ├── DBConnection.java
│       ├── LoginForm.java
│       ├── RegisterForm.java
│       ├── ScheduleAppointmentForm.java
│       └── VetClinicGUI.java
│
├── .gitignore
├── build.xml
└── manifest.mf
```

## Requirements
- JDK 8 or later
- NetBeans IDE
- MySQL Server
- MySQL Workbench (optional)
- MySQL Connector/J 5.1.49

## How to Run the Project

1. Clone the repository:
   ```bash
   git clone https://github.com/Shashikala-at/Online-Veterinary-Clinic-System.git
   ```

2. Open NetBeans IDE.

3. Select **File → Open Project**.

4. Choose the downloaded `Online-Veterinary-Clinic-System` folder.

5. Configure MySQL Server and create the required database and tables.

6. Configure the database username and password using the environment variables expected by the database connection classes:
   - `DB_USER`
   - `DB_PASSWORD`

7. Ensure the MySQL Connector JAR is available in the project's `lib` folder.

8. Right-click the project and select **Clean and Build**.

9. Run the project using the main class:
   ```text
   vetclinic.VetClinicGUI
   ```

## Database
The application uses MySQL to store clinic information.

Configure the database names and required tables according to the SQL queries used in the source files.

**Note:** Database schema and sample data must be set up separately before running database-dependent features.

## Future Enhancements
- Online appointment booking
- Veterinary doctor management
- Pet vaccination reminders
- Billing and payment management
- Improved reporting and analytics

## Author
**Shashikala A T**

GitHub: https://github.com/Shashikala-at

## License
This project is developed for educational purposes.
