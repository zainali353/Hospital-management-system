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

public class BillItems extends JFrame implements ActionListener {
    JTextField billID, description, amount;
    JComboBox<String> itemType;
    JButton saveBtn, updateBtn, deleteBtn, readBtn;
JLabel background;
    public BillItems() {
          ImageIcon bgIcon = new ImageIcon(getClass().getResource("/HMS/images/bill.jpeg"));
        Image scaledImg = bgIcon.getImage().getScaledInstance(500, 400, Image.SCALE_SMOOTH);
        background = new JLabel(new ImageIcon(scaledImg));
        background.setBounds(0, 0, 500, 400);
        setContentPane(background);
        setLayout(null);
        setTitle("Bill Items");
        setLayout(null);
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.orange);

        JLabel lbl1 = new JLabel("Bill ID:");
        lbl1.setBounds(20, 30, 100, 30);
        add(lbl1);
        billID = new JTextField();
        billID.setBounds(160, 30, 250, 30);
        add(billID);

        JLabel lbl2 = new JLabel("Item Type:");
        lbl2.setBounds(20, 80, 100, 30);
        add(lbl2);
        itemType = new JComboBox<>(new String[]{"Doctor Fee", "Room Charge", "Test Charge", "Medication"});
        itemType.setBounds(160, 80, 250, 30);
        add(itemType);

        JLabel lbl3 = new JLabel("Description:");
        lbl3.setBounds(20, 130, 100, 30);
        add(lbl3);
        description = new JTextField();
        description.setBounds(160, 130, 250, 30);
        add(description);

        JLabel lbl4 = new JLabel("Amount:");
        lbl4.setBounds(20, 180, 100, 30);
        add(lbl4);
        amount = new JTextField();
        amount.setBounds(160, 180, 250, 30);
        add(amount);

        saveBtn = new JButton("Save");
        saveBtn.setBounds(20, 240, 100, 30);
        saveBtn.addActionListener(this);
        add(saveBtn);

        updateBtn = new JButton("Update");
        updateBtn.setBounds(130, 240, 100, 30);
        updateBtn.addActionListener(this);
        add(updateBtn);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(240, 240, 100, 30);
        deleteBtn.addActionListener(this);
        add(deleteBtn);

        readBtn = new JButton("Read");
        readBtn.setBounds(350, 240, 100, 30);
        readBtn.addActionListener(this);
        add(readBtn);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String op = e.getActionCommand();
        try (Connection con = DBconnection.connect()) {
            int id = Integer.parseInt(billID.getText());
            String type = itemType.getSelectedItem().toString();
            String desc = description.getText();
            double amt = Double.parseDouble(amount.getText());

            if (op.equals("Save")) {
                String sql = "INSERT INTO BillItems (BillID, ItemType, Description, Amount) VALUES (?, ?, ?, ?)";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, id);
                pst.setString(2, type);
                pst.setString(3, desc);
                pst.setDouble(4, amt);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Bill Item Saved!");

            } else if (op.equals("Update")) {
                String sql = "UPDATE BillItems SET ItemType=?, Description=?, Amount=? WHERE BillID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, type);
                pst.setString(2, desc);
                pst.setDouble(3, amt);
                pst.setInt(4, id);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Bill Item Updated!");

            } else if (op.equals("Delete")) {
                String sql = "DELETE FROM BillItems WHERE BillID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, id);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Bill Item Deleted!");

            } else if (op.equals("Read")) {
                String sql = "SELECT * FROM BillItems WHERE BillID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, id);
                ResultSet rs = pst.executeQuery();
                if (rs.next()) {
                    itemType.setSelectedItem(rs.getString("ItemType"));
                    description.setText(rs.getString("Description"));
                    amount.setText(String.valueOf(rs.getDouble("Amount")));
                } else {
                    JOptionPane.showMessageDialog(this, "Bill Item not found.");
                }
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}

