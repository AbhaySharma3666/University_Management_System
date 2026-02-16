# University Management System

A comprehensive Java Swing-based desktop application for managing university operations including student and teacher information, leave management, examination records, and fee structure.

## Features

### Student Management
- Add new student records
- View and search student details
- Update student information
- Apply for student leave
- View student leave details
- Enter and view examination marks
- Manage student fee payments

### Teacher Management
- Add new teacher records
- View and search teacher details
- Update teacher information
- Apply for faculty leave
- View faculty leave details

### Examination System
- Enter examination marks
- View examination results
- Generate mark sheets

### Fee Management
- Define fee structure
- Process student fee payments
- Track fee records

### Utilities
- Integrated notepad
- Calculator
- Print functionality for reports

## Technology Stack

- **Language:** Java
- **GUI Framework:** Java Swing
- **Database:** MySQL
- **JDBC Driver:** MySQL Connector/J 9.0.0
- **Additional Libraries:**
  - rs2xml.jar (ResultSet to JTable conversion)
  - jcalendar-1.4.jar (Date picker component)
  - commons-dbutils-1.5.jar (Database utilities)

## Prerequisites

- Java Development Kit (JDK) 8 or higher
- MySQL Server 5.7 or higher
- IDE (IntelliJ IDEA recommended)

## Database Setup (MUST DO BEFORE RUNNING)

### Step 1: Install and Start MySQL Server
1. Download and install MySQL Server 5.7 or higher
2. Start MySQL Server
3. Open MySQL Command Line Client or MySQL Workbench

### Step 2: Create Database and Tables
Run the following SQL commands:

```sql
-- Create database
CREATE DATABASE universitymanagementsystem;
USE universitymanagementsystem;

-- Create login table
CREATE TABLE login (
    username VARCHAR(50) PRIMARY KEY,
    password VARCHAR(50) NOT NULL
);

-- Insert default login credentials
INSERT INTO login VALUES ('admin', 'admin123');

-- Create student table
CREATE TABLE student (
    rollno VARCHAR(20) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    fname VARCHAR(100),
    dob DATE,
    address VARCHAR(200),
    phone VARCHAR(15),
    email VARCHAR(100),
    class_x VARCHAR(10),
    class_xii VARCHAR(10),
    aadhar VARCHAR(20),
    course VARCHAR(50),
    branch VARCHAR(50)
);

-- Create teacher table
CREATE TABLE teacher (
    empid VARCHAR(20) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    fname VARCHAR(100),
    dob DATE,
    address VARCHAR(200),
    phone VARCHAR(15),
    email VARCHAR(100),
    class_x VARCHAR(10),
    class_xii VARCHAR(10),
    aadhar VARCHAR(20),
    education VARCHAR(100),
    department VARCHAR(50)
);

-- Create studentleave table
CREATE TABLE studentleave (
    rollno VARCHAR(20),
    date DATE,
    duration VARCHAR(50),
    reason VARCHAR(200),
    FOREIGN KEY (rollno) REFERENCES student(rollno)
);

-- Create teacherleave table
CREATE TABLE teacherleave (
    empid VARCHAR(20),
    date DATE,
    duration VARCHAR(50),
    reason VARCHAR(200),
    FOREIGN KEY (empid) REFERENCES teacher(empid)
);

-- Create marks table
CREATE TABLE marks (
    rollno VARCHAR(20),
    semester VARCHAR(20),
    marks1 VARCHAR(10),
    marks2 VARCHAR(10),
    marks3 VARCHAR(10),
    marks4 VARCHAR(10),
    marks5 VARCHAR(10),
    FOREIGN KEY (rollno) REFERENCES student(rollno)
);

-- Create fee table
CREATE TABLE fee (
    course VARCHAR(50),
    semester1 VARCHAR(20),
    semester2 VARCHAR(20),
    semester3 VARCHAR(20),
    semester4 VARCHAR(20),
    semester5 VARCHAR(20),
    semester6 VARCHAR(20),
    semester7 VARCHAR(20),
    semester8 VARCHAR(20)
);
```

### Step 3: Update Database Credentials
Edit `src/Project/ConnectionProvider.java` with your MySQL credentials:
```java
final String DB_URL = "jdbc:mysql://localhost:3306/universitymanagementsystem";
final String USERNAME = "root";  // Your MySQL username
final String PASSWORD = "mysql"; // Your MySQL password
```

## Installation

### Step 1: Clone or Download Project
```bash
git clone <repository-url>
```
Or download and extract the ZIP file.

### Step 2: Add JAR Files to Project Libraries (IntelliJ IDEA)

1. Open the project in IntelliJ IDEA
2. Go to **File** → **Project Structure** (or press `Ctrl+Alt+Shift+S`)
3. Select **Modules** from the left panel
4. Click on the **Dependencies** tab
5. Click the **+** button → Select **JARs or directories**
6. Navigate to your project root folder
7. Select the following JAR files one by one:
   - `mysql-connector-j-9.0.0.jar`
   - `jcalendar-1.4.jar`
   - `commons-dbutils-1.5.jar`
8. Click **OK** → **Apply** → **OK**

### Step 3: Build the Project
1. Go to **Build** → **Build Project**
2. Ensure there are no compilation errors

## Running the Application

1. Make sure MySQL Server is running
2. Verify database and tables are created
3. Right-click on `Login.java` → **Run 'Login.main()'**
4. Use default credentials:
   - **Username:** admin
   - **Password:** admin123

## Project Structure

```
University Management System/
├── src/
│   ├── Project/
│   │   └── ConnectionProvider.java
│   ├── icons/
│   ├── Login.java
│   ├── Dashboards.java
│   ├── Add_Student.java
│   ├── Student_Details.java
│   ├── Student_Update_Details.java
│   ├── Student_Leave.java
│   ├── Student_Leave_Details.java
│   ├── Add_Teacher.java
│   ├── Teacher_Details.java
│   ├── Teacher_Update_Details.java
│   ├── Teacher_Leave.java
│   ├── Teacher_Leave_Details.java
│   ├── Enter_Exam_Marks.java
│   ├── ExaminationDetails.java
│   ├── Marks.java
│   ├── FeeStructure.java
│   ├── Fee_form.java
│   ├── About.java
│   └── Splash.java
├── mysql-connector-j-9.0.0.jar
├── rs2xml.jar
├── jcalendar-1.4.jar
└── commons-dbutils-1.5.jar
```

## Usage

1. **Login:** Start the application and enter credentials
2. **Dashboard:** Access all features through the menu bar
3. **Information Menu:** Add new student/teacher records
4. **Details Menu:** View and search existing records
5. **Leave Menu:** Apply for leave (student/faculty)
6. **Leave Details Menu:** View leave applications
7. **Examination Menu:** Enter marks and view results
8. **Update Menu:** Modify student/teacher information
9. **Fee Menu:** Manage fee structure and payments
10. **Utility Menu:** Access notepad and calculator
11. **Exit Menu:** Logout or close application

## Security Note

⚠️ This application uses basic SQL queries which may be vulnerable to SQL injection. For production use, implement prepared statements and proper input validation.

## License

This project is for educational purposes.
