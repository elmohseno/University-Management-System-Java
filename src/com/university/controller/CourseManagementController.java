package com.university.controller;

import com.university.database.DBConnection;
import com.university.view.CourseManagementPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CourseManagementController {
    private CourseManagementPanel panel;

    public CourseManagementController(CourseManagementPanel panel) {
        this.panel = panel;
        loadCourses();
        panel.getRefreshButton().addActionListener(e -> loadCourses());
        panel.getAddButton().addActionListener(e -> addCourse());
        panel.getEditButton().addActionListener(e -> editCourse());
        panel.getDeleteButton().addActionListener(e -> deleteCourse());
    }

    private void loadCourses() {
        DefaultTableModel model = panel.getTableModel();
        model.setRowCount(0);
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT course_id, title, dept_name, credits FROM course");
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                model.addRow(new Object[]{rs.getString(1), rs.getString(2), rs.getString(3), rs.getInt(4)});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(panel, "Failed to load courses.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addCourse() {
        JTextField courseIdField = new JTextField();
        JTextField titleField = new JTextField();
        JTextField deptField = new JTextField();
        JTextField creditsField = new JTextField();
        Object[] fields = {"Course ID:", courseIdField, "Title:", titleField, "Department:", deptField, "Credits:", creditsField};
        int result = JOptionPane.showConfirmDialog(panel, fields, "Add Course", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement("INSERT INTO course (course_id, title, dept_name, credits) VALUES (?, ?, ?, ?)");) {
                stmt.setString(1, courseIdField.getText().trim());
                stmt.setString(2, titleField.getText().trim());
                stmt.setString(3, deptField.getText().trim());
                stmt.setInt(4, Integer.parseInt(creditsField.getText().trim()));
                stmt.executeUpdate();
                loadCourses();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(panel, "Failed to add course. Course ID may already exist, or department may be invalid.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void editCourse() {
        int row = panel.getCourseTable().getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(panel, "Select a course to edit.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String courseId = (String) panel.getTableModel().getValueAt(row, 0);
        String currentTitle = (String) panel.getTableModel().getValueAt(row, 1);
        String currentDept = (String) panel.getTableModel().getValueAt(row, 2);
        int currentCredits = (int) panel.getTableModel().getValueAt(row, 3);
        JTextField titleField = new JTextField(currentTitle);
        JTextField deptField = new JTextField(currentDept);
        JTextField creditsField = new JTextField(String.valueOf(currentCredits));
        Object[] fields = {"Title:", titleField, "Department:", deptField, "Credits:", creditsField};
        int result = JOptionPane.showConfirmDialog(panel, fields, "Edit Course", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement("UPDATE course SET title=?, dept_name=?, credits=? WHERE course_id=?")) {
                stmt.setString(1, titleField.getText().trim());
                stmt.setString(2, deptField.getText().trim());
                stmt.setInt(3, Integer.parseInt(creditsField.getText().trim()));
                stmt.setString(4, courseId);
                stmt.executeUpdate();
                loadCourses();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(panel, "Failed to edit course. Department may be invalid.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void deleteCourse() {
        int row = panel.getCourseTable().getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(panel, "Select a course to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String courseId = (String) panel.getTableModel().getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(panel, "Are you sure you want to delete this course?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement("DELETE FROM course WHERE course_id=?")) {
                stmt.setString(1, courseId);
                stmt.executeUpdate();
                loadCourses();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(panel, "Failed to delete course.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
} 