package com.university;

import com.university.view.LoginFrame;

import javax.swing.*;

public class UMSMain {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Ignore and use default
        }
        SwingUtilities.invokeLater(() -> {
            new LoginFrame();
        });
    }
} 