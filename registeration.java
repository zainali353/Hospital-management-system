/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HMS;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class registeration extends JFrame implements ActionListener {

    JTextField txtName, txtEmail, txtPhone;
    JPasswordField txtPassword;
    JButton registerBtn;
    JLabel imageLabel,background;

    public registeration() {
        setTitle("User Registration");
        setLayout(null);
        setSize(450, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.LIGHT_GRAY);

       
//         ImageIcon bgIcon = new ImageIcon(getClass().getResource("/HMS/images/reg.jpeg"));
//        Image scaledImg = bgIcon.getImage().getScaledInstance(450, 420, Image.SCALE_SMOOTH);
//        background = new JLabel(new ImageIcon(scaledImg));
//        background.setBounds(0, 0, 450, 420);
//        setContentPane(background);
//        setLayout(null);

        // Form Labels and Fields
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(30, 150, 100, 30);
        add(nameLabel);
        txtName = new JTextField();
        txtName.setBounds(140, 150, 250, 30);
        add(txtName);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(30, 200, 100, 30);
        add(emailLabel);
        txtEmail = new JTextField();
        txtEmail.setBounds(140, 200, 250, 30);
        add(txtEmail);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(30, 250, 100, 30);
        add(passLabel);
        txtPassword = new JPasswordField();
        txtPassword.setBounds(140, 250, 250, 30);
        add(txtPassword);

        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(30, 300, 100, 30);
        add(phoneLabel);
        txtPhone = new JTextField();
        txtPhone.setBounds(140, 300, 250, 30);
        add(txtPhone);

        registerBtn = new JButton("Register");
        registerBtn.setBounds(160, 360, 120, 40);
        registerBtn.setBackground(Color.green);
        registerBtn.addActionListener(this);
        add(registerBtn);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        String password = new String(txtPassword.getPassword());
        String phone = txtPhone.getText().trim();

        if (name.isEmpty() || email.isEmpty() || password.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields");
            return;
        }

        try {
            Connection con = DBconnection.connect();
            String sql = "INSERT INTO users (name, email, password, phone) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, name);
            pst.setString(2, email);
            pst.setString(3, password);
            pst.setString(4, phone);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Registration Successful!");
            con.close();
            dispose(); // close the registration form

        } catch (SQLException ex) {
            if (ex.getMessage().contains("Duplicate")) {
                JOptionPane.showMessageDialog(this, "Email already registered.");
            } else {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        }
    }

  
}
