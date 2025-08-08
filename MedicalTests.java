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

public class MedicalTests extends JFrame implements ActionListener {
    JTextField testID, testName, testType, testDate, patientID, doctorID;
    JButton saveBtn, updateBtn, deleteBtn, readBtn;
JLabel background;
    public MedicalTests() {
          ImageIcon bgIcon = new ImageIcon(getClass().getResource("/HMS/images/lab.jpeg"));
        Image scaledImg = bgIcon.getImage().getScaledInstance(500, 450, Image.SCALE_SMOOTH);
        background = new JLabel(new ImageIcon(scaledImg));
        background.setBounds(0, 0, 500, 450);
        setContentPane(background);
        setLayout(null);
        setTitle("Medical Tests");
        setLayout(null);
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.lightGray);

        String[] labels = {"Test ID", "Test Name", "Test Type", "Test Date (YYYY-MM-DD)", "Patient ID", "Doctor ID"};
        JTextField[] fields = new JTextField[labels.length];
        int y = 30;

        for (int i = 0; i < labels.length; i++) {
            JLabel lbl = new JLabel(labels[i]);
            lbl.setBounds(20, y, 150, 30);
            add(lbl);

            fields[i] = new JTextField();
            fields[i].setBounds(180, y, 250, 30);
            add(fields[i]);

            y += 50;
        }

        testID = fields[0];
        testName = fields[1];
        testType = fields[2];
        testDate = fields[3];
        patientID = fields[4];
        doctorID = fields[5];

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

            int id = Integer.parseInt(testID.getText());
            String name = testName.getText();
            String type = testType.getText();
            String date = testDate.getText();
            int patID = Integer.parseInt(patientID.getText());
            int docID = Integer.parseInt(doctorID.getText());

            if (op.equals("Save")) {
                String sql = "INSERT INTO MedicalTests (TestID, TestName, TestType, TestDate, PatientID, DoctorID) VALUES (?, ?, ?, ?, ?, ?)";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, id);
                pst.setString(2, name);
                pst.setString(3, type);
                pst.setString(4, date);
                pst.setInt(5, patID);
                pst.setInt(6, docID);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Test Saved!");
            }

            else if (op.equals("Update")) {
                String sql = "UPDATE MedicalTests SET TestName=?, TestType=?, TestDate=?, PatientID=?, DoctorID=? WHERE TestID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, name);
                pst.setString(2, type);
                pst.setString(3, date);
                pst.setInt(4, patID);
                pst.setInt(5, docID);
                pst.setInt(6, id);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Test Updated!");
            }

            else if (op.equals("Delete")) {
                String sql = "DELETE FROM MedicalTests WHERE TestID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, id);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Test Deleted!");
            }

            else if (op.equals("Read")) {
                String sql = "SELECT * FROM MedicalTests WHERE TestID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, id);
                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    testName.setText(rs.getString("TestName"));
                    testType.setText(rs.getString("TestType"));
                    testDate.setText(rs.getString("TestDate"));
                    patientID.setText(String.valueOf(rs.getInt("PatientID")));
                    doctorID.setText(String.valueOf(rs.getInt("DoctorID")));
                } else {
                    JOptionPane.showMessageDialog(this, "Test not found.");
                }
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}


