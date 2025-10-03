package com.university.view;

import javax.swing.*;
import java.awt.*;

public class StudentDashboard extends JFrame {
    public StudentDashboard(String username) {
        setTitle("Student Dashboard");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTabbedPane tabbedPane = new JTabbedPane();
        StudentProfilePanel profilePanel = new StudentProfilePanel();
        StudentCoursesPanel coursesPanel = new StudentCoursesPanel();
        StudentGradesPanel gradesPanel = new StudentGradesPanel();
        tabbedPane.addTab("Profile", profilePanel);
        tabbedPane.addTab("My Courses", coursesPanel);
        tabbedPane.addTab("My Grades", gradesPanel);

        JPanel topPanel = new JPanel(new BorderLayout());
        JLabel label = new JLabel("Welcome, Student: " + username, SwingConstants.LEFT);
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

        loadStudentData(username, profilePanel, coursesPanel, gradesPanel);
    }

    private void loadStudentData(String username, StudentProfilePanel profilePanel, StudentCoursesPanel coursesPanel, StudentGradesPanel gradesPanel) {
        // Load student info from DB
        try (var conn = com.university.database.DBConnection.getConnection();
             var stmt = conn.prepareStatement("SELECT ID, name, dept_name, tot_cred FROM student WHERE username = ?")) {
            stmt.setString(1, username);
            try (var rs = stmt.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt("ID");
                    String name = rs.getString("name");
                    String dept = rs.getString("dept_name");
                    int credits = rs.getInt("tot_cred");
                    profilePanel.setProfileData(name, dept, credits);
                    // Load courses
                    try (var stmt2 = conn.prepareStatement(
                        "SELECT s.course_id, c.title, s.sec_id, s.semester, s.year, i.name " +
                        "FROM takes t " +
                        "JOIN section s ON t.course_id = s.course_id AND t.sec_id = s.sec_id AND t.semester = s.semester AND t.year = s.year " +
                        "JOIN course c ON s.course_id = c.course_id " +
                        "LEFT JOIN teaches te ON s.course_id = te.course_id AND s.sec_id = te.sec_id AND s.semester = te.semester AND s.year = te.year " +
                        "LEFT JOIN instructor i ON te.ID = i.ID " +
                        "WHERE t.ID = ?")) {
                        stmt2.setInt(1, id);
                        try (var rs2 = stmt2.executeQuery()) {
                            java.util.List<Object[]> courses = new java.util.ArrayList<>();
                            while (rs2.next()) {
                                courses.add(new Object[]{
                                    rs2.getString(1), rs2.getString(2), rs2.getInt(3), rs2.getString(4), rs2.getInt(5), rs2.getString(6)
                                });
                            }
                            coursesPanel.setCoursesData(courses.toArray(new Object[0][]));
                        }
                    }
                    // Load grades
                    try (var stmt3 = conn.prepareStatement(
                        "SELECT s.course_id, c.title, s.sec_id, s.semester, s.year, t.grade " +
                        "FROM takes t " +
                        "JOIN section s ON t.course_id = s.course_id AND t.sec_id = s.sec_id AND t.semester = s.semester AND t.year = s.year " +
                        "JOIN course c ON s.course_id = c.course_id " +
                        "WHERE t.ID = ?")) {
                        stmt3.setInt(1, id);
                        try (var rs3 = stmt3.executeQuery()) {
                            java.util.List<Object[]> grades = new java.util.ArrayList<>();
                            while (rs3.next()) {
                                grades.add(new Object[]{
                                    rs3.getString(1), rs3.getString(2), rs3.getInt(3), rs3.getString(4), rs3.getInt(5), rs3.getString(6)
                                });
                            }
                            gradesPanel.setGradesData(grades.toArray(new Object[0][]));
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
} 