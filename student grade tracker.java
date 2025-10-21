import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class StudentGradeTracker extends JFrame implements ActionListener {
    private JTextField nameField, marks1Field, marks2Field, marks3Field;
    private JButton addButton, resetButton, exitButton;
    private JTable table;
    private DefaultTableModel model;

    public StudentGradeTracker() {
        setTitle("Student Grade Tracker");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // ===== INPUT PANEL =====
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Enter Student Details"));

        inputPanel.add(new JLabel("Student Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Marks 1:"));
        marks1Field = new JTextField();
        inputPanel.add(marks1Field);

        inputPanel.add(new JLabel("Marks 2:"));
        marks2Field = new JTextField();
        inputPanel.add(marks2Field);

        inputPanel.add(new JLabel("Marks 3:"));
        marks3Field = new JTextField();
        inputPanel.add(marks3Field);

        // ===== BUTTON PANEL =====
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        addButton = new JButton("Add Record");
        resetButton = new JButton("Reset");
        exitButton = new JButton("Exit");

        addButton.addActionListener(this);
        resetButton.addActionListener(this);
        exitButton.addActionListener(this);

        buttonPanel.add(addButton);
        buttonPanel.add(resetButton);
        buttonPanel.add(exitButton);

        // ===== TABLE =====
        String[] columns = { "Name", "Marks1", "Marks2", "Marks3", "Total", "Average", "Grade" };
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Student Records"));

        // ===== MAIN PANEL COMBINATION =====
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(inputPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            try {
                String name = nameField.getText();
                int m1 = Integer.parseInt(marks1Field.getText());
                int m2 = Integer.parseInt(marks2Field.getText());
                int m3 = Integer.parseInt(marks3Field.getText());

                int total = m1 + m2 + m3;
                double avg = total / 3.0;
                String grade = (avg >= 90) ? "A+" : (avg >= 80) ? "A" : (avg >= 70) ? "B" : (avg >= 60) ? "C" : "F";

                model.addRow(new Object[] { name, m1, m2, m3, total, String.format("%.2f", avg), grade });
                clearFields();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid marks!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == resetButton) {
            clearFields();
        } else if (e.getSource() == exitButton) {
            System.exit(0);
        }
    }

    private void clearFields() {
        nameField.setText("");
        marks1Field.setText("");
        marks2Field.setText("");
        marks3Field.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentGradeTracker().setVisible(true));
    }
}