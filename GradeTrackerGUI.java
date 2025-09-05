import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Student {
    String name;
    ArrayList<Integer> grades;

    Student(String name) {
        this.name = name;
        this.grades = new ArrayList<>();
    }

    void addGrade(int grade) {
        grades.add(grade);
    }

    double calculateAverage() {
        if (grades.isEmpty()) return 0;
        int sum = 0;
        for (int g : grades) sum += g;
        return (double) sum / grades.size();
    }

    int getHighest() {
        if (grades.isEmpty()) return 0;
        int max = grades.get(0);
        for (int g : grades) if (g > max) max = g;
        return max;
    }

    int getLowest() {
        if (grades.isEmpty()) return 0;
        int min = grades.get(0);
        for (int g : grades) if (g < min) min = g;
        return min;
    }

    String getReport() {
        return "\n--- Report for " + name + " ---\n" +
               "Grades: " + grades + "\n" +
               "Average: " + calculateAverage() + "\n" +
               "Highest: " + getHighest() + "\n" +
               "Lowest: " + getLowest() + "\n";
    }
}

public class GradeTrackerGUI {
    static ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        JFrame frame = new JFrame("Student Grade Tracker");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        JTextField nameField = new JTextField(10);
        JTextField gradeField = new JTextField(5);
        JButton addStudentBtn = new JButton("Add Student");
        JButton addGradeBtn = new JButton("Add Grade");
        JButton reportBtn = new JButton("Show Report");
        JButton summaryBtn = new JButton("Summary");
        JTextArea outputArea = new JTextArea(12, 50);
        outputArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(outputArea);

        // Add components to frame
        frame.add(new JLabel("Student Name:"));
        frame.add(nameField);
        frame.add(new JLabel("Grade:"));
        frame.add(gradeField);
        frame.add(addStudentBtn);
        frame.add(addGradeBtn);
        frame.add(reportBtn);
        frame.add(summaryBtn);
        frame.add(scroll);

        // Button Actions
        addStudentBtn.addActionListener(e -> {
            String name = nameField.getText();
            if (!name.isEmpty()) {
                students.add(new Student(name));
                outputArea.setText("Student " + name + " added!\n");
            }
        });

        addGradeBtn.addActionListener(e -> {
            String name = nameField.getText();
            String gradeText = gradeField.getText();
            if (!name.isEmpty() && !gradeText.isEmpty()) {
                int grade = Integer.parseInt(gradeText);
                for (Student s : students) {
                    if (s.name.equalsIgnoreCase(name)) {
                        s.addGrade(grade);
                        outputArea.setText("Grade added to " + name + "\n");
                        return;
                    }
                }
                outputArea.setText("Student not found!\n");
            }
        });

        reportBtn.addActionListener(e -> {
            String name = nameField.getText();
            for (Student s : students) {
                if (s.name.equalsIgnoreCase(name)) {
                    outputArea.setText(s.getReport());
                    return;
                }
            }
            outputArea.setText("Student not found!\n");
        });

        summaryBtn.addActionListener(e -> {
            StringBuilder sb = new StringBuilder("\n===== Summary Report =====\n");
            for (Student s : students) {
                sb.append(s.name)
                  .append(" -> Avg: ").append(s.calculateAverage())
                  .append(", High: ").append(s.getHighest())
                  .append(", Low: ").append(s.getLowest())
                  .append("\n");
            }
            outputArea.setText(sb.toString());
        });

        frame.setVisible(true);
    }
}
