
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;

public class StudentGradeTrackerGUI {

static void saveStudents(DefaultTableModel model) {

    try (PrintWriter writer = new PrintWriter(
            new FileWriter("students.txt"))) {

        for (int i = 0; i < model.getRowCount(); i++) {

            String name = model.getValueAt(i, 0).toString();
            String marks = model.getValueAt(i, 1).toString();

            writer.println(name + "," + marks);
        }

    } catch (IOException ex) {

        JOptionPane.showMessageDialog(
                null, "Error saving student records!"
        );
    }
}

static void loadStudents(DefaultTableModel model) {

    File file = new File("students.txt");

    if (!file.exists()) {
        return;
    }

    try (BufferedReader reader =
            new BufferedReader(new FileReader(file))) {

        String line;

        while ((line = reader.readLine()) != null) {

            String[] data = line.split(",");

            if (data.length == 2) {

                String name = data[0];
                double marks = Double.parseDouble(data[1]);

                model.addRow(new Object[]{
                    name,
                    marks,
                    calculateGrade(marks)
                });
            }
        }

    } catch (IOException | NumberFormatException ex) {

        JOptionPane.showMessageDialog(
            null, "Error loading student records!"
        );
    }
}


    // Calculate student grade
    static String calculateGrade(double marks) {

        if (marks >= 90) return "A+";
        else if (marks >= 80) return "A";
        else if (marks >= 70) return "B";
        else if (marks >= 60) return "C";
        else if (marks >= 40) return "D";
        else return "Fail";
    }

