 import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;


public class StudentGradeTracker extends JFrame {

    private final ArrayList<Student> students = new ArrayList<>();
    private final DefaultTableModel tableModel;

    private final JTextField nameField;
    private final JTextField gradeField;

    private final JLabel avgLabel;
    private final JLabel highLabel;
    private final JLabel lowLabel;

    public StudentGradeTracker() {
        setTitle("Student Grade Tracker");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);

        // Layout
        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField(10);
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Grade:"));
        gradeField = new JTextField(5);
        inputPanel.add(gradeField);

        JButton addButton = new JButton("Add Student");
        inputPanel.add(addButton);

        add(inputPanel, BorderLayout.NORTH);

        // Table
        tableModel = new DefaultTableModel(new Object[]{"Name", "Grade"}, 0);
        JTable table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Summary
        JPanel summaryPanel = new JPanel(new GridLayout(3, 1));
        avgLabel = new JLabel("Average: -");
        highLabel = new JLabel("Highest: -");
        lowLabel = new JLabel("Lowest: -");
        summaryPanel.add(avgLabel);
        summaryPanel.add(highLabel);
        summaryPanel.add(lowLabel);
        add(summaryPanel, BorderLayout.SOUTH);

        // Action Listener
        addButton.addActionListener(e -> addStudent());
    }

    private void addStudent() {
        String name = nameField.getText().trim();
        String gradeText = gradeField.getText().trim();

        if (name.isEmpty() || gradeText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both name and grade.");
            return;
        }

        try {
            int grade = Integer.parseInt(gradeText);
            if (grade < 0 || grade > 100) {
                JOptionPane.showMessageDialog(this, "Grade must be between 0 and 100.");
                return;
            }

            Student student = new Student(name, grade);
            students.add(student);
            tableModel.addRow(new Object[]{name, grade});

            nameField.setText("");
            gradeField.setText("");

            updateSummary();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid grade. Please enter a number.");
        }
    }

    private void updateSummary() {
        if (students.isEmpty()) return;

        int sum = 0;
        int high = Integer.MIN_VALUE;
        int low = Integer.MAX_VALUE;

        for (Student s : students) {
            sum += s.grade;
            if (s.grade > high) high = s.grade;
            if (s.grade < low) low = s.grade;
        }

        double avg = sum / (double) students.size();

        avgLabel.setText("Average: " + String.format("%.2f", avg));
        highLabel.setText("Highest: " + high);
        lowLabel.setText("Lowest: " + low);
    }

    // Simple Student class
    static class Student {
        String name;
        int grade;

        Student(String name, int grade) {
            this.name = name;
            this.grade = grade;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentGradeTracker().setVisible(true));
    }
}
