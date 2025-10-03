package com.university.view;

import javax.swing.*;
import java.awt.*;

public class InstructorDashboard extends JFrame {
    public InstructorDashboard(String username) {
        setTitle("Instructor Dashboard");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTabbedPane tabbedPane = new JTabbedPane();
        InstructorProfilePanel profilePanel = new InstructorProfilePanel();
        InstructorCoursesPanel coursesPanel = new InstructorCoursesPanel();
        InstructorStudentsPanel studentsPanel = new InstructorStudentsPanel();
        tabbedPane.addTab("Profile", profilePanel);
        tabbedPane.addTab("My Courses", coursesPanel);
        tabbedPane.addTab("My Students", studentsPanel);

        JPanel topPanel = new JPanel(new BorderLayout());
        JLabel label = new JLabel("Welcome, Instructor: " + username, SwingConstants.LEFT);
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

        loadInstructorData(username, profilePanel, coursesPanel, studentsPanel);

        // Add Update Grade logic
        studentsPanel.getUpdateGradeButton().addActionListener(e -> {
            int row = studentsPanel.getStudentsTable().getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a student to update grade.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int studentId = (int) studentsPanel.getTableModel().getValueAt(row, 0);
            String courseId = (String) studentsPanel.getTableModel().getValueAt(row, 2);
            int secId = (int) studentsPanel.getTableModel().getValueAt(row, 3);
            String semester = (String) studentsPanel.getTableModel().getValueAt(row, 4);
            int year = (int) studentsPanel.getTableModel().getValueAt(row, 5);
            String currentGrade = (String) studentsPanel.getTableModel().getValueAt(row, 6);
            String newGrade = JOptionPane.showInputDialog(this, "Enter new grade:", currentGrade);
            if (newGrade != null) {
                try (var conn = com.university.database.DBConnection.getConnection();
                     var stmt = conn.prepareStatement("UPDATE takes SET grade=? WHERE ID=? AND course_id=? AND sec_id=? AND semester=? AND year=?")) {
                    stmt.setString(1, newGrade.trim());
                    stmt.setInt(2, studentId);
                    stmt.setString(3, courseId);
                    stmt.setInt(4, secId);
                    stmt.setString(5, semester);
                    stmt.setInt(6, year);
                    stmt.executeUpdate();
                    // Refresh students table
                    loadInstructorData(username, profilePanel, coursesPanel, studentsPanel);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Failed to update grade.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    private void loadInstructorData(String username, InstructorProfilePanel profilePanel, InstructorCoursesPanel coursesPanel, InstructorStudentsPanel studentsPanel) {
        // Load instructor info from DB
        try (var conn = com.university.database.DBConnection.getConnection();
             var stmt = conn.prepareStatement("SELECT ID, name, dept_name, salary FROM instructor WHERE username = ?")) {
            stmt.setString(1, username);
            try (var rs = stmt.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt("ID");
                    String name = rs.getString("name");
                    String dept = rs.getString("dept_name");
                    double salary = rs.getDouble("salary");
                    profilePanel.getNameField().setText(name);
                    profilePanel.getDeptField().setText(dept);
                    profilePanel.getSalaryField().setText(String.valueOf(salary));
                    // Load courses
                    try (var stmt2 = conn.prepareStatement(
                        "SELECT s.course_id, c.title, s.sec_id, s.semester, s.year, s.building, s.room_number " +
                        "FROM teaches t " +
                        "JOIN section s ON t.course_id = s.course_id AND t.sec_id = s.sec_id AND t.semester = s.semester AND t.year = s.year " +
                        "JOIN course c ON s.course_id = c.course_id " +
                        "WHERE t.ID = ?")) {
                        stmt2.setInt(1, id);
                        try (var rs2 = stmt2.executeQuery()) {
                            java.util.List<Object[]> courses = new java.util.ArrayList<>();
                            while (rs2.next()) {
                                courses.add(new Object[]{
                                    rs2.getString(1), rs2.getString(2), rs2.getInt(3), rs2.getString(4), rs2.getInt(5), rs2.getString(6), rs2.getInt(7)
                                });
                            }
                            coursesPanel.getTableModel().setRowCount(0);
                            for (Object[] row : courses) coursesPanel.getTableModel().addRow(row);
                        }
                    }
                    // Load students
                    try (var stmt3 = conn.prepareStatement(
                        "SELECT st.ID, st.name, s.course_id, s.sec_id, s.semester, s.year, t.grade " +
                        "FROM teaches te " +
                        "JOIN section s ON te.course_id = s.course_id AND te.sec_id = s.sec_id AND te.semester = s.semester AND te.year = s.year " +
                        "JOIN takes t ON s.course_id = t.course_id AND s.sec_id = t.sec_id AND s.semester = t.semester AND s.year = t.year " +
                        "JOIN student st ON t.ID = st.ID " +
                        "WHERE te.ID = ?")) {
                        stmt3.setInt(1, id);
                        try (var rs3 = stmt3.executeQuery()) {
                            java.util.List<Object[]> students = new java.util.ArrayList<>();
                            while (rs3.next()) {
                                students.add(new Object[]{
                                    rs3.getInt(1), rs3.getString(2), rs3.getString(3), rs3.getInt(4), rs3.getString(5), rs3.getInt(6), rs3.getString(7)
                                });
                            }
                            studentsPanel.getTableModel().setRowCount(0);
                            for (Object[] row : students) studentsPanel.getTableModel().addRow(row);
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
} 