import java.io.*;
import java.util.*;

// Student Class
class Student implements Serializable {

    private String name;
    private int rollNumber;
    private String grade;

    // Constructor
    public Student(String name, int rollNumber, String grade) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.grade = grade;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public String getGrade() {
        return grade;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    // Display Student Details
    public void displayStudent() {
        System.out.println("----------------------------");
        System.out.println("Name        : " + name);
        System.out.println("Roll Number : " + rollNumber);
        System.out.println("Grade       : " + grade);
    }
}

// Student Management System Class
class StudentManagementSystem {

    private ArrayList<Student> students = new ArrayList<>();

    // Add Student
    public void addStudent(Student student) {

        students.add(student);

        System.out.println("Student Added Successfully!");
    }

    // Remove Student
    public void removeStudent(int rollNumber) {

        Student studentToRemove = null;

        for (Student student : students) {

            if (student.getRollNumber() == rollNumber) {
                studentToRemove = student;
            }
        }

        if (studentToRemove != null) {

            students.remove(studentToRemove);

            System.out.println("Student Removed Successfully!");
        }

        else {
            System.out.println("Student Not Found!");
        }
    }

    // Search Student
    public void searchStudent(int rollNumber) {

        for (Student student : students) {

            if (student.getRollNumber() == rollNumber) {

                System.out.println("Student Found:");
                student.displayStudent();

                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    // Display All Students
    public void displayAllStudents() {

        if (students.isEmpty()) {

            System.out.println("No Students Available!");
        }

        else {

            System.out.println("\n===== Student List =====");

            for (Student student : students) {

                student.displayStudent();
            }
        }
    }

    // Edit Student
    public void editStudent(int rollNumber, String newName, String newGrade) {

        for (Student student : students) {

            if (student.getRollNumber() == rollNumber) {

                student.setName(newName);

                student.setGrade(newGrade);

                System.out.println("Student Updated Successfully!");

                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    // Save Data to File
    public void saveToFile() {

        try {

            ObjectOutputStream out =
                    new ObjectOutputStream(
                            new FileOutputStream("students.dat"));

            out.writeObject(students);

            out.close();

            System.out.println("Data Saved Successfully!");

        } catch (Exception e) {

            System.out.println("Error Saving Data!");
        }
    }

    // Load Data from File
    @SuppressWarnings("unchecked")
    public void loadFromFile() {

        try {

            ObjectInputStream in =
                    new ObjectInputStream(
                            new FileInputStream("students.dat"));

            students = (ArrayList<Student>) in.readObject();

            in.close();

            System.out.println("Data Loaded Successfully!");

        } catch (Exception e) {

            System.out.println("No Previous Data Found!");
        }
    }
}

// Main Class
public class StudentManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentManagementSystem sms =
                new StudentManagementSystem();

        sms.loadFromFile();

        int choice;

        do {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");

            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Edit Student");
            System.out.println("6. Save Data");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    if (name.isEmpty()) {

                        System.out.println("Name Cannot Be Empty!");
                        break;
                    }

                    System.out.print("Enter Roll Number: ");
                    int roll = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Grade: ");
                    String grade = sc.nextLine();

                    if (grade.isEmpty()) {

                        System.out.println("Grade Cannot Be Empty!");
                        break;
                    }

                    Student student =
                            new Student(name, roll, grade);

                    sms.addStudent(student);

                    break;

                case 2:

                    System.out.print("Enter Roll Number to Remove: ");
                    int removeRoll = sc.nextInt();

                    sms.removeStudent(removeRoll);

                    break;

                case 3:

                    System.out.print("Enter Roll Number to Search: ");
                    int searchRoll = sc.nextInt();

                    sms.searchStudent(searchRoll);

                    break;

                case 4:

                    sms.displayAllStudents();

                    break;

                case 5:

                    System.out.print("Enter Roll Number to Edit: ");
                    int editRoll = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Grade: ");
                    String newGrade = sc.nextLine();

                    sms.editStudent(editRoll, newName, newGrade);

                    break;

                case 6:

                    sms.saveToFile();

                    break;

                case 7:

                    sms.saveToFile();

                    System.out.println("Thank You!");
                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}