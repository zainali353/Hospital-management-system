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

public class rooms extends JFrame implements ActionListener {

    JTextField roomIDField, roomNumberField;
    JComboBox<String> roomTypeBox, isAvailableBox;
    JButton saveBtn, updateBtn, deleteBtn, readBtn;
JLabel background;
    public rooms() {
          ImageIcon bgIcon = new ImageIcon(getClass().getResource("/HMS/images/room.jpeg"));
        Image scaledImg = bgIcon.getImage().getScaledInstance(500, 400, Image.SCALE_SMOOTH);
        background = new JLabel(new ImageIcon(scaledImg));
        background.setBounds(0, 0, 500, 400);
        setContentPane(background);
        setLayout(null);
        setTitle("Rooms");
        setLayout(null);
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.lightGray);

        JLabel lbl0 = new JLabel("Room ID:");
        lbl0.setBounds(20, 20, 100, 30);
        add(lbl0);
        roomIDField = new JTextField();
        roomIDField.setBounds(130, 20, 200, 30);
        add(roomIDField);

        JLabel lbl1 = new JLabel("Room Number:");
        lbl1.setBounds(20, 70, 100, 30);
        add(lbl1);
        roomNumberField = new JTextField();
        roomNumberField.setBounds(130, 70, 200, 30);
        add(roomNumberField);

        JLabel lbl2 = new JLabel("Room Type:");
        lbl2.setBounds(20, 120, 100, 30);
        add(lbl2);
        roomTypeBox = new JComboBox<>(new String[]{"General", "Private", "ICU"});
        roomTypeBox.setBounds(130, 120, 200, 30);
        add(roomTypeBox);

        JLabel lbl3 = new JLabel("Is Available:");
        lbl3.setBounds(20, 170, 100, 30);
        add(lbl3);
        isAvailableBox = new JComboBox<>(new String[]{"true", "false"});
        isAvailableBox.setBounds(130, 170, 200, 30);
        add(isAvailableBox);

        saveBtn = new JButton("Save");
        saveBtn.setBounds(20, 230, 100, 30);
        saveBtn.addActionListener(this);
        add(saveBtn);

        updateBtn = new JButton("Update");
        updateBtn.setBounds(130, 230, 100, 30);
        updateBtn.addActionListener(this);
        add(updateBtn);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(240, 230, 100, 30);
        deleteBtn.addActionListener(this);
        add(deleteBtn);

        readBtn = new JButton("Read");
        readBtn.setBounds(350, 230, 100, 30);
        readBtn.addActionListener(this);
        add(readBtn);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String op = e.getActionCommand();
        try (Connection con = DBconnection.connect()) {

            int roomID = Integer.parseInt(roomIDField.getText());
            String roomNumber = roomNumberField.getText();
            String roomType = roomTypeBox.getSelectedItem().toString();
            boolean isAvailable = Boolean.parseBoolean(isAvailableBox.getSelectedItem().toString());

            if (op.equals("Save")) {
                String sql = "INSERT INTO Rooms (RoomID, RoomNumber, RoomType, IsAvailable) VALUES (?, ?, ?, ?)";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, roomID);
                pst.setString(2, roomNumber);
                pst.setString(3, roomType);
                pst.setBoolean(4, isAvailable);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Room Saved Successfully!");
            }

            else if (op.equals("Update")) {
                String sql = "UPDATE Rooms SET RoomNumber=?, RoomType=?, IsAvailable=? WHERE RoomID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, roomNumber);
                pst.setString(2, roomType);
                pst.setBoolean(3, isAvailable);
                pst.setInt(4, roomID);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Room Updated Successfully!");
            }

            else if (op.equals("Delete")) {
                String sql = "DELETE FROM Rooms WHERE RoomID=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, roomID);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Room Deleted Successfully!");
            }

         else if (op.equals("Read")) {
    if (roomIDField.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter Room ID to search.");
        return;
    }

    String sql = "SELECT * FROM Rooms WHERE RoomID=?";
    PreparedStatement pst = con.prepareStatement(sql);
    pst.setInt(1, Integer.parseInt(roomIDField.getText()));
    ResultSet rs = pst.executeQuery();

    if (rs.next()) {
        roomNumberField.setText(rs.getString("RoomNumber"));
        roomTypeBox.setSelectedItem(rs.getString("RoomType"));
        isAvailableBox.setSelectedItem(rs.getBoolean("IsAvailable") ? "true" : "false");
    } else {
        JOptionPane.showMessageDialog(this, "Room not found.");
    }
}


        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}

