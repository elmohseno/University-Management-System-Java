package com.university.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentGradesPanel extends JPanel {
    private JTable gradesTable;
    private DefaultTableModel tableModel;

    public StudentGradesPanel() {
        setLayout(new BorderLayout());
        tableModel = new DefaultTableModel(new Object[]{"Course ID", "Title", "Section ID", "Semester", "Year", "Grade"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        gradesTable = new JTable(tableModel);
        add(new JScrollPane(gradesTable), BorderLayout.CENTER);
    }

    public void setGradesData(Object[][] data) {
        tableModel.setRowCount(0);
        for (Object[] row : data) tableModel.addRow(row);
    }
} 