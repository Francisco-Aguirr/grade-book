# Student Gradebook - Java Console Application

## Overview

As a software engineer committed to continuous learning, I built this Student Gradebook application to deepen my understanding of Java fundamentals. The goal was to move beyond basic syntax and gain practical experience with object-oriented programming, data persistence, and user input validation in a real-world context.

This software is a console-based grade management system that allows users to:
- Add, edit, and delete student records
- Assign and modify grades for each student
- Calculate averages and determine pass/fail status
- Persist all data to CSV files
- Archive deleted students into a separate historical record

My purpose in writing this software was to build a complete, functional Java application from scratch while mastering core concepts such as classes, collections, file I/O, and error handling. This project represents my commitment to writing clean, maintainable, and validated code.

[Software Demo Video] https://youtu.be/Ottm3Exs55g

## Development Environment

**Tools used:**
- Visual Studio Code with Extension Pack for Java
- OpenJDK 21 (LTS)
- Git and GitHub for version control

**Programming language and libraries:**
- Java (standard edition, no external libraries)
- `java.util.ArrayList` – for storing collections of students and grades
- `java.io` (BufferedReader, FileReader, PrintWriter, FileWriter) – for file-based data persistence
- `java.util.Scanner` – for handling console input

All code uses only the Java standard library, with no third-party dependencies.

## Useful Websites

- [Oracle Java Documentation](https://docs.oracle.com/en/java/javase/21/) – Official reference for Java syntax and standard library
- [W3Schools Java Tutorial](https://www.w3schools.com/java/) – Quick syntax reminders and examples
- [Stack Overflow](https://stackoverflow.com/questions/tagged/java) – Helpful for troubleshooting specific errors
- [Adoptium (OpenJDK)](https://adoptium.net/) – Reliable JDK distribution and installation guide
- [GitHub Docs](https://docs.github.com/en) – For version control and repository management

## Future Work

While the current version meets all requirements and functions reliably, I plan to add several improvements:

- **Input validation enhancement** – Add regex-based name validation to prevent special characters and numbers.
- **Graphical user interface (GUI)** – Migrate from console to Java Swing or JavaFX for a more user-friendly experience.
- **Grade reports** – Generate printable or exportable grade reports (PDF or formatted text files).
- **Search functionality** – Allow searching students by name in addition to ID.
- **Grade statistics** – Add class-wide statistics such as highest average, lowest average, and class mean.
- **Unit testing** – Implement JUnit tests to ensure reliability when extending functionality.
