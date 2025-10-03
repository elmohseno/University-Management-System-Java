package com.university.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class InstructorCoursesPanel extends JPanel {
    private JTable coursesTable;
    private DefaultTableModel tableModel;
    private JButton refreshButton;

    public InstructorCoursesPanel() {
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(new Object[]{"Course ID", "Title", "Section ID", "Semester", "Year", "Building", "Room"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        coursesTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(coursesTable);

        JPanel buttonPanel = new JPanel();
        refreshButton = new JButton("Refresh");
        buttonPanel.add(refreshButton);

        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    public JTable getCoursesTable() { return coursesTable; }
    public DefaultTableModel getTableModel() { return tableModel; }
    public JButton getRefreshButton() { return refreshButton; }
} 