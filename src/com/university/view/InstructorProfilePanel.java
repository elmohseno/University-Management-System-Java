package com.university.view;

import javax.swing.*;
import java.awt.*;

public class InstructorProfilePanel extends JPanel {
    private JTextField nameField, deptField, salaryField;

    public InstructorProfilePanel() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        nameField = new JTextField(20);
        nameField.setEditable(false);
        add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        add(new JLabel("Department:"), gbc);
        gbc.gridx = 1;
        deptField = new JTextField(20);
        deptField.setEditable(false);
        add(deptField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        add(new JLabel("Salary:"), gbc);
        gbc.gridx = 1;
        salaryField = new JTextField(20);
        salaryField.setEditable(false);
        add(salaryField, gbc);
    }

    public JTextField getNameField() { return nameField; }
    public JTextField getDeptField() { return deptField; }
    public JTextField getSalaryField() { return salaryField; }
} 