/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */package HMS;

import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import javax.swing.*;

public class patients extends JFrame implements ActionListener {

    JTextField[] textFields = new JTextField[8];
    JComboBox<String> genderBox, patientTypeBox;
    JButton saveBtn, readBtn, updateBtn, deleteBtn;
JLabel background;
    public patients() {
          ImageIcon bgIcon = new ImageIcon(getClass().getResource("/HMS/images/patient.jpeg"));
        Image scaledImg = bgIcon.getImage().getScaledInstance(500, 750, Image.SCALE_SMOOTH);
        background = new JLabel(new ImageIcon(scaledImg));
        background.setBounds(0, 0, 500, 750);
        setContentPane(background);
        setLayout(null);
        setTitle("Patients View");
        setLayout(null);
        setSize(500, 750);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.cyan);
        addComponents();
        setVisible(true);
    }

    public void addComponents() {
        JLabel[] labels = new JLabel[10];
        String[] fieldNames = {
            "Patient ID", "Name", "Gender", "Age", "Address",
            "Contact", "Disease", "Patient Type", "Admission Date", "Discharge Date"
        };

        int y = 20;
        int tfIndex = 0;

        for (int i = 0; i < fieldNames.length; i++) {
            labels[i] = new JLabel(fieldNames[i]);
            labels[i].setBounds(20, y, 120, 30);
            labels[i].setOpaque(true);
            labels[i].setBackground(Color.BLACK);
            labels[i].setForeground(Color.WHITE);
            add(labels[i]);

            if (fieldNames[i].equals("Gender")) {
                genderBox = new JComboBox<>(new String[]{"Male", "Female", "Other"});
                genderBox.setBounds(150, y, 200, 30);
                add(genderBox);
            } else if (fieldNames[i].equals("Patient Type")) {
                patientTypeBox = new JComboBox<>(new String[]{"Inpatient", "Outpatient"});
                patientTypeBox.setBounds(150, y, 200, 30);
                add(patientTypeBox);
            } else {
                textFields[tfIndex] = new JTextField();
                textFields[tfIndex].setBounds(150, y, 200, 30);
                add(textFields[tfIndex]);
                tfIndex++;
            }

            y += 50;
        }

        // Buttons
        saveBtn = new JButton("Save");
        saveBtn.setBounds(30, y, 100, 40);
        saveBtn.addActionListener(this);
        add(saveBtn);

        readBtn = new JButton("Read");
        readBtn.setBounds(140, y, 100, 40);
        readBtn.addActionListener(this);
        add(readBtn);

        updateBtn = new JButton("Update");
        updateBtn.setBounds(250, y, 100, 40);
        updateBtn.addActionListener(this);
        add(updateBtn);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(360, y, 100, 40);
        deleteBtn.addActionListener(this);
        add(deleteBtn);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String action = e.getActionCommand();
        try (Connection con = DBconnection.connect()) {
            int patientID = Integer.parseInt(textFields[0].getText());

            if (action.equals("Save")) {
                String sql = "INSERT INTO Patients (PatientID, Name, Gender, Age, Address, Contact, Disease, PatientType, AdmissionDate, DischargeDate) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement pst = con.prepareStatement(sql);
                fillStatement(pst, patientID);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Patient saved successfully!");

            } else if (action.equals("Read")) {
                String sql = "SELECT * FROM Patients WHERE PatientID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, patientID);
                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    textFields[1].setText(rs.getString("Name"));
                    genderBox.setSelectedItem(rs.getString("Gender"));
                    textFields[2].setText(rs.getString("Age"));
                    textFields[3].setText(rs.getString("Address"));
                    textFields[4].setText(rs.getString("Contact"));
                    textFields[5].setText(rs.getString("Disease"));
                    patientTypeBox.setSelectedItem(rs.getString("PatientType"));
                    textFields[6].setText(rs.getString("AdmissionDate"));
                    textFields[7].setText(rs.getString("DischargeDate"));
                } else {
                    JOptionPane.showMessageDialog(this, "Patient not found.");
                }

            } else if (action.equals("Update")) {
                String sql = "UPDATE Patients SET Name=?, Gender=?, Age=?, Address=?, Contact=?, Disease=?, PatientType=?, AdmissionDate=?, DischargeDate=? WHERE PatientID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                fillStatement(pst, patientID, true);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Patient updated successfully!");

            } else if (action.equals("Delete")) {
                String sql = "DELETE FROM Patients WHERE PatientID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, patientID);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Patient deleted successfully!");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    // Fill statement helper method (for Save and Update)
    private void fillStatement(PreparedStatement pst, int id) throws SQLException {
        pst.setInt(1, id);
        pst.setString(2, textFields[1].getText());  // Name
        pst.setString(3, genderBox.getSelectedItem().toString());  // Gender
        pst.setInt(4, Integer.parseInt(textFields[2].getText()));  // Age
        pst.setString(5, textFields[3].getText());  // Address
        pst.setString(6, textFields[4].getText());  // Contact
        pst.setString(7, textFields[5].getText());  // Disease
        pst.setString(8, patientTypeBox.getSelectedItem().toString()); // Patient Type
        pst.setString(9, textFields[6].getText());  // Admission Date
        pst.setString(10, textFields[7].getText()); // Discharge Date
    }

    // Overload for update (PatientID at the end)
    private void fillStatement(PreparedStatement pst, int id, boolean isUpdate) throws SQLException {
        pst.setString(1, textFields[1].getText());  // Name
        pst.setString(2, genderBox.getSelectedItem().toString());  // Gender
        pst.setInt(3, Integer.parseInt(textFields[2].getText()));  // Age
        pst.setString(4, textFields[3].getText());  // Address
        pst.setString(5, textFields[4].getText());  // Contact
        pst.setString(6, textFields[5].getText());  // Disease
        pst.setString(7, patientTypeBox.getSelectedItem().toString()); // Patient Type
        pst.setString(8, textFields[6].getText());  // Admission Date
        pst.setString(9, textFields[7].getText());  // Discharge Date
        pst.setInt(10, id); // WHERE PatientID=?
    }
}

