import java.awt.*;
import java.awt.event.*;

public class Main extends Frame {
    private TextField idField, nameField, departmentField;
    private TextField taskField, teamworkField, punctualityField;
    private TextArea reportArea;

    public Main() {
        setLayout(new FlowLayout());

        // Employee Details
        add(new Label("Employee ID:"));
        idField = new TextField(10);
        add(idField);

        add(new Label("Name:"));
        nameField = new TextField(20);
        add(nameField);

        add(new Label("Department:"));
        departmentField = new TextField(20);
        add(departmentField);

        // Evaluation Scores
        add(new Label("Task Completion (out of 10):"));
        taskField = new TextField(5);
        add(taskField);

        add(new Label("Teamwork (out of 10):"));
        teamworkField = new TextField(5);
        add(teamworkField);

        add(new Label("Punctuality (out of 10):"));
        punctualityField = new TextField(5);
        add(punctualityField);

        // Button to Generate Report
        Button generateButton = new Button("Generate Report");
        add(generateButton);

        // Text Area for Report Display
        reportArea = new TextArea(10, 50);
        add(reportArea);

        // Button Action Listener
        generateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    // Retrieve Input
                    int id = Integer.parseInt(idField.getText());
                    String name = nameField.getText();
                    String department = departmentField.getText();
                    int task = Integer.parseInt(taskField.getText());
                    int teamwork = Integer.parseInt(teamworkField.getText());
                    int punctuality = Integer.parseInt(punctualityField.getText());

                    // Create Objects
                    Employee employee = new Employee(id, name, department);
                    EvaluationCriteria criteria = new EvaluationCriteria(task, teamwork, punctuality);
                    Evaluation evaluation = new Evaluation(employee, criteria);

                    // Generate Report
                    String report = PerformanceReport.generateReport(evaluation);
                    reportArea.setText(report);
                } catch (NumberFormatException ex) {
                    reportArea.setText("Invalid input! Please enter correct details.");
                }
            }
        });

        // Window Close Event
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        setTitle("Employee Performance Evaluation");
        setSize(600, 400);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Main();
    }
}