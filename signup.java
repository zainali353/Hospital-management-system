/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HMS;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class signup extends JFrame implements ActionListener {
    JTextField txtEmail;
    JPasswordField txtPassword;
    JButton btnRegister, btnLogin, btnClear;
    JCheckBox showPassword;
JLabel background;
    public signup() {
        setTitle("Signup Page");
        setSize(450, 420);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.LIGHT_GRAY);

     
          ImageIcon bgIcon = new ImageIcon(getClass().getResource("/HMS/images/download.jpeg"));
        Image scaledImg = bgIcon.getImage().getScaledInstance(450, 420, Image.SCALE_SMOOTH);
        background = new JLabel(new ImageIcon(scaledImg));
        background.setBounds(0, 0, 450, 420);
        setContentPane(background);
        setLayout(null);

        JLabel logoLabel = new JLabel();
        logoLabel.setBounds(160, 10, 100, 100);
        add(logoLabel);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(50, 120, 100, 30);
        add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(150, 120, 200, 30);
        add(txtEmail);

        // Password
        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setBounds(50, 170, 100, 30);
        add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(150, 170, 200, 30);
        add(txtPassword);

        // Show/Hide password checkbox
        showPassword = new JCheckBox("Show Password");
        showPassword.setBounds(150, 210, 200, 20);
        showPassword.setBackground(Color.LIGHT_GRAY);
        showPassword.addActionListener(this);
        add(showPassword);

        // Buttons
        btnRegister = new JButton("Register");
        btnRegister.setBounds(30, 250, 120, 40);
        btnRegister.addActionListener(this);
        add(btnRegister);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(165, 250, 120, 40);
        btnLogin.addActionListener(this);
        add(btnLogin);

        btnClear = new JButton("Clear");
        btnClear.setBounds(300, 250, 100, 40);
        btnClear.addActionListener(this);
        add(btnClear);

        setLocationRelativeTo(null); // Center screen
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String email = txtEmail.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        if (e.getSource() == showPassword) {
            txtPassword.setEchoChar(showPassword.isSelected() ? (char) 0 : '*');
        }

        else if (e.getSource() == btnRegister) {
            new registeration();

        } else if (e.getSource() == btnLogin) {
            if (email.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter both email and password.");
                return;
            }

            try (Connection con = DBconnection.connect()) {
                String sql = "SELECT * FROM users WHERE email = ? AND password = ?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, email);
                pst.setString(2, password);
                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    JOptionPane.showMessageDialog(this, "Login Successful!");
                    new dashboard(); // Change as needed
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Email or Password.");
                }

            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
            }

        } else if (e.getSource() == btnClear) {
            txtEmail.setText("");
            txtPassword.setText("");
        }
    }

 
}