    public static void main(String[] args) {

        // Create frame
        JFrame frame = new JFrame("Student Grade Tracker");

        frame.setSize(800, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        // Create table
        String[] columns = {"Student Name", "Marks", "Grade"};

        DefaultTableModel model =
                new DefaultTableModel(columns, 0);
                loadStudents(model);

                JTable table = new JTable(model);
        table.setRowHeight(30);
table.setFont(new Font("Arial", Font.PLAIN, 14));

table.getTableHeader().setFont(
    new Font("Arial", Font.BOLD, 14)
);

table.getTableHeader().setBackground(
    new Color(25, 55, 100)
);

table.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);

        // Create heading
       JLabel heading =
        new JLabel("STUDENT GRADE TRACKER");

heading.setFont(new Font("Arial", Font.BOLD, 28));
heading.setForeground(new Color(25, 55, 100));
heading.setHorizontalAlignment(JLabel.CENTER);
heading.setBorder(
        BorderFactory.createEmptyBorder(20, 10, 20, 10)
);

        // Create buttons
        JButton addButton = new JButton("Add Student");
        JButton displayButton = new JButton("Display Students");
        JButton searchButton = new JButton("Search Student");
        JButton updateButton = new JButton("Update Marks");
        JButton deleteButton = new JButton("Delete Student");
        JButton summaryButton = new JButton("Summary Report");
        JButton[] buttons = {
    addButton,
    displayButton,
    searchButton,
    updateButton,
    deleteButton,
    summaryButton
};

for (JButton button : buttons) {

    button.setFont(new Font("Arial", Font.BOLD, 12));
    button.setFocusPainted(false);
    button.setBackground(new Color(25, 55, 100));
    button.setForeground(Color.WHITE);
}

        // 1. Add Student
        addButton.addActionListener(e -> {

            String name = JOptionPane.showInputDialog(
                    frame, "Enter student name:"
            );

            if (name == null || name.trim().isEmpty()) {
                return;
            }

// Check duplicate student
boolean alreadyExists = false;

for (int i = 0; i < model.getRowCount(); i++) {

    String existingName =
        model.getValueAt(i, 0).toString();

    if (existingName.equalsIgnoreCase(name.trim())) {
        alreadyExists = true;
        break;
    }
}

if (alreadyExists) {

    JOptionPane.showMessageDialog(
        frame, "This student already exists!"
    );

    return;
}


            String marksInput = JOptionPane.showInputDialog(
                    frame, "Enter student marks:"
            );

            if (marksInput == null) {
                return;
            }

            try {

                double marks = Double.parseDouble(marksInput);

                if (marks >= 0 && marks <= 100) {

                    model.addRow(new Object[]{
                            name.trim(),
                            marks,
                            calculateGrade(marks)
                    });
                    saveStudents(model);

                    JOptionPane.showMessageDialog(
                            frame, "Student Added Successfully!"
                    );

                } else {

                    JOptionPane.showMessageDialog(
                            frame, "Marks must be between 0 and 100!"
                    );
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        frame, "Please enter valid marks!"
                );
            }
        });

        // 2. Display Students
        displayButton.addActionListener(e -> {

            if (model.getRowCount() == 0) {

                JOptionPane.showMessageDialog(
                        frame, "No student records found!"
                );

            } else {

                JOptionPane.showMessageDialog(
                        frame,
                        "Total Students: " + model.getRowCount()
                );
            }
        });

        // 3. Search Student
     
searchButton.addActionListener(e -> {

    String searchName = JOptionPane.showInputDialog(
        frame, "Enter student name to search:"
    );

    if (searchName == null || searchName.trim().isEmpty()) {
        return;
    }

    boolean found = false;

    for (int i = 0; i < model.getRowCount(); i++) {

        String existingName =
            model.getValueAt(i, 0).toString();

        if (existingName.equalsIgnoreCase(searchName.trim())) {

            JOptionPane.showMessageDialog(
                frame,
                "Student Found!\n" +
                "Name: " + model.getValueAt(i, 0) +
                "\nMarks: " + model.getValueAt(i, 1) +
                "\nGrade: " + model.getValueAt(i, 2)
            );

            found = true;
            break;
        }
    }

    if (!found) {
        JOptionPane.showMessageDialog(
            frame, "Student not found!"
        );
    }
});

        // 4. Update Marks
        updateButton.addActionListener(e -> {

            String updateName = JOptionPane.showInputDialog(
                    frame, "Enter student name to update:"
            );

            if (updateName == null || updateName.trim().isEmpty()) {
                return;
            }

            boolean found = false;

            for (int i = 0; i < model.getRowCount(); i++) {

                String name =
                        model.getValueAt(i, 0).toString();

                if (name.equalsIgnoreCase(updateName.trim())) {

                    String input = JOptionPane.showInputDialog(
                            frame, "Enter new marks:"
                    );

                    if (input == null) {
                        return;
                    }

                    try {

                        double newMarks = Double.parseDouble(input);

                        if (newMarks >= 0 && newMarks <= 100) {

                            model.setValueAt(newMarks, i, 1);

                            model.setValueAt(
                                    calculateGrade(newMarks), i, 2
                            );
                            saveStudents(model);

                            JOptionPane.showMessageDialog(
                                    frame, "Marks updated successfully!"
                            );

                        } else {

                            JOptionPane.showMessageDialog(
                                    frame,
                                    "Marks must be between 0 and 100!"
                            );
                        }

                    } catch (NumberFormatException ex) {

                        JOptionPane.showMessageDialog(
                                frame, "Please enter valid marks!"
                        );
                    }

                    found = true;
                    break;
                }
            }

            if (!found) {

                JOptionPane.showMessageDialog(
                        frame, "Student not found!"
                );
            }
        });

        // 5. Delete Student
        deleteButton.addActionListener(e -> {

            String deleteName = JOptionPane.showInputDialog(
                    frame, "Enter student name to delete:"
            );

            if (deleteName == null || deleteName.trim().isEmpty()) {
                return;
            }

            boolean deleted = false;

            for (int i = 0; i < model.getRowCount(); i++) {

                String name =
                        model.getValueAt(i, 0).toString();

                if (name.equalsIgnoreCase(deleteName.trim())) {

                   
                    saveStudents(model);

                  
int confirm = JOptionPane.showConfirmDialog(
    frame,
    "Are you sure you want to delete " + name + "?",
    "Confirm Delete",
    JOptionPane.YES_NO_OPTION
);

if (confirm == JOptionPane.YES_OPTION) {

    model.removeRow(i);
    saveStudents(model);

    JOptionPane.showMessageDialog(
        frame, "Student deleted successfully!"
    );

} else {

    JOptionPane.showMessageDialog(
        frame, "Deletion cancelled!"
    );
}


                    deleted = true;
                    break;
                }
            }

            if (!deleted) {

                JOptionPane.showMessageDialog(
                        frame, "Student not found!"
                );
            }
        });

        // 6. Summary Report
        summaryButton.addActionListener(e -> {

            int count = model.getRowCount();

            if (count == 0) {

                JOptionPane.showMessageDialog(
                        frame, "No student records found!"
                );

                return;
            }

            double total = 0;
            double highest = -1;
            double lowest = 101;

            String topper = "";
            String lowestStudent = "";

            for (int i = 0; i < count; i++) {

                String studentName =
                        model.getValueAt(i, 0).toString();

                double score = Double.parseDouble(
                        model.getValueAt(i, 1).toString()
                );

                total += score;

                if (score > highest) {
                    highest = score;
                    topper = studentName;
                }

                if (score < lowest) {
                    lowest = score;
                    lowestStudent = studentName;
                }
            }

            double average = total / count;

            JOptionPane.showMessageDialog(
                    frame,
                    "===== SUMMARY REPORT =====\n\n" +
                    "Total Students: " + count +
                    "\nAverage Marks: " + String.format("%.2f", average) +
                    "\nHighest Marks: " + highest +
                    "\nTopper: " + topper +
                    "\nLowest Marks: " + lowest +
                    "\nLowest Scorer: " + lowestStudent
            );
        });

        // Create panel
        JPanel panel = new JPanel();

        panel.setLayout(new GridLayout(1, 6, 10, 10));

        panel.add(addButton);
        panel.add(displayButton);
        panel.add(searchButton);
        panel.add(updateButton);
        panel.add(deleteButton);
        panel.add(summaryButton);

        // Set layout
        frame.setLayout(new BorderLayout(10, 10));
        frame.getContentPane().setBackground(
    new Color(240, 245, 250)
);

        frame.add(heading, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(panel, BorderLayout.SOUTH);

        // Show window
        frame.setVisible(true);
    }
}
