package com.university.controller;

import com.university.database.DBConnection;
import com.university.view.InstructorManagementPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class InstructorManagementController {
    private InstructorManagementPanel panel;

    public InstructorManagementController(InstructorManagementPanel panel) {
        this.panel = panel;
        loadInstructors();
        panel.getRefreshButton().addActionListener(e -> loadInstructors());
        panel.getAddButton().addActionListener(e -> addInstructor());
        panel.getEditButton().addActionListener(e -> editInstructor());
        panel.getDeleteButton().addActionListener(e -> deleteInstructor());
    }

    private void loadInstructors() {
        DefaultTableModel model = panel.getTableModel();
        model.setRowCount(0);
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT ID, username, name, dept_name, salary FROM instructor");
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                model.addRow(new Object[]{rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getDouble(5)});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(panel, "Failed to load instructors.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addInstructor() {
        JTextField idField = new JTextField();
        JTextField usernameField = new JTextField();
        JTextField passwordField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField deptField = new JTextField();
        JTextField salaryField = new JTextField();
        Object[] fields = {"ID:", idField, "Username:", usernameField, "Password:", passwordField, "Name:", nameField, "Department:", deptField, "Salary:", salaryField};
        int result = JOptionPane.showConfirmDialog(panel, fields, "Add Instructor", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement("INSERT INTO instructor (ID, username, password, name, dept_name, salary) VALUES (?, ?, ?, ?, ?, ?)");) {
                stmt.setInt(1, Integer.parseInt(idField.getText().trim()));
                stmt.setString(2, usernameField.getText().trim());
                stmt.setString(3, passwordField.getText().trim());
                stmt.setString(4, nameField.getText().trim());
                stmt.setString(5, deptField.getText().trim());
                stmt.setDouble(6, Double.parseDouble(salaryField.getText().trim()));
                stmt.executeUpdate();
                loadInstructors();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(panel, "Failed to add instructor. ID or username may already exist, or department may be invalid.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void editInstructor() {
        int row = panel.getInstructorTable().getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(panel, "Select an instructor to edit.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int id = (int) panel.getTableModel().getValueAt(row, 0);
        String currentUsername = (String) panel.getTableModel().getValueAt(row, 1);
        String currentName = (String) panel.getTableModel().getValueAt(row, 2);
        String currentDept = (String) panel.getTableModel().getValueAt(row, 3);
        double currentSalary = (double) panel.getTableModel().getValueAt(row, 4);
        JTextField usernameField = new JTextField(currentUsername);
        JTextField passwordField = new JTextField();
        JTextField nameField = new JTextField(currentName);
        JTextField deptField = new JTextField(currentDept);
        JTextField salaryField = new JTextField(String.valueOf(currentSalary));
        Object[] fields = {"Username:", usernameField, "Password (leave blank to keep current):", passwordField, "Name:", nameField, "Department:", deptField, "Salary:", salaryField};
        int result = JOptionPane.showConfirmDialog(panel, fields, "Edit Instructor", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try (Connection conn = DBConnection.getConnection()) {
                String sql = passwordField.getText().trim().isEmpty() ?
                        "UPDATE instructor SET username=?, name=?, dept_name=?, salary=? WHERE ID=?" :
                        "UPDATE instructor SET username=?, password=?, name=?, dept_name=?, salary=? WHERE ID=?";
                try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setString(1, usernameField.getText().trim());
                    int idx = 2;
                    if (!passwordField.getText().trim().isEmpty()) {
                        stmt.setString(idx++, passwordField.getText().trim());
                    }
                    stmt.setString(idx++, nameField.getText().trim());
                    stmt.setString(idx++, deptField.getText().trim());
                    stmt.setDouble(idx++, Double.parseDouble(salaryField.getText().trim()));
                    stmt.setInt(idx, id);
                    stmt.executeUpdate();
                }
                loadInstructors();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(panel, "Failed to edit instructor. Username may already exist, or department may be invalid.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void deleteInstructor() {
        int row = panel.getInstructorTable().getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(panel, "Select an instructor to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int id = (int) panel.getTableModel().getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(panel, "Are you sure you want to delete this instructor?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement("DELETE FROM instructor WHERE ID=?")) {
                stmt.setInt(1, id);
                stmt.executeUpdate();
                loadInstructors();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(panel, "Failed to delete instructor.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
} 