package hospital.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.*;
import java.sql.*;

public class SearchRoom extends JFrame implements ActionListener {

    JTable table;
    JButton btnBack;
    JCheckBox chkAvailableOnly;

    SearchRoom() {
        setTitle("Search Room Details");
        setLayout(null);
        setSize(900, 600);
        setLocation(400, 150);
        getContentPane().setBackground(new Color(240, 255, 255));

        JLabel title = new JLabel("Search Room");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(new Color(0, 102, 102));
        title.setBounds(370, 20, 300, 40);
        add(title);

        // Checkbox
        chkAvailableOnly = new JCheckBox("Show Available Rooms Only");
        chkAvailableOnly.setFont(new Font("Tahoma", Font.PLAIN, 15));
        chkAvailableOnly.setBackground(new Color(240, 255, 255));
        chkAvailableOnly.setBounds(60, 80, 300, 30);
        add(chkAvailableOnly);

        // Table
        table = new JTable();
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(60, 130, 760, 300);
        add(sp);

        // Back button
        btnBack = new JButton("Back");
        btnBack.setBounds(380, 460, 120, 35);
        btnBack.setBackground(new Color(255, 99, 71));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(btnBack);

        // Load ALL room data initially
        loadRoomData(false);

        // Listeners
        chkAvailableOnly.addActionListener(e -> loadRoomData(chkAvailableOnly.isSelected()));
        btnBack.addActionListener(this);

        setVisible(true);
    }

    // ✅ Loads room data from database
    private void loadRoomData(boolean onlyAvailable) {
        try {
            Conn conn = new Conn();
            String query = "SELECT room_no AS 'Room No', Availability, Price, Room_type AS 'Room Type' FROM room";
            if (onlyAvailable) {
                query += " WHERE Availability = 'Available'";
            }

            ResultSet rs = conn.getStatement().executeQuery(query);
            ResultSetMetaData meta = rs.getMetaData();

            // Prepare table model
            DefaultTableModel model = new DefaultTableModel();
            int columnCount = meta.getColumnCount();

            // Column names
            for (int i = 1; i <= columnCount; i++) {
                model.addColumn(meta.getColumnLabel(i));
            }

            // Data rows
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
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnBack) {
            new Reception();
            dispose();
        }
    }

    public static void main(String[] args) {
        new SearchRoom();
    }
}
