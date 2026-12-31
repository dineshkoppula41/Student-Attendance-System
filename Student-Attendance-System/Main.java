import java.util.*;

public class Main {

    static class Student {
        int id;
        String name;

        Student(int id, String name) {
            this.id = id;
            this.name = name;
        }
    }

    static ArrayList<Student> students = new ArrayList<>();
    static HashMap<Integer, ArrayList<String>> attendance = new HashMap<>();
    static Scanner sc = new Scanner(System.in);
    static int nextId = 1;

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== STUDENT ATTENDANCE SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Mark Attendance");
            System.out.println("4. View Attendance");
            System.out.println("5. Attendance Summary");
            System.out.println("6. Delete Student");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice = readInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    markAttendance();
                    break;
                case 4:
                    viewAttendance();
                    break;
                case 5:
                    attendanceSummary();
                    break;
                case 6:
                    deleteStudent();
                    break;
                case 7:
                    System.out.println("Thank you for using the system!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    static int readInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            sc.next();
        }
        int value = sc.nextInt();
        sc.nextLine();
        return value;
    }

    static void addStudent() {
        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        Student student = new Student(nextId++, name);
        students.add(student);
        attendance.put(student.id, new ArrayList<String>());
        System.out.println("Student added successfully. Student ID: " + student.id);
    }

    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("\n--- Student List ---");
        System.out.printf("%-10s %-20s%n", "ID", "Name");
        for (Student s : students) {
            System.out.printf("%-10d %-20s%n", s.id, s.name);
        }
    }

    static void markAttendance() {
        if (students.isEmpty()) {
            System.out.println("Add students first.");
            return;
        }

        viewStudents();
        System.out.print("Enter student ID: ");
        int id = readInt();

        Student student = findStudent(id);
        if (student == null) {
            System.out.println("Student ID not found.");
            return;
        }

        System.out.print("Enter date (DD-MM-YYYY): ");
        String date = sc.nextLine().trim();

        if (date.isEmpty()) {
            System.out.println("Date cannot be empty.");
            return;
        }

        ArrayList<String> dates = attendance.get(id);
        if (dates.contains(date)) {
            System.out.println("Attendance already marked for this date.");
            return;
        }

        dates.add(date);
        System.out.println("Attendance marked PRESENT for " + student.name + ".");
    }

    static void viewAttendance() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.print("Enter student ID: ");
        int id = readInt();
        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student ID not found.");
            return;
        }

        ArrayList<String> dates = attendance.get(id);
        System.out.println("\nAttendance for " + student.name + ":");
        if (dates.isEmpty()) {
            System.out.println("No attendance records found.");
        } else {
            for (String date : dates) {
                System.out.println(date + " - PRESENT");
            }
        }
    }

    static void attendanceSummary() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("\n--- Attendance Summary ---");
        System.out.printf("%-10s %-20s %-15s%n", "ID", "Name", "Present Days");

        for (Student s : students) {
            int presentDays = attendance.get(s.id).size();
            System.out.printf("%-10d %-20s %-15d%n",
                    s.id, s.name, presentDays);
        }
    }

    static void deleteStudent() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        viewStudents();
        System.out.print("Enter student ID to delete: ");
        int id = readInt();
        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student ID not found.");
            return;
        }

        students.remove(student);
        attendance.remove(id);
        System.out.println("Student deleted successfully.");
    }

    static Student findStudent(int id) {
        for (Student s : students) {
            if (s.id == id) {
                return s;
            }
        }
        return null;
    }
}
