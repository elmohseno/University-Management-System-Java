package com.university.controller;

import com.university.database.DBConnection; 
import com.university.view.AdminManagementPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminManagementController { 
    private AdminManagementPanel panel;

    public AdminManagementController(AdminManagementPanel panel) {
        this.panel = panel;
        loadAdmins();
        panel.getRefreshButton().addActionListener(e -> loadAdmins());
        panel.getAddButton().addActionListener(e -> addAdmin());
        panel.getEditButton().addActionListener(e -> editAdmin());
        panel.getDeleteButton().addActionListener(e -> deleteAdmin());
    }

    private void loadAdmins() { 
        DefaultTableModel model = panel.getTableModel();
        model.setRowCount(0);
        try (Connection conn = DBConnection.getConnection(); 
             PreparedStatement stmt = conn.prepareStatement("SELECT admin_id, username, name FROM admin");
             ResultSet rs = stmt.executeQuery()) { 
            while (rs.next()) {
                model.addRow(new Object[]{rs.getInt(1), rs.getString(2), rs.getString(3)});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(panel, "Failed to load admins.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addAdmin() { 
        JTextField usernameField = new JTextField();
        JTextField passwordField = new JTextField();
        JTextField nameField = new JTextField();
        Object[] fields = {"Username:", usernameField, "Password:", passwordField, "Name:", nameField};
        int result = JOptionPane.showConfirmDialog(panel, fields, "Add Admin", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) { 
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement("INSERT INTO admin (username, password, name) VALUES (?, ?, ?)");) {
                stmt.setString(1, usernameField.getText().trim());
                stmt.setString(2, passwordField.getText().trim());
                stmt.setString(3, nameField.getText().trim());
                stmt.executeUpdate();
                loadAdmins();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(panel, "Failed to add admin. Username may already exist.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void editAdmin() {
        int row = panel.getAdminTable().getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(panel, "Select an admin to edit.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int adminId = (int) panel.getTableModel().getValueAt(row, 0); // getting the current data from the chosen row
        String currentUsername = (String) panel.getTableModel().getValueAt(row, 1);
        String currentName = (String) panel.getTableModel().getValueAt(row, 2);
        JTextField usernameField = new JTextField(currentUsername);
        JTextField passwordField = new JTextField();
        JTextField nameField = new JTextField(currentName);
        Object[] fields = {"Username:", usernameField, "Password (leave blank to keep current):", passwordField, "Name:", nameField}; // user guide
        int result = JOptionPane.showConfirmDialog(panel, fields, "Edit Admin", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try (Connection conn = DBConnection.getConnection()) {
                String sql = passwordField.getText().trim().isEmpty() ?
                        "UPDATE admin SET username=?, name=? WHERE admin_id=?" :
                        "UPDATE admin SET username=?, password=?, name=? WHERE admin_id=?";
                try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setString(1, usernameField.getText().trim());
                    if (passwordField.getText().trim().isEmpty()) {
                        stmt.setString(2, nameField.getText().trim());
                        stmt.setInt(3, adminId);
                    } else {
                        stmt.setString(2, passwordField.getText().trim());
                        stmt.setString(3, nameField.getText().trim());
                        stmt.setInt(4, adminId);
                    }
                    stmt.executeUpdate();
                }
                loadAdmins();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(panel, "Failed to edit admin. Username may already exist.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void deleteAdmin() {
        int row = panel.getAdminTable().getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(panel, "Select an admin to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int adminId = (int) panel.getTableModel().getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(panel, "Are you sure you want to delete this admin?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement("DELETE FROM admin WHERE admin_id=?")) {
                stmt.setInt(1, adminId);
                stmt.executeUpdate();
                loadAdmins();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(panel, "Failed to delete admin.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
} 