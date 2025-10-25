package hospital.management.system;

import java.awt.*;

import java.awt.event.*;
import javax.swing.*;

public class Reception extends JFrame implements ActionListener {

    JButton btnAddPatient, btnUpdatePatient, btnPatientInfo, btnRoom, btnSearchRoom, btnDepartment, btnDischarge, btnLogout;

    Reception() {
        setTitle("Hospital Management System - Reception");
        setLayout(null);
        setSize(900, 600);
        setLocation(400, 180);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ---------- HEADER PANEL ----------
        JPanel header = new JPanel();
        header.setLayout(null);
        header.setBounds(0, 0, 900, 150);
        header.setBackground(new Color(109, 164, 170)); // teal blue
        add(header);

        JLabel title = new JLabel("Reception Dashboard");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.BLACK);
        title.setBounds(310, 50, 400, 40);
        header.add(title);

        // Doctor image
        try {
            ImageIcon drIcon = new ImageIcon(ClassLoader.getSystemResource("icon/dr.png"));
            Image drImg = drIcon.getImage().getScaledInstance(130, 130, Image.SCALE_SMOOTH);
            JLabel drLabel = new JLabel(new ImageIcon(drImg));
            drLabel.setBounds(20, 10, 130, 130);
            header.add(drLabel);
        } catch (Exception e) {
            System.out.println("Doctor image not found.");
        }

        // Ambulance image
        try {
            ImageIcon ambIcon = new ImageIcon(ClassLoader.getSystemResource("icon/amb.png"));
            Image ambImg = ambIcon.getImage().getScaledInstance(130, 130, Image.SCALE_SMOOTH);
            JLabel ambLabel = new JLabel(new ImageIcon(ambImg));
            ambLabel.setBounds(740, 10, 130, 130);
            header.add(ambLabel);
        } catch (Exception e) {
            System.out.println("Ambulance image not found.");
        }

        // ---------- MAIN CONTENT PANEL ----------
        JPanel content = new JPanel();
        content.setLayout(new GridLayout(8, 1, 20, 20)); // 8 rows now
        content.setBounds(280, 150, 320, 400);
        content.setBackground(Color.WHITE);
        content.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 102), 2));
        add(content);

        // Buttons
        btnAddPatient = new JButton("Add New Patient");
        btnUpdatePatient = new JButton("Update Patient Details");
        btnPatientInfo = new JButton("Patient Info");
        btnRoom = new JButton("Room Details");
        btnSearchRoom = new JButton("Search Room");
        btnDepartment = new JButton("Department Info");
        btnDischarge = new JButton("Discharge Patient"); // ✅ new button
        btnLogout = new JButton("Logout");

        // Style buttons
        styleButton(btnAddPatient, new Color(102, 204, 153));
        styleButton(btnUpdatePatient, new Color(60, 179, 113));
        styleButton(btnPatientInfo, new Color(255, 204, 102));
        styleButton(btnRoom, new Color(135, 206, 250));
        styleButton(btnSearchRoom, new Color(255, 182, 193));
        styleButton(btnDepartment, new Color(221, 160, 221));
        styleButton(btnDischarge, new Color(255, 165, 0));
        styleButton(btnLogout, new Color(255, 99, 71));

        // Add buttons to panel
        content.add(btnAddPatient);
        content.add(btnPatientInfo);
        content.add(btnUpdatePatient);
        content.add(btnRoom);
        content.add(btnSearchRoom);
        content.add(btnDepartment);
        content.add(btnDischarge);
        content.add(btnLogout);

        // Add action listeners
        btnAddPatient.addActionListener(this);
        btnUpdatePatient.addActionListener(this);
        btnPatientInfo.addActionListener(this);
        btnRoom.addActionListener(this);
        btnSearchRoom.addActionListener(this);
        btnDepartment.addActionListener(this);
        btnDischarge.addActionListener(this);
        btnLogout.addActionListener(this);

        getContentPane().setBackground(new Color(240, 248, 255));
        setVisible(true);
    }

    private void styleButton(JButton button, Color color) {
        button.setFont(new Font("Tahoma", Font.BOLD, 15));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnAddPatient) {
            new NEW_PATIENT();
            dispose();
        } else if (ae.getSource() == btnUpdatePatient) {
            new UpdatePatient();
            dispose();
        } else if (ae.getSource() == btnPatientInfo) {
            new AllPatient();
            dispose();
        } else if (ae.getSource() == btnRoom) {
            new Room();
            dispose();
        } else if (ae.getSource() == btnSearchRoom) {
            new SearchRoom();
            dispose();
        } else if (ae.getSource() == btnDepartment) {
            new Department();
            dispose();
        } else if (ae.getSource() == btnDischarge) {
            new DischargePatient();
            dispose();
        } else if (ae.getSource() == btnLogout) {
            new Login();
            dispose();
        }
    }

    public static void main(String[] args) {
        new Reception();
    }
}
