package com.university.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class InstructorStudentsPanel extends JPanel {
    private JTable studentsTable;
    private DefaultTableModel tableModel;
    private JButton refreshButton, updateGradeButton;

    public InstructorStudentsPanel() {
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(new Object[]{"Student ID", "Name", "Course ID", "Section ID", "Semester", "Year", "Grade"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        studentsTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(studentsTable);

        JPanel buttonPanel = new JPanel();
        refreshButton = new JButton("Refresh");
        updateGradeButton = new JButton("Update Grade");
        buttonPanel.add(refreshButton);
        buttonPanel.add(updateGradeButton);

        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    public JTable getStudentsTable() { return studentsTable; }
    public DefaultTableModel getTableModel() { return tableModel; }
    public JButton getRefreshButton() { return refreshButton; }
    public JButton getUpdateGradeButton() { return updateGradeButton; }
} 