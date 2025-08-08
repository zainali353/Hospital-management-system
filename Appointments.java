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

public class Appointments extends JFrame implements ActionListener {
    JTextField appointmentID, patientID, doctorID, date, time;
    JComboBox<String> statusBox;
    JButton saveBtn, updateBtn, deleteBtn, readBtn;
JLabel background;
    public Appointments() {
          ImageIcon bgIcon = new ImageIcon(getClass().getResource("/HMS/images/appoint.jpeg"));
        Image scaledImg = bgIcon.getImage().getScaledInstance(500, 450, Image.SCALE_SMOOTH);
        background = new JLabel(new ImageIcon(scaledImg));
        background.setBounds(0, 0, 500, 450);
        setContentPane(background);
        setLayout(null);
        setTitle("Appointments");
        setLayout(null);
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.orange);

        String[] labels = {"Appointment ID", "Patient ID", "Doctor ID", "Date (YYYY-MM-DD)", "Time (HH:MM)", "Status"};
        JTextField[] fields = new JTextField[5];
        int y = 30;

        for (int i = 0; i < 5; i++) {
            JLabel lbl = new JLabel(labels[i]);
            lbl.setBounds(20, y, 150, 30);
            add(lbl);

            fields[i] = new JTextField();
            fields[i].setBounds(180, y, 250, 30);
            add(fields[i]);

            y += 50;
        }

        appointmentID = fields[0];
        patientID = fields[1];
        doctorID = fields[2];
        date = fields[3];
        time = fields[4];

        JLabel lblStatus = new JLabel("Status:");
        lblStatus.setBounds(20, y, 150, 30);
        add(lblStatus);

        statusBox = new JComboBox<>(new String[]{"Scheduled", "Completed", "Cancelled"});
        statusBox.setBounds(180, y, 250, 30);
        add(statusBox);

        y += 50;

        saveBtn = new JButton("Save");
        saveBtn.setBounds(20, y, 100, 30);
        saveBtn.addActionListener(this);
        add(saveBtn);

        updateBtn = new JButton("Update");
        updateBtn.setBounds(130, y, 100, 30);
        updateBtn.addActionListener(this);
        add(updateBtn);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(240, y, 100, 30);
        deleteBtn.addActionListener(this);
        add(deleteBtn);

        readBtn = new JButton("Read");
        readBtn.setBounds(350, y, 100, 30);
        readBtn.addActionListener(this);
        add(readBtn);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String op = e.getActionCommand();
        try (Connection con = DBconnection.connect()) {
            int aID = Integer.parseInt(appointmentID.getText());
            int pID = Integer.parseInt(patientID.getText());
            int dID = Integer.parseInt(doctorID.getText());
            String aDate = date.getText();
            String aTime = time.getText();
            String status = statusBox.getSelectedItem().toString();

            if (op.equals("Save")) {
                String sql = "INSERT INTO Appointments (AppointmentID, PatientID, DoctorID, `AppointmentDate`, AppointmentTime, Status) VALUES (?, ?, ?, ?, ?, ?)";

                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, aID);
                pst.setInt(2, pID);
                pst.setInt(3, dID);
                pst.setString(4, aDate);
                pst.setString(5, aTime);
                pst.setString(6, status);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Appointment Saved!");
            }

            else if (op.equals("Update")) {
String sql = "UPDATE Appointments SET PatientID=?, DoctorID=?, `AppointmentDate`=?, AppointmentTime=?, Status=? WHERE AppointmentID=?";
               
// String sql = "UPDATE Appointments SET PatientID=?, DoctorID=?, Date=?, Time=?, Status=? WHERE AppointmentID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, pID);
                pst.setInt(2, dID);
                pst.setString(3, aDate);
                pst.setString(4, aTime);
                pst.setString(5, status);
                pst.setInt(6, aID);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Appointment Updated!");
            }

            else if (op.equals("Delete")) {
                String sql = "DELETE FROM Appointments WHERE AppointmentID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, aID);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Appointment Deleted!");
            }

            else if (op.equals("Read")) {
                String sql = "SELECT * FROM Appointments WHERE AppointmentID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, aID);
                ResultSet rs = pst.executeQuery();
date.setText(rs.getString("Date")); 

                if (rs.next()) {
                    patientID.setText(String.valueOf(rs.getInt("PatientID")));
                    doctorID.setText(String.valueOf(rs.getInt("DoctorID")));
                    date.setText(rs.getString("AppointmentDate"));
                    time.setText(rs.getString("AppointmentTime"));
                    statusBox.setSelectedItem(rs.getString("Status"));
                } else {
                    JOptionPane.showMessageDialog(this, "Appointment not found.");
                }
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}
