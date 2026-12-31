# Student Attendance System using Java Collection Framework

A simple console-based Java project to manage student details and attendance.

## Features
1. Add a student
2. View all students
3. Mark a student present for a date
4. View a student's attendance records
5. View attendance summary
6. Delete a student

## Java Collection Framework Used
- `ArrayList` stores student records and attendance dates.
- `HashMap` connects each student ID with their attendance dates.

## Requirements
- Java JDK 8 or later

## How to Run
1. Open a terminal in this project folder.
2. Compile the program:
   ```bash
   javac Main.java
   ```
3. Run the program:
   ```bash
   java Main
   ```

## Note
This is a beginner-friendly console project. Data is stored in memory, so records are cleared when the program closes. Attendance marking in this version records a PRESENT entry for the selected date.
