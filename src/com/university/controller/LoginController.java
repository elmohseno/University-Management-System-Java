package com.university.controller;

import com.university.database.DBConnection;
import com.university.view.LoginFrame;
import com.university.view.AdminDashboard;
import com.university.view.InstructorDashboard;
import com.university.view.StudentDashboard;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginController {
    private LoginFrame loginFrame;

    public LoginController(LoginFrame loginFrame) {
        this.loginFrame = loginFrame;
        this.loginFrame.getLoginButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleLogin();
            }
        });
    }

    private void handleLogin() {
        String username = loginFrame.getUsernameField().getText().trim();
        String password = new String(loginFrame.getPasswordField().getPassword());
        if (username.isEmpty() || password.isEmpty()) {
            loginFrame.getMessageLabel().setText("Please enter username and password.");
            return;
        }
        // Try admin
        if (checkCredentials("admin", username, password)) {
            SwingUtilities.invokeLater(() -> {
                loginFrame.dispose();
                new AdminDashboard(username);
            });
            return;
        }
        // Try instructor
        if (checkCredentials("instructor", username, password)) {
            SwingUtilities.invokeLater(() -> {
                loginFrame.dispose();
                new InstructorDashboard(username);
            });
            return;
        }
        // Try student
        if (checkCredentials("student", username, password)) {
            SwingUtilities.invokeLater(() -> {
                loginFrame.dispose();
                new StudentDashboard(username);
            });
            return;
        }
        loginFrame.getMessageLabel().setText("Invalid username or password.");
    }

    private boolean checkCredentials(String table, String username, String password) {
        String sql = "SELECT * FROM " + table + " WHERE username = ? AND password = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, password);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        } catch (Exception e) {
            e.printStackTrace();
            loginFrame.getMessageLabel().setText("Database error.");
        }
        return false;
    }
} 