package com.university.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentCoursesPanel extends JPanel {
    private JTable coursesTable;
    private DefaultTableModel tableModel;

    public StudentCoursesPanel() {
        setLayout(new BorderLayout());
        tableModel = new DefaultTableModel(new Object[]{"Course ID", "Title", "Section ID", "Semester", "Year", "Instructor"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        coursesTable = new JTable(tableModel);
        add(new JScrollPane(coursesTable), BorderLayout.CENTER);
    }

    public void setCoursesData(Object[][] data) {
        tableModel.setRowCount(0);
        for (Object[] row : data) tableModel.addRow(row);
    }
} 