package com.university.view;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {
    public AdminDashboard(String username) {
        setTitle("Admin Dashboard");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Admins", new AdminManagementPanel());
        tabbedPane.addTab("Instructors", new InstructorManagementPanel());
        tabbedPane.addTab("Students", new StudentManagementPanel());
        tabbedPane.addTab("Courses", new CourseManagementPanel());
        tabbedPane.addTab("Enrollments", new EnrollmentManagementPanel());

        JPanel topPanel = new JPanel(new BorderLayout());
        JLabel label = new JLabel("Welcome, Admin: " + username, SwingConstants.LEFT);
        label.setFont(new Font("Arial", Font.BOLD, 18));
        topPanel.add(label, BorderLayout.WEST);
        JButton logoutButton = new JButton("Logout");
        logoutButton.addActionListener(e -> {
            dispose();
            new com.university.view.LoginFrame();
        });
        topPanel.add(logoutButton, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);
        add(tabbedPane, BorderLayout.CENTER);
        setVisible(true);

        // Wire up controllers
        new com.university.controller.AdminManagementController((com.university.view.AdminManagementPanel) tabbedPane.getComponentAt(0));
        new com.university.controller.InstructorManagementController((com.university.view.InstructorManagementPanel) tabbedPane.getComponentAt(1));
        new com.university.controller.StudentManagementController((com.university.view.StudentManagementPanel) tabbedPane.getComponentAt(2));
        new com.university.controller.CourseManagementController((com.university.view.CourseManagementPanel) tabbedPane.getComponentAt(3));
        new com.university.controller.EnrollmentManagementController((com.university.view.EnrollmentManagementPanel) tabbedPane.getComponentAt(4));
    }
} 