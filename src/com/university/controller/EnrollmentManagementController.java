package com.university.controller;

import com.university.database.DBConnection;
import com.university.view.EnrollmentManagementPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EnrollmentManagementController {
    private EnrollmentManagementPanel panel;

    public EnrollmentManagementController(EnrollmentManagementPanel panel) {
        this.panel = panel;
        loadEnrollments();
        panel.getRefreshButton().addActionListener(e -> loadEnrollments());
        panel.getAddButton().addActionListener(e -> addEnrollment());
        panel.getEditButton().addActionListener(e -> editEnrollment());
        panel.getDeleteButton().addActionListener(e -> deleteEnrollment());
    }

    private void loadEnrollments() {
        DefaultTableModel model = panel.getTableModel();
        model.setRowCount(0);
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT ID, course_id, sec_id, semester, year, grade FROM takes");
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                model.addRow(new Object[]{rs.getInt(1), rs.getString(2), rs.getInt(3), rs.getString(4), rs.getInt(5), rs.getString(6)});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(panel, "Failed to load enrollments.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addEnrollment() {
        // Fetch students
        java.util.List<String[]> students = new java.util.ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT ID, name FROM student");
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                students.add(new String[]{String.valueOf(rs.getInt(1)), rs.getString(2)});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(panel, "Failed to load students.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String[] studentOptions = students.stream().map(s -> s[0] + " - " + s[1]).toArray(String[]::new);
        JComboBox<String> studentCombo = new JComboBox<>(studentOptions);

        // Fetch sections with course title
        java.util.List<String[]> sections = new java.util.ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                "SELECT section.course_id, course.title, section.sec_id, section.semester, section.year " +
                "FROM section JOIN course ON section.course_id = course.course_id");
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                sections.add(new String[]{
                    rs.getString(1), // course_id
                    rs.getString(2), // title
                    String.valueOf(rs.getInt(3)), // sec_id
                    rs.getString(4), // semester
                    String.valueOf(rs.getInt(5)) // year
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(panel, "Failed to load sections.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String[] sectionOptions = sections.stream().map(s -> s[0] + " - " + s[1] + " | Sec: " + s[2] + " | " + s[3] + " " + s[4]).toArray(String[]::new);
        JComboBox<String> sectionCombo = new JComboBox<>(sectionOptions);

        JTextField gradeField = new JTextField();
        Object[] fields = {"Student:", studentCombo, "Section:", sectionCombo, "Grade (optional):", gradeField};
        int result = JOptionPane.showConfirmDialog(panel, fields, "Add Enrollment", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            int studentIdx = studentCombo.getSelectedIndex();
            int sectionIdx = sectionCombo.getSelectedIndex();
            if (studentIdx == -1 || sectionIdx == -1) {
                JOptionPane.showMessageDialog(panel, "Please select a student and a section.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String studentId = students.get(studentIdx)[0];
            String[] section = sections.get(sectionIdx);
            String courseId = section[0];
            String secId = section[2];
            String semester = section[3];
            String year = section[4];
            String grade = gradeField.getText().trim().isEmpty() ? null : gradeField.getText().trim();
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement("INSERT INTO takes (ID, course_id, sec_id, semester, year, grade) VALUES (?, ?, ?, ?, ?, ?)");) {
                stmt.setInt(1, Integer.parseInt(studentId));
                stmt.setString(2, courseId);
                stmt.setInt(3, Integer.parseInt(secId));
                stmt.setString(4, semester);
                stmt.setInt(5, Integer.parseInt(year));
                if (grade == null) stmt.setNull(6, java.sql.Types.VARCHAR); else stmt.setString(6, grade);
                stmt.executeUpdate();
                loadEnrollments();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(panel, "Failed to add enrollment. Student may already be enrolled in this section.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void editEnrollment() {
        int row = panel.getEnrollmentTable().getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(panel, "Select an enrollment to edit.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int studentId = (int) panel.getTableModel().getValueAt(row, 0);
        String courseId = (String) panel.getTableModel().getValueAt(row, 1);
        int secId = (int) panel.getTableModel().getValueAt(row, 2);
        String semester = (String) panel.getTableModel().getValueAt(row, 3);
        int year = (int) panel.getTableModel().getValueAt(row, 4);
        String currentGrade = (String) panel.getTableModel().getValueAt(row, 5);
        JTextField gradeField = new JTextField(currentGrade);
        Object[] fields = {"Grade:", gradeField};
        int result = JOptionPane.showConfirmDialog(panel, fields, "Edit Grade", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement("UPDATE takes SET grade=? WHERE ID=? AND course_id=? AND sec_id=? AND semester=? AND year=?")) {
                stmt.setString(1, gradeField.getText().trim());
                stmt.setInt(2, studentId);
                stmt.setString(3, courseId);
                stmt.setInt(4, secId);
                stmt.setString(5, semester);
                stmt.setInt(6, year);
                stmt.executeUpdate();
                loadEnrollments();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(panel, "Failed to edit enrollment.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void deleteEnrollment() {
        int row = panel.getEnrollmentTable().getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(panel, "Select an enrollment to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int studentId = (int) panel.getTableModel().getValueAt(row, 0);
        String courseId = (String) panel.getTableModel().getValueAt(row, 1);
        int secId = (int) panel.getTableModel().getValueAt(row, 2);
        String semester = (String) panel.getTableModel().getValueAt(row, 3);
        int year = (int) panel.getTableModel().getValueAt(row, 4);
        int confirm = JOptionPane.showConfirmDialog(panel, "Are you sure you want to delete this enrollment?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement("DELETE FROM takes WHERE ID=? AND course_id=? AND sec_id=? AND semester=? AND year=?")) {
                stmt.setInt(1, studentId);
                stmt.setString(2, courseId);
                stmt.setInt(3, secId);
                stmt.setString(4, semester);
                stmt.setInt(5, year);
                stmt.executeUpdate();
                loadEnrollments();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(panel, "Failed to delete enrollment.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
} 