# Object-Oriented Student Management System

##  Project Overview

The purpose of this project is to develop a simple student management system using Java and the fundamental principles of object-oriented programming (OOP). The program stores student information, manages academic records, and performs calculations based on GPA and earned credits.

The project consists of three classes: Student, Course, and Main. The Student class manages individual student information, while the Course class organizes students within a course and calculates academic statistics. The Main class connects these classes and demonstrates their functionality using six student objects.

The project applies several Java concepts introduced during the lectures, including data types, variables, constructors, methods, encapsulation, arrays of objects, loops, conditional statements, and static methods. These concepts help organize the program, control access to data, and reduce code duplication.

##  Class Descriptions

### 1. Student Class

The Student class represents an individual student and stores academic and personal information. All fields are declared as private to prevent direct access from other classes.

#### Private Fields

| Field | Data Type | Description |
|---|---|---|
| name | String | Student name |
| id | String | Student identification number |
| major | String | Academic program |
| gpa | double | Current grade point average |
| credits | int | Total earned credits |

#### Constructor

The constructor accepts three parameters: name, id, and major. The initial GPA is set to 0.0, and the number of credits is set to 0.

#### Getters and Setters

Getters provide access to private fields, while setters allow their values to be modified. Validation is applied to GPA and credits to prevent invalid numerical values.

#### Additional Methods

| Method | Description |
|---|---|
| addCredits(int c) | Increases the number of earned credits. |
| updateGPA(double newGPA) | Updates the student's current GPA. |
| isHonors() | Returns true if the GPA is greater than or equal to 3.5. |
| toString() | Returns student information as formatted text. |

### 2. Course Class

The Course class represents an academic course and manages the students enrolled in it.

#### Private Fields

| Field | Data Type | Description |
|---|---|---|
| courseName | String | Name of the course |
| instructor | String | Name of the instructor |
| students | Student[] | Array of Student objects |

#### Constructor

The constructor accepts the course name, instructor name, and array size. It initializes an array that stores references to Student objects.

#### Required Methods

| Method | Description |
|---|---|
| addStudent(Student s, int index) | Adds a student to the array at the specified index. |
| courseAverageGPA() | Calculates the average GPA of enrolled students. |
| highestCreditStudent() | Returns the student with the highest number of credits. |
| toString() | Returns a summary of the course information. |

#### Composition Relationship

The Course class contains an array of Student objects, demonstrating a has-a relationship between the two classes. It accesses student information through public methods rather than directly accessing private fields.

This structure allows the Student class to be reused and the Course class to perform calculations without duplicating student information.

### 3. Main Class

The Main class is responsible for executing the program and demonstrating the interaction between the Student and Course classes.

Six student objects are created, their GPAs and credits are updated, and they are added to an academic course. The program displays student information, course statistics, and the results of array processing.

#### Static Methods

| Method | Description |
|---|---|
| getTopStudent(Student[] arr) | Finds the student with the highest GPA. |
| countHonors(Student[] arr) | Counts students whose GPA is at least 3.5. |
| totalCredits(Student[] arr) | Calculates the total number of earned credits. |

Loops and conditional statements are used to process student records, compare values, and calculate academic statistics.

##  Instructions to Compile and Run

### Requirements

- Java Development Kit (JDK)
- IntelliJ IDEA or another Java IDE

### Running the Program Using the Terminal

1. Open the project directory.
2. Navigate to the src folder:

```bash
cd src
```

3. Compile all Java files:

```bash
javac *.java
```

4. Run the main program:

```bash
java Main
```

### Running the Program Using IntelliJ IDEA

1. Open the project in IntelliJ IDEA.
2. Ensure that the JDK is configured.
3. Open Main.java in the src folder.
4. Click the Run button next to the main method.
5. View the program results in the Run console.

### Expected Output

The program displays:

- Information about all six students.
- Course information and average GPA.
- The student with the highest number of credits.
- The student with the highest GPA.
- The number of honors students.
- The total number of earned credits.
##  Screenshots

### 1. Student Information

The following screenshots demonstrate the creation of six Student objects and the display of their academic records using the toString() method. Each record includes the student's name, ID, major, GPA, earned credits, and honors status.

![Student Information Part 1](docs/screenshots/students-part1.jpeg)

![Student Information Part 2](docs/screenshots/students-part2.jpeg)

### 2. Course Information

The program displays the course name, instructor, number of enrolled students, and average GPA. All six students have been successfully added to the course.

![Course Information](docs/screenshots/course-information.jpeg)

### 3. Course Statistics

The program calculates the average GPA of enrolled students and identifies the student with the highest number of earned credits.

The average GPA is 3.46, and Arman has the highest number of credits, with a total of 35.

![Course Statistics](docs/screenshots/course-statistics.jpeg)

### 4. Student Array Analysis

The final section demonstrates the results of three separate static methods used to process the array of Student objects.

| Calculation | Result |
|---|---|
| Highest GPA student | Dana |
| Highest GPA | 3.95 |
| Number of honors students | 4 |
| Total earned credits | 170 |

![Student Array Analysis](docs/screenshots/array-analysis.jpeg)

The program finishes with exit code 0, confirming successful execution without runtime errors during this run.

##  Reflection

During this assignment, I learned how to create classes and objects in Java, implement constructors, and use getters and setters to access private fields. One of the main challenges was understanding how separate classes interact with each other within a single program. Working with arrays of objects and implementing methods for academic calculations also required additional practice.

This project helped me understand the importance of encapsulation and object-oriented programming. Encapsulation provides controlled access to data and helps prevent invalid values. Dividing the program into separate classes makes the code more organized, readable, and easier to modify. For example, new students can be added without changing the structure of the Student and Course classes. Through this assignment, I developed a better understanding of Java programming and the practical application of OOP principles.