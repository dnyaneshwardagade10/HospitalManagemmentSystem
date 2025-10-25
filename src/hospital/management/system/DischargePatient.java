package hospital.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.*;
import java.sql.*;

public class DischargePatient extends JFrame implements ActionListener {

    JTable table;
    JButton btnDischarge, btnBack;
    JTextField txtSearch;

    DischargePatient() {
        setTitle("Discharge Patient");
        setSize(900, 600);
        setLocation(400, 150);
        setLayout(null);
        getContentPane().setBackground(new Color(240, 248, 255));

        JLabel title = new JLabel("Discharge Patient");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(new Color(0, 102, 102));
        title.setBounds(330, 20, 300, 40);
        add(title);

        // Search field
        JLabel lblSearch = new JLabel("Search by Name:");
        lblSearch.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblSearch.setBounds(60, 80, 150, 30);
        add(lblSearch);

        txtSearch = new JTextField();
        txtSearch.setBounds(210, 80, 200, 30);
        add(txtSearch);

        JButton btnSearch = new JButton("Search");
        btnSearch.setBounds(430, 80, 100, 30);
        btnSearch.setBackground(new Color(102, 204, 153));
        btnSearch.setForeground(Color.WHITE);
        btnSearch.setFont(new Font("Tahoma", Font.BOLD, 14));
        add(btnSearch);

        // Table
        table = new JTable();
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(60, 130, 760, 300);
        add(sp);

        // Buttons
        btnDischarge = new JButton("Discharge");
        btnDischarge.setBounds(250, 460, 150, 40);
        btnDischarge.setBackground(new Color(255, 99, 71));
        btnDischarge.setForeground(Color.WHITE);
        btnDischarge.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(btnDischarge);

        btnBack = new JButton("Back");
        btnBack.setBounds(450, 460, 150, 40);
        btnBack.setBackground(new Color(100, 149, 237));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(btnBack);

        // Load data initially
        loadPatients("");

        // Listeners
        btnSearch.addActionListener(e -> loadPatients(txtSearch.getText().trim()));
        btnDischarge.addActionListener(this);
        btnBack.addActionListener(this);

        setVisible(true);
    }

    // ✅ Load all or filtered patients
    private void loadPatients(String nameFilter) {
        try {
            Conn c = new Conn();
            String query = "SELECT Name, Room_Number, patient_Disease, Time, Deposit FROM patient_info";
            if (!nameFilter.isEmpty()) {
                query += " WHERE Name LIKE '%" + nameFilter + "%'";
            }

            ResultSet rs = c.getStatement().executeQuery(query);
            ResultSetMetaData meta = rs.getMetaData();

            DefaultTableModel model = new DefaultTableModel();
            int columnCount = meta.getColumnCount();

            for (int i = 1; i <= columnCount; i++) {
                model.addColumn(meta.getColumnLabel(i));
            }

            while (rs.next()) {
                Object[] row = new Object[columnCount];
                for (int i = 1; i <= columnCount; i++) {
                    row[i - 1] = rs.getObject(i);
                }
                model.addRow(row);
            }

            table.setModel(model);
            table.setFont(new Font("Tahoma", Font.PLAIN, 14));
            table.setRowHeight(25);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading data: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnDischarge) {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a patient to discharge.");
                return;
            }

            String patientName = table.getValueAt(selectedRow, 0).toString();
            String roomNo = table.getValueAt(selectedRow, 1).toString();

            try {
                Conn c = new Conn();

                // 1️⃣ Delete patient
                String deleteQuery = "DELETE FROM patient_info WHERE Name = ?";
                PreparedStatement ps = c.getConnection().prepareStatement(deleteQuery);
                ps.setString(1, patientName);
                ps.executeUpdate();

                // 2️⃣ Make room available again
                String updateRoom = "UPDATE room SET Availability = 'Available' WHERE room_no = ?";
                PreparedStatement ps2 = c.getConnection().prepareStatement(updateRoom);
                ps2.setString(1, roomNo);
                ps2.executeUpdate();

                JOptionPane.showMessageDialog(this, "Patient '" + patientName + "' discharged successfully.");
                loadPatients("");

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage());
                e.printStackTrace();
            }

        } else if (ae.getSource() == btnBack) {
            new Reception();
            dispose();
        }
    }

    public static void main(String[] args) {
        new DischargePatient();
    }
}
