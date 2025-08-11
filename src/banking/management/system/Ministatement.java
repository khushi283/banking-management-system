/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */package banking.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class Ministatement extends JFrame implements ActionListener {
 
    JButton b1;
    JLabel l1, l3, l4;

    Ministatement(String pin) {
        super("Mini Statement");
        getContentPane().setBackground(Color.WHITE);
        setSize(400, 600);
        setLocation(20, 20);
        setLayout(null);  

        
        l1 = new JLabel();  
        l1.setBounds(20, 140, 350, 200);
        add(l1);

        JLabel l2 = new JLabel(" State Bank Of India");  
        l2.setBounds(100, 20, 250, 30);
        l2.setFont(new Font("System",Font.BOLD,20));
        l2.setForeground(Color.BLACK);
        add(l2);

        l3 = new JLabel();  
        l3.setBounds(20, 80, 300, 20);
        add(l3);

        l4 = new JLabel(); 
        l4.setBounds(20, 400, 300, 20);
        add(l4);

        
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("SELECT * FROM login WHERE pin = '" + pin + "'");
            if (rs.next()) {
                String cardNo = rs.getString("cardnumber");
                l3.setText("Card Number: " + cardNo.substring(0, 4) + "XXXXXXXX" + cardNo.substring(12));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        
        try {
            int balance = 0;
            Conn c1 = new Conn();
            ResultSet rs = c1.s.executeQuery("SELECT * FROM bank WHERE pinnumber = '" + pin + "'");
            StringBuilder transactionText = new StringBuilder("<html>");  // ✅ Use StringBuilder

            while (rs.next()) {
                transactionText.append(rs.getString("date"))
                        .append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;")
                        .append(rs.getString("type"))
                        .append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;")
                        .append(rs.getString("amount"))
                        .append("<br><br>");

                if (rs.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(rs.getString("amount"));
                } else {
                    balance -= Integer.parseInt(rs.getString("amount"));
                }
            }
            transactionText.append("</html>");  
            l1.setText(transactionText.toString());  

            l4.setText("Your total Balance is Rs " + balance);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Exit Button
        b1 = new JButton("Exit");
        b1.setBounds(20, 500, 100, 25);
        add(b1);
        b1.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        this.setVisible(false);
    }

    public static void main(String[] args) {
        new Ministatement("").setVisible(true);
    }
}
