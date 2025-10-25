package hospital.management.system;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class AllPatient extends JFrame {

    JTable table;
    JButton backBtn;

    AllPatient() {
        setTitle("All Patients Information");
        setSize(1000, 600);
        setLocation(350, 150);
        setLayout(null);
        getContentPane().setBackground(new Color(240, 248, 255)); // light background

        JLabel title = new JLabel("Patient Records");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(new Color(0, 102, 102));
        title.setBounds(400, 20, 400, 40);
        add(title);

        // JTable to display patient info
        table = new JTable();
        table.setFont(new Font("Tahoma", Font.PLAIN, 14));
        table.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(50, 100, 900, 350);
        add(scrollPane);

        // Back button
        backBtn = new JButton("Back");
        backBtn.setBounds(420, 480, 120, 35);
        backBtn.setBackground(new Color(255, 99, 71));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFont(new Font("Tahoma", Font.BOLD, 15));
        backBtn.addActionListener(e -> {
            new Reception();
            dispose();
        });
        add(backBtn);

        // Load data from DB
        loadPatientData();

        setVisible(true);
    }

    private void loadPatientData() {
        try {
            Conn connObj = new Conn();
            String query = "SELECT ID AS 'ID Type', Number AS 'ID Number', Name AS 'Name', Gender AS 'Gender', patient_Disease AS 'Disease', Room_Number AS 'Room No', Time AS 'Date & Time', Deposit AS 'Deposit' FROM patient_info";
            ResultSet rs = connObj.getStatement().executeQuery(query);

            table.setModel(buildTableModel(rs));

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading patient data: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Helper method to build table model dynamically
    public static javax.swing.table.TableModel buildTableModel(ResultSet rs) throws SQLException {
        ResultSetMetaData metaData = rs.getMetaData();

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

        return new DefaultTableModel(data, columnNames);
    }

    public static void main(String[] args) {
        new AllPatient();
    }
}
