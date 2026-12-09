
import java.util.*;
import java.io.*;

public class StudentResult {

    static ArrayList<Student> students = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {

        loadStudents();

        int choice;

        do {
            System.out.println("\n===== STUDENT RESULT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    saveStudents();
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }

    static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    static String readText(String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }

    static int[] readMarks() {
        int[] marks = new int[5];

        String[] subjects = {
            "Java", "Mathematics", "English",
            "Data Structures", "Digital Electronics"
        };

        for (int i = 0; i < 5; i++) {
            while (true) {
                System.out.print("Enter " + subjects[i] + " marks (0-100): ");
                int mark = readInt();

                if (mark >= 0 && mark <= 100) {
                    marks[i] = mark;
                    break;
                }

                System.out.println("Marks must be between 0 and 100.");
            }
        }

        return marks;
    }

    static Student findStudent(String regNo) {
        for (Student s : students) {
            if (s.registerNumber.equalsIgnoreCase(regNo)) {
                return s;
            }
        }

        return null;
    }

    static void addStudent() {
        String name = readText("Enter student name: ");
        String regNo = readText("Enter register number: ");

        if (findStudent(regNo) != null) {
            System.out.println("Register number already exists!");
            return;
        }

        String department = readText("Enter department: ");
        System.out.print("Enter semester: ");
        int semester = readInt();

        int[] marks = readMarks();

        students.add(new Student(name, regNo, department, semester, marks));

        saveStudents();

        System.out.println("Student added successfully!");
    }

    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student s : students) {
            displayStudent(s);
        }
    }

    static void searchStudent() {
        String regNo = readText("Enter register number to search: ");

        Student s = findStudent(regNo);

        if (s == null) {
            System.out.println("Student not found!");
        } else {
            displayStudent(s);
        }
    }

    static void updateStudent() {
        String regNo = readText("Enter register number to update: ");

        Student s = findStudent(regNo);

        if (s == null) {
            System.out.println("Student not found!");
            return;
        }

        String name = readText("Enter new name: ");
        String department = readText("Enter new department: ");

        System.out.print("Enter new semester: ");
        int semester = readInt();

        System.out.println("Enter updated marks:");
        int[] marks = readMarks();

        s.name = name;
        s.department = department;
        s.semester = semester;
        s.marks = marks;

        saveStudents();

        System.out.println("Student updated successfully!");
    }

    static void deleteStudent() {
        String regNo = readText("Enter register number to delete: ");

        Student s = findStudent(regNo);

        if (s == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.print("Are you sure you want to delete? (yes/no): ");
        String confirmation = sc.nextLine().trim();

        if (confirmation.equalsIgnoreCase("yes")) {
            students.remove(s);
            saveStudents();
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    static void displayStudent(Student s) {
        System.out.println("\n----- STUDENT DETAILS -----");
        System.out.println("Name: " + s.name);
        System.out.println("Register Number: " + s.registerNumber);
        System.out.println("Department: " + s.department);
        System.out.println("Semester: " + s.semester);

        for (int i = 0; i < 5; i++) {
            System.out.println(s.subjects[i] + ": " + s.marks[i]);
        }

        System.out.println("Total: " + s.getTotal());
        System.out.println("Average: " + s.getAverage());
        System.out.println("Grade: " + s.getGrade());
        System.out.println("Result: " + (s.isPassed() ? "PASS" : "FAIL"));
    }

    // Save all student records into a text file
    static void saveStudents() {
        try (BufferedWriter writer =
                 new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Student s : students) {
                writer.write(
                    encode(s.name) + "|" +
                    encode(s.registerNumber) + "|" +
                    encode(s.department) + "|" +
                    s.semester + "|" +
                    s.marks[0] + "|" +
                    s.marks[1] + "|" +
                    s.marks[2] + "|" +
                    s.marks[3] + "|" +
                    s.marks[4]
                );

                writer.newLine();
            }

            System.out.println("Records saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving records: " + e.getMessage());
        }
    }

    // Load student records when the program starts
    static void loadStudents() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("No previous records found. Starting fresh.");
            return;
        }

        try (BufferedReader reader =
                 new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {
                try {
                    String[] data = line.split("\\|", -1);

                    if (data.length != 9) {
                        continue;
                    }

                    String name = decode(data[0]);
                    String regNo = decode(data[1]);
                    String department = decode(data[2]);
                    int semester = Integer.parseInt(data[3]);

                    int[] marks = new int[5];

                    for (int i = 0; i < 5; i++) {
                        marks[i] = Integer.parseInt(data[i + 4]);
                    }

                    if (semester < 1 || semester > 8) continue;

                    boolean validMarks = true;

                    for (int mark : marks) {
                        if (mark < 0 || mark > 100) {
                            validMarks = false;
                            break;
                        }
                    }

                    if (!validMarks || name.isBlank() ||
                        regNo.isBlank() || department.isBlank() ||
                        findStudent(regNo) != null) {
                        continue;
                    }

                    students.add(
                        new Student(name, regNo, department, semester, marks)
                    );

                } catch (RuntimeException e) {
                    System.out.println("Skipping an invalid record.");
                }
            }

            System.out.println(students.size() + " student record(s) loaded.");

        } catch (IOException e) {
            System.out.println("Error loading records: " + e.getMessage());
        }
    }

    // Encode special characters so file records remain readable
    static String encode(String value) {
        return Base64.getEncoder().encodeToString(
            value.getBytes(java.nio.charset.StandardCharsets.UTF_8)
        );
    }

    static String decode(String value) {
        return new String(
            Base64.getDecoder().decode(value),
            java.nio.charset.StandardCharsets.UTF_8
        );
    }
}
