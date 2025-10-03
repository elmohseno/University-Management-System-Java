package com.university.controller;

import com.university.database.DBConnection;
import com.university.view.StudentManagementPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentManagementController {
    private StudentManagementPanel panel;

    public StudentManagementController(StudentManagementPanel panel) {
        this.panel = panel;
        loadStudents();
        panel.getRefreshButton().addActionListener(e -> loadStudents());
        panel.getAddButton().addActionListener(e -> addStudent());
        panel.getEditButton().addActionListener(e -> editStudent());
        panel.getDeleteButton().addActionListener(e -> deleteStudent());
    }

    private void loadStudents() {
        DefaultTableModel model = panel.getTableModel();
        model.setRowCount(0);
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT ID, username, name, dept_name, tot_cred FROM student");
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                model.addRow(new Object[]{rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getInt(5)});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(panel, "Failed to load students.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addStudent() {
        JTextField idField = new JTextField();
        JTextField usernameField = new JTextField();
        JTextField passwordField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField deptField = new JTextField();
        JTextField totCredField = new JTextField();
        Object[] fields = {"ID:", idField, "Username:", usernameField, "Password:", passwordField, "Name:", nameField, "Department:", deptField, "Total Credits:", totCredField};
        int result = JOptionPane.showConfirmDialog(panel, fields, "Add Student", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement("INSERT INTO student (ID, username, password, name, dept_name, tot_cred) VALUES (?, ?, ?, ?, ?, ?)");) {
                stmt.setInt(1, Integer.parseInt(idField.getText().trim()));
                stmt.setString(2, usernameField.getText().trim());
                stmt.setString(3, passwordField.getText().trim());
                stmt.setString(4, nameField.getText().trim());
                stmt.setString(5, deptField.getText().trim());
                stmt.setInt(6, Integer.parseInt(totCredField.getText().trim()));
                stmt.executeUpdate();
                loadStudents();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(panel, "Failed to add student. ID or username may already exist, or department may be invalid.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void editStudent() {
        int row = panel.getStudentTable().getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(panel, "Select a student to edit.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int id = (int) panel.getTableModel().getValueAt(row, 0);
        String currentUsername = (String) panel.getTableModel().getValueAt(row, 1);
        String currentName = (String) panel.getTableModel().getValueAt(row, 2);
        String currentDept = (String) panel.getTableModel().getValueAt(row, 3);
        int currentTotCred = (int) panel.getTableModel().getValueAt(row, 4);
        JTextField usernameField = new JTextField(currentUsername);
        JTextField passwordField = new JTextField();
        JTextField nameField = new JTextField(currentName);
        JTextField deptField = new JTextField(currentDept);
        JTextField totCredField = new JTextField(String.valueOf(currentTotCred));
        Object[] fields = {"Username:", usernameField, "Password (leave blank to keep current):", passwordField, "Name:", nameField, "Department:", deptField, "Total Credits:", totCredField};
        int result = JOptionPane.showConfirmDialog(panel, fields, "Edit Student", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try (Connection conn = DBConnection.getConnection()) {
                String sql = passwordField.getText().trim().isEmpty() ?
                        "UPDATE student SET username=?, name=?, dept_name=?, tot_cred=? WHERE ID=?" :
                        "UPDATE student SET username=?, password=?, name=?, dept_name=?, tot_cred=? WHERE ID=?";
                try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setString(1, usernameField.getText().trim());
                    int idx = 2;
                    if (!passwordField.getText().trim().isEmpty()) {
                        stmt.setString(idx++, passwordField.getText().trim());
                    }
                    stmt.setString(idx++, nameField.getText().trim());
                    stmt.setString(idx++, deptField.getText().trim());
                    stmt.setInt(idx++, Integer.parseInt(totCredField.getText().trim()));
                    stmt.setInt(idx, id);
                    stmt.executeUpdate();
                }
                loadStudents();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(panel, "Failed to edit student. Username may already exist, or department may be invalid.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void deleteStudent() {
        int row = panel.getStudentTable().getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(panel, "Select a student to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int id = (int) panel.getTableModel().getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(panel, "Are you sure you want to delete this student?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement("DELETE FROM student WHERE ID=?")) {
                stmt.setInt(1, id);
                stmt.executeUpdate();
                loadStudents();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(panel, "Failed to delete student.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
} 