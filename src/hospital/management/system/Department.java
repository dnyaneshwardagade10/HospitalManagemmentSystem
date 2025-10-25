package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class Department extends JFrame {

    JTable table;
    JButton backBtn;

    Department() {
        setTitle("Department Information");
        setSize(700, 500);
        setLocation(400, 200);
        setLayout(null);
        getContentPane().setBackground(new Color(240, 248, 255)); // light blue background

        JLabel title = new JLabel("Hospital Departments");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(new Color(0, 102, 102));
        title.setBounds(220, 20, 400, 40);
        add(title);

        // Table to display departments
        table = new JTable();
        table.setFont(new Font("Tahoma", Font.PLAIN, 15));
        table.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(100, 100, 500, 250);
        add(scrollPane);

        // Back button
        backBtn = new JButton("Back");
        backBtn.setBounds(280, 380, 120, 35);
        backBtn.setBackground(new Color(255, 99, 71));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFont(new Font("Tahoma", Font.BOLD, 15));
        backBtn.addActionListener(e -> {
            new Reception();
            dispose();
        });
        add(backBtn);

        // Load data from DB
        loadDepartmentData();

        setVisible(true);
    }

    private void loadDepartmentData() {
        try {
            Conn connObj = new Conn();
            String query = "SELECT department AS 'Department Name', phone_no AS 'Phone Number' FROM Department";
            ResultSet rs = connObj.getStatement().executeQuery(query);

            // Convert ResultSet to JTable
            table.setModel(buildTableModel(rs));

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading department data: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Helper method to build a table model dynamically
    public static javax.swing.table.TableModel buildTableModel(ResultSet rs) throws SQLException {
        java.sql.ResultSetMetaData metaData = rs.getMetaData();

        // Column names
        int columnCount = metaData.getColumnCount();
        java.util.Vector<String> columnNames = new java.util.Vector<>();
        for (int column = 1; column <= columnCount; column++) {
            columnNames.add(metaData.getColumnLabel(column));
        }

        // Data rows
        java.util.Vector<java.util.Vector<Object>> data = new java.util.Vector<>();
        while (rs.next()) {
            java.util.Vector<Object> vector = new java.util.Vector<>();
            for (int columnIndex = 1; columnIndex <= columnCount; columnIndex++) {
                vector.add(rs.getObject(columnIndex));
            }
            data.add(vector);
        }

        return new javax.swing.table.DefaultTableModel(data, columnNames);
    }

    public static void main(String[] args) {
        new Department();
    }
}
