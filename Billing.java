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

public class Billing extends JFrame implements ActionListener {
    JTextField patientID, totalAmount, taxAmount, grandTotal, billingDate;
    JComboBox<String> paymentStatus;
    JButton saveBtn, updateBtn, deleteBtn, readBtn;
JLabel background;
    public Billing() {
        setTitle("Billing");
        setLayout(null);
        setSize(550, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.pink);

        String[] labels = {"Patient ID", "Total Amount", "Tax Amount", "Grand Total", "Billing Date"};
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

        patientID = fields[0];
        totalAmount = fields[1];
        taxAmount = fields[2];
        grandTotal = fields[3];
        billingDate = fields[4];
  ImageIcon bgIcon = new ImageIcon(getClass().getResource("/HMS/images/download.jpeg"));
        Image scaledImg = bgIcon.getImage().getScaledInstance(550, 450, Image.SCALE_SMOOTH);
        background = new JLabel(new ImageIcon(scaledImg));
        background.setBounds(0, 0, 550, 450);
        setContentPane(background);
        setLayout(null);
        JLabel lblStatus = new JLabel("Payment Status:");
        lblStatus.setBounds(20, y, 130, 30);
        this.add(lblStatus);

        paymentStatus = new JComboBox<>(new String[]{"Paid", "Unpaid", "Partial"});
        paymentStatus.setBounds(160, y, 300, 30);
        this.add(paymentStatus);

        saveBtn = new JButton("Save");
        saveBtn.setBounds(20, y + 50, 100, 30);
        saveBtn.addActionListener(this);
        add(saveBtn);

        updateBtn = new JButton("Update");
        updateBtn.setBounds(130, y + 50, 100, 30);
        updateBtn.addActionListener(this);
        add(updateBtn);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(240, y + 50, 100, 30);
        deleteBtn.addActionListener(this);
        add(deleteBtn);

        readBtn = new JButton("Read");
        readBtn.setBounds(350, y + 50, 100, 30);
        readBtn.addActionListener(this);
        add(readBtn);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String op = e.getActionCommand();
        try (Connection con = DBconnection.connect()) {
            int id = Integer.parseInt(patientID.getText());
            double total = Double.parseDouble(totalAmount.getText());
            double tax = Double.parseDouble(taxAmount.getText());
            double grand = Double.parseDouble(grandTotal.getText());
            String date = billingDate.getText();
            String status = paymentStatus.getSelectedItem().toString();

            if (op.equals("Save")) {
                String sql = "INSERT INTO Billing (PatientID, TotalAmount, TaxAmount, GrandTotal, BillingDate, PaymentStatus) VALUES (?, ?, ?, ?, ?, ?)";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, id);
                pst.setDouble(2, total);
                pst.setDouble(3, tax);
                pst.setDouble(4, grand);
                pst.setString(5, date);
                pst.setString(6, status);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Billing record saved!");
            }

            else if (op.equals("Update")) {
                String sql = "UPDATE Billing SET TotalAmount=?, TaxAmount=?, GrandTotal=?, BillingDate=?, PaymentStatus=? WHERE PatientID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setDouble(1, total);
                pst.setDouble(2, tax);
                pst.setDouble(3, grand);
                pst.setString(4, date);
                pst.setString(5, status);
                pst.setInt(6, id);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Billing record updated!");
            }

            else if (op.equals("Delete")) {
                String sql = "DELETE FROM Billing WHERE PatientID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, id);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Billing record deleted!");
            }

            else if (op.equals("Read")) {
                String sql = "SELECT * FROM Billing WHERE PatientID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, id);
                ResultSet rs = pst.executeQuery();
                if (rs.next()) {
                    totalAmount.setText(String.valueOf(rs.getDouble("TotalAmount")));
                    taxAmount.setText(String.valueOf(rs.getDouble("TaxAmount")));
                    grandTotal.setText(String.valueOf(rs.getDouble("GrandTotal")));
                    billingDate.setText(rs.getString("BillingDate"));
                    paymentStatus.setSelectedItem(rs.getString("PaymentStatus"));
                } else {
                    JOptionPane.showMessageDialog(this, "Billing record not found.");
                }
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}

