package hospital.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class UpdatePatient extends JFrame implements ActionListener {

    JTextField textName, textRoom, textTime, textDeposit, textPending, textTotal;
    JButton btnCheck, btnUpdate, btnBack;

    UpdatePatient() {
        setTitle("Update Patient Payment Details");
        setLayout(null);
        setSize(850, 600);
        setLocation(400, 150);
        getContentPane().setBackground(new Color(240, 255, 255));

        JLabel title = new JLabel("Update Patient Details");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(new Color(0, 102, 102));
        title.setBounds(280, 40, 400, 40);
        add(title);

        JLabel lblName = new JLabel("Patient Name:");
        lblName.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblName.setBounds(100, 120, 150, 30);
        add(lblName);

        textName = new JTextField();
        textName.setBounds(250, 120, 200, 30);
        add(textName);

        JLabel lblRoom = new JLabel("Room No:");
        lblRoom.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblRoom.setBounds(100, 170, 150, 30);
        add(lblRoom);

        textRoom = new JTextField();
        textRoom.setBounds(250, 170, 200, 30);
        textRoom.setEditable(false);
        add(textRoom);

        JLabel lblTime = new JLabel("Admit Time:");
        lblTime.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblTime.setBounds(100, 220, 150, 30);
        add(lblTime);

        textTime = new JTextField();
        textTime.setBounds(250, 220, 200, 30);
        textTime.setEditable(false);
        add(textTime);

        JLabel lblTotal = new JLabel("Total Bill (₹):");
        lblTotal.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblTotal.setBounds(100, 270, 150, 30);
        add(lblTotal);

        textTotal = new JTextField();
        textTotal.setBounds(250, 270, 200, 30);
        textTotal.setEditable(false);
        add(textTotal);

        JLabel lblDeposit = new JLabel("Deposit Paid (₹):");
        lblDeposit.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblDeposit.setBounds(100, 320, 150, 30);
        add(lblDeposit);

        textDeposit = new JTextField();
        textDeposit.setBounds(250, 320, 200, 30);
        add(textDeposit);

        JLabel lblPending = new JLabel("Pending Amount (₹):");
        lblPending.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblPending.setBounds(100, 370, 180, 30);
        add(lblPending);

        textPending = new JTextField();
        textPending.setBounds(250, 370, 200, 30);
        textPending.setEditable(false);
        add(textPending);

        // Buttons
        btnCheck = new JButton("Check");
        btnCheck.setBounds(500, 120, 100, 30);
        btnCheck.setBackground(new Color(102, 153, 255));
        btnCheck.setForeground(Color.WHITE);
        add(btnCheck);

        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(250, 430, 100, 35);
        btnUpdate.setBackground(new Color(0, 153, 76));
        btnUpdate.setForeground(Color.WHITE);
        add(btnUpdate);

        btnBack = new JButton("Back");
        btnBack.setBounds(370, 430, 100, 35);
        btnBack.setBackground(new Color(255, 99, 71));
        btnBack.setForeground(Color.WHITE);
        add(btnBack);

        // Action Listeners
        btnCheck.addActionListener(this);
        btnUpdate.addActionListener(this);
        btnBack.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnCheck) {
            checkPatient();
        } else if (ae.getSource() == btnUpdate) {
            updateDeposit();
        } else if (ae.getSource() == btnBack) {
            new Reception();
            dispose();
        }
    }

    private void checkPatient() {
        String name = textName.getText();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a patient name!");
            return;
        }

        try {
            Conn conn = new Conn();
            String query = "SELECT * FROM patient_info WHERE Name = '" + name + "'";
            ResultSet rs = conn.getStatement().executeQuery(query);

            if (rs.next()) {
                String room = rs.getString("Room_Number");
                String time = rs.getString("Time");
                int deposit = rs.getInt("Deposit");

                textRoom.setText(room);
                textTime.setText(time);
                textDeposit.setText(String.valueOf(deposit));

                // Get total room price from 'room' table
                String priceQuery = "SELECT Price FROM room WHERE room_no = '" + room + "'";
                ResultSet rs2 = conn.getStatement().executeQuery(priceQuery);
                int total = 0;
                if (rs2.next()) {
                    total = rs2.getInt("Price");
                }

                textTotal.setText(String.valueOf(total));

                // Calculate pending amount
                int pending = total - deposit;
                if (pending < 0) pending = 0;
                textPending.setText(String.valueOf(pending));

            } else {
                JOptionPane.showMessageDialog(this, "Patient not found!");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void updateDeposit() {
        String name = textName.getText();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please check patient details first!");
            return;
        }

        try {
            int newDeposit = Integer.parseInt(textDeposit.getText());
            int total = Integer.parseInt(textTotal.getText());
            int pending = total - newDeposit;
            if (pending < 0) pending = 0;
            textPending.setText(String.valueOf(pending));

            Conn conn = new Conn();
            String updateQuery = "UPDATE patient_info SET Deposit = " + newDeposit + " WHERE Name = '" + name + "'";
            conn.getStatement().executeUpdate(updateQuery);

            JOptionPane.showMessageDialog(this, "Patient deposit updated successfully!");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid deposit amount!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new UpdatePatient();
    }
}
