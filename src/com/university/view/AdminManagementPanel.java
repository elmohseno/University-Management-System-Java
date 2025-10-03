package com.university.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AdminManagementPanel extends JPanel { // 1
    private JTable adminTable;
    private DefaultTableModel tableModel;
    private JButton addButton, editButton, deleteButton, refreshButton;

    public AdminManagementPanel() { // 2
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(new Object[]{"ID", "Username", "Name"}, 0) {
            @Override // 3
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        adminTable = new JTable(tableModel); // 4
        JScrollPane scrollPane = new JScrollPane(adminTable);

        JPanel buttonPanel = new JPanel(); // 5
        addButton = new JButton("Add");
        editButton = new JButton("Edit");
        deleteButton = new JButton("Delete");
        refreshButton = new JButton("Refresh");
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);

        add(scrollPane, BorderLayout.CENTER); // 6
        add(buttonPanel, BorderLayout.SOUTH);
    }

    public JTable getAdminTable() { return adminTable; }
    public DefaultTableModel getTableModel() { return tableModel; }
    public JButton getAddButton() { return addButton; }
    public JButton getEditButton() { return editButton; }
    public JButton getDeleteButton() { return deleteButton; }
    public JButton getRefreshButton() { return refreshButton; }
} 