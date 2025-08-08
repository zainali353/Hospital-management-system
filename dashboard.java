/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HMS;

import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import javax.swing.JFrame;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

/**
 *
 * @author Administrator
 */
public class dashboard extends JFrame implements ActionListener{
    JLabel background;
 public dashboard(){
    ImageIcon bgIcon = new ImageIcon(getClass().getResource("/HMS/images/room.jpeg"));
Image img = bgIcon.getImage().getScaledInstance(400, 600, Image.SCALE_SMOOTH);
JLabel background = new JLabel(new ImageIcon(img));
background.setBounds(0, 0, 450, 420);
setContentPane(background);

     this.setTitle("Dashboard");
  this.setLayout(null);
        this.setSize(400, 600);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.getContentPane().setBackground(Color.cyan);
        this.setVisible(true);
        this.addcomp();
 }
    public void addcomp() {
        try{
        String[] buttonNames = {
            "Patients", "Doctors", "Rooms", "Inpatient Details",
            "Appointments", "Medical Tests", "Lab Reports",
            "Billing", "Bill Items"
        };
        int y = 20;
        for (int i = 0; i < buttonNames.length; i++) {
            JButton btn = new JButton(buttonNames[i]);
            btn.setBounds(100, y, 200, 40);
            btn.setFocusPainted(false);
            btn.setBackground(Color.WHITE);
            this.add(btn);
      
            y += 50;
            btn.addActionListener(this);
        }
    }
        catch(Exception ex){
        JOptionPane.showMessageDialog(null, "Error in buttons"+ex.getMessage());
        }
        
        }
    
    @Override
     public void actionPerformed(ActionEvent e){
         try{
        String op=e.getActionCommand();
        if(op.compareTo("Patients")==0){
            new patients();
        }else
        if(op.compareTo("Doctors")==0){
            new doctors();
        }else if(op.compareTo("Rooms")==0){
            new rooms();
        }else if(op.compareTo("Inpatient Details")==0){
            new inpatientDetails();
        }else if(op.compareTo("Appointments")==0){
            new Appointments();
        }else if(op.compareTo("Medical Tests")==0){
            new MedicalTests();
        }else if(op.compareTo("Lab Reports")==0){
            new LabReports();
        }else if(op.compareTo("Billing")==0){
            new Billing();
        }else if(op.compareTo("Bill Items")==0){
            new BillItems();
        }
}
         catch(Exception ex){
             JOptionPane.showMessageDialog(null,"You clicked the wrong buuton"+ex.getMessage());
         }
     }


}
    
    
   
    
    

