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

public class inpatientDetails extends JFrame implements ActionListener {
    JTextField inpatientIDField, roomIDField;
    JButton saveBtn, updateBtn, deleteBtn, readBtn;
JLabel background;
    public inpatientDetails() {
          ImageIcon bgIcon = new ImageIcon(getClass().getResource("/HMS/images/patient.jpeg"));
        Image scaledImg = bgIcon.getImage().getScaledInstance(450, 300, Image.SCALE_SMOOTH);
        background = new JLabel(new ImageIcon(scaledImg));
        background.setBounds(0, 0, 450, 300);
        setContentPane(background);
        setLayout(null);
        setTitle("Inpatient Details");
        setLayout(null);
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.pink);

        JLabel l1 = new JLabel("Inpatient ID:");
        l1.setBounds(20, 30, 100, 30);
        add(l1);
        inpatientIDField = new JTextField();
        inpatientIDField.setBounds(130, 30, 250, 30);
        add(inpatientIDField);

        JLabel l2 = new JLabel("Room ID:");
        l2.setBounds(20, 80, 100, 30);
        add(l2);
        roomIDField = new JTextField();
        roomIDField.setBounds(130, 80, 250, 30);
        add(roomIDField);

        saveBtn = new JButton("Save");
        saveBtn.setBounds(20, 150, 90, 30);
        saveBtn.addActionListener(this);
        add(saveBtn);

        updateBtn = new JButton("Update");
        updateBtn.setBounds(120, 150, 90, 30);
        updateBtn.addActionListener(this);
        add(updateBtn);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(220, 150, 90, 30);
        deleteBtn.addActionListener(this);
        add(deleteBtn);

        readBtn = new JButton("Read");
        readBtn.setBounds(320, 150, 90, 30);
        readBtn.addActionListener(this);
        add(readBtn);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String op = e.getActionCommand();

        try (Connection con = DBconnection.connect()) {
            int id = Integer.parseInt(inpatientIDField.getText());
            int room = Integer.parseInt(roomIDField.getText());

            if (op.equals("Save")) {
                String sql = "INSERT INTO InpatientDetails (InpatientID, RoomID) VALUES (?, ?)";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, id);
                pst.setInt(2, room);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Inpatient record saved!");

            } else if (op.equals("Update")) {
                String sql = "UPDATE InpatientDetails SET RoomID=? WHERE InpatientID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, room);
                pst.setInt(2, id);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Inpatient record updated!");

            } else if (op.equals("Delete")) {
                String sql = "DELETE FROM InpatientDetails WHERE InpatientID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, id);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Inpatient record deleted!");

            } else if (op.equals("Read")) {
                String sql = "SELECT * FROM InpatientDetails WHERE InpatientID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, id);
                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    roomIDField.setText(String.valueOf(rs.getInt("RoomID")));
                } else {
                    JOptionPane.showMessageDialog(this, "Inpatient not found.");
                }
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}



