package hospital.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {

    JTextField textField;
    JPasswordField passwordField;
    JButton loginButton, cancelButton;

    Login() {
        setTitle("Hospital Management System - Login");
        setSize(600, 350);
        setLocation(450, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(new Color(230, 240, 250)); // light blue background

        // Panel
        JPanel loginPanel = new JPanel();
        loginPanel.setBounds(100, 50, 400, 220);
        loginPanel.setBackground(Color.WHITE);
        loginPanel.setLayout(null);
        add(loginPanel);

        // Title
        JLabel title = new JLabel("Login");
        title.setFont(new Font("Tahoma", Font.BOLD, 22));
        title.setForeground(new Color(70, 130, 180));
        title.setBounds(170, 10, 100, 30);
        loginPanel.add(title);

        // User ID Label
        JLabel userLabel = new JLabel("User ID:");
        userLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        userLabel.setBounds(50, 60, 100, 25);
        loginPanel.add(userLabel);

        // User ID TextField
        textField = new JTextField();
        textField.setBounds(150, 60, 180, 25);
        loginPanel.add(textField);

        // Password Label
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        passLabel.setBounds(50, 100, 100, 25);
        loginPanel.add(passLabel);

        // Password Field
        passwordField = new JPasswordField();
        passwordField.setBounds(150, 100, 180, 25);
        loginPanel.add(passwordField);

        // Login Button
        loginButton = new JButton("Login");
        loginButton.setBounds(100, 150, 90, 30);
        loginButton.setBackground(new Color(100, 149, 237));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setFont(new Font("Tahoma", Font.BOLD, 13));
        loginButton.addActionListener(this);
        loginPanel.add(loginButton);

        // Cancel Button
        cancelButton = new JButton("Cancel");
        cancelButton.setBounds(210, 150, 90, 30);
        cancelButton.setBackground(new Color(220, 20, 60));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFocusPainted(false);
        cancelButton.setFont(new Font("Tahoma", Font.BOLD, 13));
        cancelButton.addActionListener(this);
        loginPanel.add(cancelButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == loginButton) {
            String id = textField.getText();
            String pass = new String(passwordField.getPassword());

            try {
                Conn c = new Conn(); // Your DB connection class
                String query = "SELECT * FROM login WHERE ID='" + id + "' AND Password='" + pass + "'";
                ResultSet rs = c.statement.executeQuery(query);

                if (rs.next()) {
                    // Open Reception page after successful login
                    setVisible(false);
                    new Reception();  // ✅ Opens Reception.java
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid ID or Password!");
                }

            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage());
            }

        } else if (ae.getSource() == cancelButton) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
