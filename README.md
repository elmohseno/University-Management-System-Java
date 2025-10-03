# University Management System (UMS)

![Language](https://img.shields.io/badge/Language-Java-orange.svg)
![Database](https://img.shields.io/badge/Database-MySQL-blue.svg)
![UI](https://img.shields.io/badge/UI-Java%20Swing-red.svg)
![License](https://img.shields.io/badge/License-MIT-green.svg)

A comprehensive desktop application for managing university operations, built with Java. This system provides a role-based interface for administrators, instructors, and students to interact with a centralized university database.

## 📝 Project Description

The University Management System is a robust, database-driven application designed to streamline academic administration. It features a graphical user interface (GUI) built with **Java Swing** and connects to a **MySQL** database via **JDBC**. The application follows a role-based access control model, offering distinct dashboards and functionalities for three user types: Admins, Instructors, and Students.

## ✨ Key Features

- **Role-Based Access Control**:
  - **Admin Dashboard**: Full CRUD (Create, Read, Update, Delete) capabilities for managing admins, instructors, students, courses, and enrollments.
  - **Instructor Dashboard**: View personal profile, see assigned courses, and manage grades for enrolled students.
  - **Student Dashboard**: View personal profile, see enrolled courses and instructors, and check grades.

- **Modular UI Design**: The user interface is built with modular `JPanel` components, assembled into role-specific dashboards using `JTabbedPane` for a clean and intuitive user experience.

- **Relational Database Backend**: Utilizes a well-structured MySQL database to ensure data integrity and manage complex relationships between students, instructors, courses, and departments.

- **Secure and Robust**: Implements best practices for database interaction, including the use of `PreparedStatement` to prevent SQL injection attacks and `try-with-resources` for proper resource management.

## 🏛️ Architecture

This project is structured based on the **Model-View-Controller (MVC)** architectural pattern to ensure a clean separation of concerns:
- **Model**: A set of POJO (Plain Old Java Object) classes representing the database entities (e.g., `Student`, `Course`, `Instructor`).
- **View**: A collection of Swing components (`JFrame`, `JPanel`) responsible for rendering the user interface.
- **Controller**: Manages the application's logic, handles user input from the View, and interacts with the database.
- **Database**: A dedicated package for managing the JDBC connection to the MySQL database.

## ⚙️ How to Set Up and Run

Follow these steps carefully to run the project on your local machine.

### Prerequisites

Make sure you have the following software installed on your system:
1.  **Java Development Kit (JDK)**: Version 8 or higher.
2.  **MySQL Server**: The database used for this project.
3.  **MySQL Connector/J**: The official JDBC driver for MySQL. You can download the JAR file from the [MySQL official website](https://dev.mysql.com/downloads/connector/j/).
4.  An IDE like **IntelliJ IDEA**, **Eclipse**, or a simple text editor and the command line.

### Step 1: Set Up the Database

1.  **Open your MySQL client** (e.g., MySQL Workbench, or the command-line client).
2.  **Create a new database** for the project. It's recommended to name it `university` as it matches the default connection URL in the code.
    ```sql
    CREATE DATABASE university;
    ```
3.  **Select the newly created database**:
    ```sql
    USE university;
    ```
4.  **Run the schema script**: Execute all the commands in the `University_schema.sql` file provided with this project. This will create all the necessary tables and populate them with initial sample data.

### Step 2: Configure the Project

1.  **Clone the Repository**:
    ```bash
    git clone https://github.com/elmohseno/University-Management-System-Java.git
    cd University-Management-System-Java
    ```

2.  **Add the MySQL Connector JAR**:
    - Create a directory named `lib` in the root of your project.
    - Place the `mysql-connector-j-x.x.x.jar` file you downloaded into this `lib` directory.

3.  **Update Database Credentials (Important!)**:
    - Open the file `src/com/university/database/DBConnection.java`.
    - Locate the following lines and **update the `PASSWORD`** to match your local MySQL root password. You can also change the `USER` and `URL` if your setup is different.
    ```java
    private static final String URL = "jdbc:mysql://localhost:3306/university";
    private static final String USER = "root"; 
    private static final String PASSWORD = "YourMySQLPasswordHere"; 
    ```

### Step 3: Compile and Run

You can compile and run the project either from an IDE or the command line.

**Running from an IDE (e.g., IntelliJ IDEA):**
1.  Open the project in your IDE.
2.  Add the MySQL Connector JAR to the project's libraries/classpath.
    - In IntelliJ: `File` > `Project Structure` > `Modules` > `Dependencies` > `+` > `JARs or directories...` and select the JAR file from the `lib` folder.
3.  Locate the `UMSMain.java` file.
4.  Right-click on it and select `Run 'UMSMain.main()'`.

**Running from the Command Line:**
1.  Open a terminal or command prompt in the root directory of the project.
2.  **Compile the source files**. Make sure to include the MySQL Connector JAR in the classpath.
    - On Windows:
      ```bash
      javac -cp "lib/mysql-connector-j-x.x.x.jar;." -d out src/com/university/database/*.java src/com/university/model/*.java src/com/university/view/*.java src/com/university/controller/*.java src/com/university/*.java
      ```
    - On macOS/Linux:
      ```bash
      javac -cp "lib/mysql-connector-j-x.x.x.jar:." -d out src/com/university/database/*.java src/com/university/model/*.java src/com/university/view/*.java src/com/university/controller/*.java src/com/university/*.java
      ```
    *(Note: Replace `mysql-connector-j-x.x.x.jar` with the actual name of your JAR file. This command compiles all files and places the `.class` files in an `out` directory.)*

3.  **Run the application**:
    - On Windows:
      ```bash
      java -cp "lib/mysql-connector-j-x.x.x.jar;out" com.university.UMSMain
      ```
    - On macOS/Linux:
      ```bash
      java -cp "lib/mysql-connector-j-x.x.x.jar:out" com.university.UMSMain
      ```

## 📄 License

This project is licensed under the MIT License. See the `LICENSE` file for more details.