/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */package banking.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class Pinchange extends JFrame implements ActionListener {
    
    JPasswordField t1, t2;
    JButton b1, b2;                               
    JLabel l1, l2, l3;
    String pin;
    
    Pinchange(String pin) {
        this.pin = pin;
       
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("banking/management/icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);

        l1 = new JLabel("CHANGE YOUR PIN");
        l1.setFont(new Font("System", Font.BOLD, 16));
        l1.setForeground(Color.WHITE);
        
        l2 = new JLabel("New PIN:");
        l2.setFont(new Font("System", Font.BOLD, 16));
        l2.setForeground(Color.WHITE);
        
        l3 = new JLabel("Re-Enter New PIN:");
        l3.setFont(new Font("System", Font.BOLD, 16));
        l3.setForeground(Color.WHITE);
        
        t1 = new JPasswordField();
        t1.setFont(new Font("Raleway", Font.BOLD, 25));
        
        t2 = new JPasswordField();
        t2.setFont(new Font("Raleway", Font.BOLD, 25));
        
        b1 = new JButton("CHANGE");
        b2 = new JButton("BACK");
        
        b1.addActionListener(this);
        b2.addActionListener(this);
        
        setLayout(null);
        
        l1.setBounds(280, 330, 800, 35);
        image.add(l1);
        
        l2.setBounds(180, 390, 150, 35);
        image.add(l2);
        
        l3.setBounds(180, 440, 200, 35);
        image.add(l3);
        
        t1.setBounds(350, 390, 180, 25);
        image.add(t1);
        
        t2.setBounds(350, 440, 180, 25);
        image.add(t2);
        
        b1.setBounds(390, 588, 150, 35);
        image.add(b1);
        
        b2.setBounds(390, 633, 150, 35);
        image.add(b2);
        
        setSize(960, 1080);
        setLocation(500, 0);
        setUndecorated(true);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        try {        
            String npin = new String(t1.getPassword()); // Correct way to get password
            String rpin = new String(t2.getPassword()); // Correct way to get password
            
            if (!npin.equals(rpin)) {
                JOptionPane.showMessageDialog(null, "Entered PIN does not match");
                return;
            }
            
            if (npin.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Enter New PIN");
                return;
            }
            
            if (rpin.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Re-Enter new PIN");
                return;
            }
            
            if (ae.getSource() == b1) {
                Conn c1 = new Conn();
                String q1 = "UPDATE bank SET pinnumber = '" + rpin + "' WHERE pinnumber = '" + pin + "'";
                String q2 = "UPDATE login SET pin = '" + rpin + "' WHERE pin = '" + pin + "'";
                String q3 = "UPDATE signup3 SET pin = '" + rpin + "' WHERE pin = '" + pin + "'";

                c1.s.executeUpdate(q1);
                c1.s.executeUpdate(q2);
                c1.s.executeUpdate(q3);

                JOptionPane.showMessageDialog(null, "PIN changed successfully");
                setVisible(false);
                new Transaction(rpin).setVisible(true);
            
            } else if (ae.getSource() == b2) {
                new Transaction(pin).setVisible(true);
                setVisible(false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Pinchange("").setVisible(true);
    }
}
