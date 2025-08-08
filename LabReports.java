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

public class LabReports extends JFrame implements ActionListener {

    JTextField testID, results, interpretation, remarks;
    JButton saveBtn, updateBtn, deleteBtn, readBtn;
JLabel background;
    public LabReports() {
          ImageIcon bgIcon = new ImageIcon(getClass().getResource("/HMS/images/room.jpeg"));
        Image scaledImg = bgIcon.getImage().getScaledInstance(550, 400, Image.SCALE_SMOOTH);
        background = new JLabel(new ImageIcon(scaledImg));
        background.setBounds(0, 0, 550, 400);
        setContentPane(background);
        setLayout(null);
        setTitle("Lab Reports");
        setLayout(null);
        setSize(550, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.white);

        String[] labels = {"Test ID", "Results", "Interpretation", "DoctorRemarks"};
        JTextField[] fields = new JTextField[labels.length];
        int y = 30;

        for (int i = 0; i < labels.length; i++) {
            JLabel lbl = new JLabel(labels[i]);
            lbl.setBounds(20, y, 130, 30);
            add(lbl);

            fields[i] = new JTextField();
            fields[i].setBounds(160, y, 300, 30);
            add(fields[i]);

            y += 50;
        }

        testID = fields[0];
        results = fields[1];
        interpretation = fields[2];
        remarks = fields[3];

        saveBtn = new JButton("Save");
        saveBtn.setBounds(20, y + 10, 100, 30);
        saveBtn.addActionListener(this);
        add(saveBtn);

        updateBtn = new JButton("Update");
        updateBtn.setBounds(130, y + 10, 100, 30);
        updateBtn.addActionListener(this);
        add(updateBtn);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(240, y + 10, 100, 30);
        deleteBtn.addActionListener(this);
        add(deleteBtn);

        readBtn = new JButton("Read");
        readBtn.setBounds(350, y + 10, 100, 30);
        readBtn.addActionListener(this);
        add(readBtn);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String op = e.getActionCommand();
        try (Connection con = DBconnection.connect()) {

            int id = Integer.parseInt(testID.getText());
            String res = results.getText();
            String interp = interpretation.getText();
            String remark = remarks.getText();

            if (op.equals("Save")) {
                String sql = "INSERT INTO LabReports (TestID, Results, Interpretation, DoctorRemarks) VALUES (?, ?, ?, ?)";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, id);
                pst.setString(2, res);
                pst.setString(3, interp);
                pst.setString(4, remark);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Lab Report Saved!");
            }

            else if (op.equals("Update")) {
                String sql = "UPDATE LabReports SET Results=?, Interpretation=?, DoctorRemarks=? WHERE TestID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, res);
                pst.setString(2, interp);
                pst.setString(3, remark);
                pst.setInt(4, id);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Lab Report Updated!");
            }

            else if (op.equals("Delete")) {
                String sql = "DELETE FROM LabReports WHERE TestID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, id);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Lab Report Deleted!");
            }

            else if (op.equals("Read")) {
                String sql = "SELECT * FROM LabReports WHERE TestID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, id);
                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    results.setText(rs.getString("Results"));
                    interpretation.setText(rs.getString("Interpretation"));
                    remarks.setText(rs.getString("DoctorRemarks"));
                } else {
                    JOptionPane.showMessageDialog(this, "Lab Report not found.");
                }
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}


