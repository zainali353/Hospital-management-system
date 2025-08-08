/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HMS;

import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import javax.swing.*;

public class doctors extends JFrame implements ActionListener {
    JTextField[] t = new JTextField[4];
    JButton save, update, delete, read;
JLabel background;
    public doctors() {
          ImageIcon bgIcon = new ImageIcon(getClass().getResource("/HMS/images/doctor.jpeg"));
        Image scaledImg = bgIcon.getImage().getScaledInstance(450, 400, Image.SCALE_SMOOTH);
        background = new JLabel(new ImageIcon(scaledImg));
        background.setBounds(0, 0, 450, 400);
        setContentPane(background);
        setLayout(null);
        this.setTitle("Doctors View");
        this.getContentPane().setBackground(Color.yellow);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setSize(450, 400);
        this.setLayout(null);
        addComponents();
        this.setVisible(true);
    }

    public void addComponents() {
        JLabel[] l = new JLabel[4];
        String[] fields = {"Doctor ID", "Name", "Specialization", "Contact"};
        int y = 20;

        for (int i = 0; i < fields.length; i++) {
            l[i] = new JLabel(fields[i]);
            l[i].setBounds(10, y, 100, 30);
            l[i].setOpaque(true);
            l[i].setBackground(Color.red);
            l[i].setForeground(Color.black);
            this.add(l[i]);

            t[i] = new JTextField();
            t[i].setBounds(120, y, 280, 30);
            this.add(t[i]);

            y += 50;
        }

        save = new JButton("Save");
        save.setBounds(10, y, 100, 30);
        save.addActionListener(this);
        this.add(save);

        update = new JButton("Update");
        update.setBounds(120, y, 100, 30);
        update.addActionListener(this);
        this.add(update);

        delete = new JButton("Delete");
        delete.setBounds(230, y, 100, 30);
        delete.addActionListener(this);
        this.add(delete);

        read = new JButton("Read");
        read.setBounds(340, y, 80, 30);
        read.addActionListener(this);
        this.add(read);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String op = e.getActionCommand();
        int doctorID;
        String name, specialization, contact;

        try {
            doctorID = Integer.parseInt(t[0].getText());
            name = t[1].getText();
            specialization = t[2].getText();
            contact = t[3].getText();

            Connection con = DBconnection.connect();
            PreparedStatement pst;
            ResultSet rs;

            if (op.equals("Save")) {
                String sql = "INSERT INTO doctors (DoctorID, Name, Specialization, Contact) VALUES (?, ?, ?, ?)";
                pst = con.prepareStatement(sql);
                pst.setInt(1, doctorID);
                pst.setString(2, name);
                pst.setString(3, specialization);
                pst.setString(4, contact);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Doctor Saved Successfully!");
            }

            else if (op.equals("Update")) {
                String sql = "UPDATE doctors SET Name=?, Specialization=?, Contact=? WHERE DoctorID=?";
                pst = con.prepareStatement(sql);
                pst.setString(1, name);
                pst.setString(2, specialization);
                pst.setString(3, contact);
                pst.setInt(4, doctorID);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Doctor Updated Successfully!");
            }

            else if (op.equals("Delete")) {
                String sql = "DELETE FROM doctors WHERE DoctorID=?";
                pst = con.prepareStatement(sql);
                pst.setInt(1, doctorID);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Doctor Deleted Successfully!");
            }

            else if (op.equals("Read")) {
                String sql = "SELECT * FROM doctors WHERE DoctorID=?";
                pst = con.prepareStatement(sql);
                pst.setInt(1, doctorID);
                rs = pst.executeQuery();

                if (rs.next()) {
                    t[1].setText(rs.getString("Name"));
                    t[2].setText(rs.getString("Specialization"));
                    t[3].setText(rs.getString("Contact"));
                } else {
                    JOptionPane.showMessageDialog(this, "Doctor not found.");
                }
            }

            con.close();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid Doctor ID.");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}


