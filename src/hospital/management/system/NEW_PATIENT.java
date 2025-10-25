package hospital.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class NEW_PATIENT extends JFrame {

    JTextField textName, textDisease, textDeposit, textTime, textIdNumber;
    JComboBox<String> comboIdType, comboGender, comboRoom;

    NEW_PATIENT() {
        setTitle("Add New Patient");
        setSize(850, 600);
        setLocation(400, 150);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(224, 255, 255)); // light blue
        panel.setBounds(0, 0, 850, 600);
        add(panel);

        JLabel title = new JLabel("New Patient Form");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(new Color(0, 102, 102));
        title.setBounds(300, 30, 300, 40);
        panel.add(title);

        // ---------- ID Type ----------
        JLabel labelId = new JLabel("ID Type:");
        labelId.setFont(new Font("Tahoma", Font.PLAIN, 16));
        labelId.setBounds(80, 100, 100, 30);
        panel.add(labelId);

        comboIdType = new JComboBox<>(new String[]{"Aadhar Card", "PAN Card"});
        comboIdType.setBounds(200, 100, 200, 30);
        comboIdType.setBackground(Color.WHITE);
        panel.add(comboIdType);

        // ---------- ID Number ----------
        JLabel labelIdNumber = new JLabel("ID Number:");
        labelIdNumber.setFont(new Font("Tahoma", Font.PLAIN, 16));
        labelIdNumber.setBounds(80, 150, 100, 30);
        panel.add(labelIdNumber);

        textIdNumber = new JTextField();
        textIdNumber.setBounds(200, 150, 200, 30);
        panel.add(textIdNumber);

        // ---------- Name ----------
        JLabel labelName = new JLabel("Name:");
        labelName.setFont(new Font("Tahoma", Font.PLAIN, 16));
        labelName.setBounds(80, 200, 100, 30);
        panel.add(labelName);

        textName = new JTextField();
        textName.setBounds(200, 200, 200, 30);
        panel.add(textName);

        // ---------- Gender ----------
        JLabel labelGender = new JLabel("Gender:");
        labelGender.setFont(new Font("Tahoma", Font.PLAIN, 16));
        labelGender.setBounds(80, 250, 100, 30);
        panel.add(labelGender);

        comboGender = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        comboGender.setBounds(200, 250, 200, 30);
        comboGender.setBackground(Color.WHITE);
        panel.add(comboGender);

        // ---------- Disease ----------
        JLabel labelDisease = new JLabel("Disease:");
        labelDisease.setFont(new Font("Tahoma", Font.PLAIN, 16));
        labelDisease.setBounds(80, 300, 100, 30);
        panel.add(labelDisease);

        textDisease = new JTextField();
        textDisease.setBounds(200, 300, 200, 30);
        panel.add(textDisease);

        // ---------- Room ----------
        JLabel labelRoom = new JLabel("Room No:");
        labelRoom.setFont(new Font("Tahoma", Font.PLAIN, 16));
        labelRoom.setBounds(80, 350, 100, 30);
        panel.add(labelRoom);

        comboRoom = new JComboBox<>();
        comboRoom.setBounds(200, 350, 200, 30);
        comboRoom.setBackground(Color.WHITE);
        panel.add(comboRoom);

        // Load only available rooms from database
        try {
            Conn conn = new Conn();
            String query = "SELECT room_no FROM room WHERE Availability = 'Available'";
            ResultSet rs = conn.getStatement().executeQuery(query);
            while (rs.next()) {
                comboRoom.addItem(rs.getString("room_no"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // ---------- Deposit ----------
        JLabel labelDeposit = new JLabel("Deposit:");
        labelDeposit.setFont(new Font("Tahoma", Font.PLAIN, 16));
        labelDeposit.setBounds(80, 400, 100, 30);
        panel.add(labelDeposit);

        textDeposit = new JTextField();
        textDeposit.setBounds(200, 400, 200, 30);
        panel.add(textDeposit);

        // ---------- Date & Time ----------
        JLabel labelTime = new JLabel("Date & Time:");
        labelTime.setFont(new Font("Tahoma", Font.PLAIN, 16));
        labelTime.setBounds(80, 450, 120, 30);
        panel.add(labelTime);

        textTime = new JTextField();
        textTime.setBounds(200, 450, 200, 30);
        textTime.setEditable(false);
        panel.add(textTime);

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        textTime.setText(dtf.format(LocalDateTime.now()));

        // ---------- Buttons ----------
        JButton btnSave = new JButton("Save");
        btnSave.setBounds(150, 500, 120, 35);
        btnSave.setBackground(new Color(0, 153, 76));
        btnSave.setForeground(Color.WHITE);
        btnSave.setFont(new Font("Tahoma", Font.BOLD, 15));
        panel.add(btnSave);

        JButton btnBack = new JButton("Back");
        btnBack.setBounds(300, 500, 120, 35);
        btnBack.setBackground(new Color(255, 102, 102));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFont(new Font("Tahoma", Font.BOLD, 15));
        panel.add(btnBack);

        // ---------- Image ----------
        try {
            ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/patient.png"));
            Image img = i1.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
            JLabel imageLabel = new JLabel(new ImageIcon(img));
            imageLabel.setBounds(550, 180, 200, 200);
            panel.add(imageLabel);
        } catch (Exception e) {
            System.out.println("Patient image not found.");
        }

        // ---------- Back ----------
        btnBack.addActionListener(e -> {
            new Reception();
            dispose();
        });

        // ---------- Save ----------
        btnSave.addActionListener(e -> {
            String idType = (String) comboIdType.getSelectedItem();
            String name = textName.getText();
            String gender = (String) comboGender.getSelectedItem();
            String disease = textDisease.getText();
            String roomNumber = (String) comboRoom.getSelectedItem();
            String time = textTime.getText();

            try {
                long idNumber = Long.parseLong(textIdNumber.getText());
                int deposit = Integer.parseInt(textDeposit.getText());

                Conn connObj = new Conn();

                // 🧠 Step 1: Check if room is available
                String checkQuery = "SELECT Availability FROM room WHERE room_no = '" + roomNumber + "'";
                ResultSet rs = connObj.getStatement().executeQuery(checkQuery);
                if (rs.next()) {
                    String availability = rs.getString("Availability");
                    if (!availability.equalsIgnoreCase("Available")) {
                        JOptionPane.showMessageDialog(this, "This room is already occupied! Please choose another room.");
                        return;
                    }
                }

                // 🧩 Step 2: Insert new patient
                String insertQuery = "INSERT INTO patient_info (ID, Number, Name, Gender, patient_Disease, Room_Number, Time, Deposit) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement ps = connObj.getConnection().prepareStatement(insertQuery);
                ps.setString(1, idType);
                ps.setLong(2, idNumber);
                ps.setString(3, name);
                ps.setString(4, gender);
                ps.setString(5, disease);
                ps.setString(6, roomNumber);
                ps.setString(7, time);
                ps.setInt(8, deposit);
                ps.executeUpdate();

                // 🧩 Step 3: Update room status to occupied
                String updateQuery = "UPDATE room SET Availability = 'Occupied' WHERE room_no = '" + roomNumber + "'";
                connObj.getStatement().executeUpdate(updateQuery);

                ps.close();
                JOptionPane.showMessageDialog(this, "Patient information saved successfully!");
                new Reception();
                dispose();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid numeric values for ID Number and Deposit.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new NEW_PATIENT();
    }
}
