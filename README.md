# Student Management System

## Description
The Student Management System is a Java console-based application that helps manage student records efficiently. Users can add, remove, search, edit, and display student information. The application also stores student data in a file for future use.

## Features
- Add New Student
- Remove Student
- Search Student by Roll Number
- Edit Student Information
- Display All Students
- Save Student Data to File
- Load Student Data from File
- Input Validation
- Menu-Driven Interface

## Technologies Used
- Java
- Object-Oriented Programming (OOP)
- ArrayList
- File Handling
- Serialization
- Scanner Class

## Classes Used

### Student Class
Represents an individual student.

Attributes:
- Name
- Roll Number
- Grade

Methods:
- getName()
- getRollNumber()
- getGrade()
- setName()
- setGrade()
- displayStudent()

### StudentManagementSystem Class
Manages all student operations.

Methods:
- addStudent()
- removeStudent()
- searchStudent()
- editStudent()
- displayAllStudents()
- saveToFile()
- loadFromFile()

### StudentManagement Class
Contains the main method and provides the menu-driven interface.

## How to Run

### Compile
```bash
javac StudentManagement.java
```

### Run
```bash
java StudentManagement
```

## Sample Output

===== STUDENT MANAGEMENT SYSTEM =====

1. Add Student
2. Remove Student
3. Search Student
4. Display All Students
5. Edit Student
6. Save Data
7. Exit

Enter your choice: 1

Enter Student Name: Vidhi
Enter Roll Number: 101
Enter Grade: A

Student Added Successfully!

## File Storage
Student records are stored in:

students.dat

The file is automatically loaded when the application starts and saved when requested or when exiting.

## Project Objective
The objective of this project is to develop a Student Management System using Java that demonstrates object-oriented programming, file handling, data persistence, and user interaction through a console-based interface.

## Author
Vidhi Sontakke
