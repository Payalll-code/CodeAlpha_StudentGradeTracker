import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {



    static void loadStudents(ArrayList<Student> students) {

        File file = new File("students.txt");

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                int separator = line.lastIndexOf('|');

                if (separator == -1) {
                    continue;
                }

                String name = line.substring(0, separator);
                double marks = Double.parseDouble(line.substring(separator + 1));

                students.add(new Student(name, marks));
            }

            System.out.println("Previous records loaded!");

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading records!");
        }
    }




    static void saveStudents(ArrayList<Student> students) {

        try (PrintWriter writer = new PrintWriter("students.txt")) {

            for (Student s : students) {
                writer.println(s.name + "|" + s.score);
            }

            System.out.println("Student records saved!");

        } catch (IOException e) {
            System.out.println("Error saving records!");
        }
    }




    static class Student {
        String name;
        double score;

        Student(String name, double score) {
            this.name = name;
            this.score = score;
        }
    }

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            ArrayList<Student> students = new ArrayList<>();
            loadStudents(students);

            while (true) {

            System.out.println("\n===== STUDENT GRADE TRACKER =====");
System.out.println("1. Add Student");
System.out.println("2. Display Students");
System.out.println("3. Summary Report");
System.out.println("4. Search Student");
System.out.println("5. Update Student Marks");
System.out.println("6. Delete Student");
System.out.println("7. Exit");

                System.out.print("Enter your choice: ");

                if (!sc.hasNextInt()) {
                    System.out.println("Please enter a valid menu number!");
                    sc.nextLine();
                    continue;
                }

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Enter student name: ");
                        String name = sc.nextLine().trim();

                        if (name.isEmpty()) {
                            System.out.println("Name cannot be empty!");
                            break;
                        }

                        System.out.print("Enter marks: ");

                        if (!sc.hasNextDouble()) {
                            System.out.println("Please enter valid marks!");
                            sc.nextLine();
                            break;
                        }

                        double marks = sc.nextDouble();
                        sc.nextLine();

                        if (marks >= 0 && marks <= 100) {
    students.add(new Student(name, marks));

    saveStudents(students);  // ADD THIS LINE

    System.out.println("Student added successfully!");
}
                       else {
                            System.out.println("Marks must be between 0 and 100!");
                        }
                        break;

case 2:
   for (Student s : students) {

            String grade;

            if (s.score >= 90) {
                grade = "A+";
            } else if (s.score >= 80) {
                grade = "A";
            } else if (s.score >= 70) {
                grade = "B";
            } else if (s.score >= 60) {
                grade = "C";
            } else if (s.score >= 40) {
                grade = "D";
            } else {
                grade = "Fail";
            }

            System.out.println("Name: " + s.name);
            System.out.println("Marks: " + s.score);
            System.out.println("Grade: " + grade);
            System.out.println("--------------------");
   }

   break;  // IMPORTANT!

                    case 3:
                        if (students.isEmpty()) {
                            System.out.println("No student records found!");
                            break;
                        }

                        double total = 0;
                        double highest = students.get(0).score;
                        double lowest = students.get(0).score;

                        String topper = students.get(0).name;
                        String lowestStudent = students.get(0).name;

                        for (Student s : students) {
                            total += s.score;

                            if (s.score > highest) {
                                highest = s.score;
                                topper = s.name;
                            }

                            if (s.score < lowest) {
                                lowest = s.score;
                                lowestStudent = s.name;
                            }
                        }

                        double average = total / students.size();

                        System.out.println("\n===== SUMMARY REPORT =====");

                        System.out.println("Total Students: " + students.size());
                        System.out.printf("Average Marks: %.2f%n", average);
                        System.out.println("Highest Marks: " + highest);
                        System.out.println("Topper: " + topper);
                        System.out.println("Lowest Marks: " + lowest);
                        System.out.println("Lowest Scorer: " + lowestStudent);
                        break;

                    case 4:
   System.out.print("Enter student name to search: ");
   String searchName = sc.nextLine();

   boolean found = false;

   for (Student s : students) {
       if (s.name.equalsIgnoreCase(searchName)) {

           System.out.println("Student Found!");
           System.out.println("Name: " + s.name);
           System.out.println("Marks: " + s.score);

           found = true;
           break;
       }
   }
    if (!found) {
        System.out.println("Student not found!");
    }

    break;

   case 5:
    System.out.print("Enter student name to update: ");
    String updateName = sc.nextLine();

    boolean updated = false;

    for (Student s : students) {
        if (s.name.equalsIgnoreCase(updateName)) {

            System.out.print("Enter new marks: ");
            if (!sc.hasNextDouble()) {
                System.out.println("Please enter valid marks!");
                sc.nextLine();
                updated = true;
                break;
            }

            double newMarks = sc.nextDouble();
            sc.nextLine();
            if (newMarks >= 0 && newMarks <= 100) {
                s.score = newMarks;
                saveStudents(students);
                System.out.println("Marks updated successfully!");
                updated = true;
            } else {
                System.out.println("Marks must be between 0 and 100!");
                updated = true;
            }
            break;
        }
    }

    if (!updated) {
        System.out.println("Student not found!");
    }
    break;


case 6:
    System.out.print("Enter student name to delete: ");
    String deleteName = sc.nextLine();

    boolean deleted = false;

    for (int i = 0; i < students.size(); i++) {

        if (students.get(i).name.equalsIgnoreCase(deleteName)) {

        students.remove(i);

saveStudents(students);  // ADD THIS LINE

System.out.println("Student deleted successfully!");
            deleted = true;
            break;
        }
    }

    if (!deleted) {
        System.out.println("Student not found!");
    }

    break;

    case 7:
    System.out.println("Thank you for using Student Grade Tracker!");
    return;

                    default:
                        System.out.println("Invalid choice!");
                }
            }
        }
    }
}
