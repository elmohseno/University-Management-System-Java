package com.university.view;

import javax.swing.*;
import java.awt.*;

public class StudentProfilePanel extends JPanel {
    private JTextField nameField, deptField, creditsField;

    public StudentProfilePanel() {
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
        add(new JLabel("Total Credits:"), gbc);
        gbc.gridx = 1;
        creditsField = new JTextField(20);
        creditsField.setEditable(false);
        add(creditsField, gbc);
    }

    public void setProfileData(String name, String dept, int credits) {
        nameField.setText(name);
        deptField.setText(dept);
        creditsField.setText(String.valueOf(credits));
    }
} 