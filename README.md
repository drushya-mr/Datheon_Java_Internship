# Student Grade Management System

A Java-based console application developed as part of the Datheon Java Programming Internship.

## About the Project

The Student Grade Management System is designed to manage student information, record subject marks, calculate academic performance, and generate formatted report cards.

The application uses Object-Oriented Programming concepts and Java Collections to manage student records efficiently.

## Features

- Add new students with unique student IDs.
- Record marks for different subjects.
- Validate marks within the range of 0 to 100.
- Calculate individual student average marks.
- Calculate GPA using a 10-point conversion scale.
- Calculate class average and median.
- Generate formatted student report cards.
- Menu-driven console interface.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- ArrayList
- HashMap
- Collections Framework
- Scanner
- String.format()

## Project Structure

```text
StudentGradeManagement/
│
├── Student.java
├── GradeManager.java
├── README.md
└── .gitignore
```

## How to Run the Project

### Prerequisites

- Java Development Kit (JDK 17 or later)
- Visual Studio Code or any Java-supported IDE

### Compilation

Open the terminal in the project directory and execute:

```bash
javac Student.java GradeManager.java
```

### Execution

```bash
java GradeManager
```

## Application Menu

The application provides the following options:

1. Add Student
2. Record Marks
3. Compute Class Average & Median
4. Generate Report Cards
5. Exit

## GPA Calculation

The application uses a simple 10-point GPA conversion:

```text
GPA = Average Marks / 10
```

Note: This is a simplified conversion and not a university-specific grading formula.

## Testing

The application has been tested for:

- Student registration.
- Recording subject marks.
- Invalid marks validation.
- Class average calculation.
- Class median calculation.
- Report card generation.

## Concepts Implemented

- Classes and Objects
- Constructors
- Encapsulation
- Methods
- ArrayList
- HashMap
- Loops and Conditional Statements
- Exception Handling
- Java Collections

## Author

**Drushya M R**

B.E. Information Science and Engineering