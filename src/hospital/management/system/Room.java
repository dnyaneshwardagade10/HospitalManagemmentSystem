package hospital.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class Room extends JFrame implements ActionListener {

    JTable table;
    JButton backButton, refreshButton;

    Room() {
        setTitle("Room Details");
        setSize(800, 500);
        setLocation(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ---------- Title ----------
        JLabel title = new JLabel("Available Room Details", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(new Color(0, 102, 102));
        title.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        add(title, BorderLayout.NORTH);

        // ---------- Table ----------
        table = new JTable();
        table.setFont(new Font("Tahoma", Font.PLAIN, 14));
        table.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // ---------- Bottom Buttons ----------
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(240, 255, 255));

        refreshButton = new JButton("Refresh");
        refreshButton.setBackground(new Color(100, 149, 237));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setFont(new Font("Tahoma", Font.BOLD, 14));
        refreshButton.addActionListener(this);
        buttonPanel.add(refreshButton);

        backButton = new JButton("Back");
        backButton.setBackground(new Color(255, 102, 102));
        backButton.setForeground(Color.WHITE);
        backButton.setFont(new Font("Tahoma", Font.BOLD, 14));
        backButton.addActionListener(this);
        buttonPanel.add(backButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // ---------- Load Data ----------
        loadRoomData();

        setVisible(true);
    }

    // ---------- Fetch Available Room Data ----------
    private void loadRoomData() {
        try {
            Conn c = new Conn();
            String query = "SELECT room_no, Availability, Price, Room_type FROM room";
            ResultSet rs = c.statement.executeQuery(query);

            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("Room No");
            model.addColumn("Availability");
            model.addColumn("Price");
            model.addColumn("Room Type");

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getString("room_no"),
                        rs.getString("Availability"),
                        rs.getString("Price"),
                        rs.getString("Room_type")
                });
            }

            table.setModel(model);
            rs.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ---------- Action Buttons ----------
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == refreshButton) {
            loadRoomData(); // Refresh table data
        } else if (e.getSource() == backButton) {
            new Reception();
            dispose();
        }
    }

    public static void main(String[] args) {
        new Room();
    }
}
