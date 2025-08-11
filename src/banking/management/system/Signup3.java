/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package banking.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class Signup3 extends JFrame implements ActionListener {
    JRadioButton b1, b2, b3, b4;
    JCheckBox c1, c2, c3, c4, c5, c6, c7;
    JButton submit, cancel;
    String formno;

    Signup3( String formno) {
        this.formno=formno;
        setLayout(null);
        JLabel l = new JLabel("Page-3 Account Details");
        l.setFont(new Font("Raleway", Font.BOLD, 22));
        l.setBounds(200, 40, 400, 30);
        add(l);

        JLabel type = new JLabel("Account Type");
        type.setFont(new Font("Raleway", Font.BOLD, 16));
        type.setBounds(100, 140, 200, 30);
        add(type);

        b1 = new JRadioButton("Saving Account");
        b1.setFont(new Font("Raleway", Font.BOLD, 16));
        b1.setBounds(100, 180, 200, 20);
        b1.setBackground(Color.WHITE);
        add(b1);

        b2 = new JRadioButton("Fixed Deposit Account");
        b2.setFont(new Font("Raleway", Font.BOLD, 16));
        b2.setBackground(Color.WHITE);
        b2.setBounds(350, 180, 250, 20);
        add(b2);

        b3 = new JRadioButton("Reccuring Deposit Acoount");
        b3.setFont(new Font("Raleway", Font.BOLD, 18));
        b3.setBackground(Color.WHITE);
        b3.setBounds(350, 220, 350, 20);
        add(b3);

        b4 = new JRadioButton("Current Account");
        b4.setFont(new Font("Raleway", Font.BOLD, 18));
        b4.setBackground(Color.WHITE);
        b4.setBounds(100, 220, 250, 20);
        add(b4);

        ButtonGroup gc = new ButtonGroup();
        gc.add(b1);
        gc.add(b2);
        gc.add(b3);
        gc.add(b4);

        JLabel card = new JLabel("Card Number:");
        card.setFont(new Font("Raleway", Font.BOLD, 22));
        card.setBounds(100, 300, 200, 30);
        add(card);

        JLabel cardd = new JLabel("Your 16 Digit Card Number");
        cardd.setFont(new Font("Raleway", Font.BOLD, 12));
        cardd.setBounds(100, 330, 300, 20);
        add(cardd);

        JLabel n = new JLabel("XXXX-XXXX-XXXX-4184");
        n.setFont(new Font("Raleway", Font.BOLD, 22));
        n.setBounds(330, 300, 300, 30);
        add(n);

        JLabel pin = new JLabel("PIN:");
        pin.setFont(new Font("Raleway", Font.BOLD, 22));
        pin.setBounds(100, 370, 200, 30);
        add(pin);

        JLabel pind = new JLabel("Your 4 Digit Password");
        pind.setFont(new Font("Raleway", Font.BOLD, 12));
        pind.setBounds(100, 400, 300, 20);
        add(pind);

        JLabel pn = new JLabel("XXXX");
        pn.setFont(new Font("Raleway", Font.BOLD, 22));
        pn.setBounds(330, 370, 300, 30);
        add(pn);

        JLabel service = new JLabel("Services Required:");
        service.setFont(new Font("Raleway", Font.BOLD, 22));
        service.setBounds(100, 450, 250, 30);
        add(service);

        c1 = new JCheckBox("ATM Card");
        c1.setFont(new Font("Raleway", Font.BOLD, 16));
        c1.setBackground(Color.WHITE);
        c1.setBounds(100, 500, 200, 30);
        add(c1);

        c2 = new JCheckBox("Internet Banking");
        c2.setFont(new Font("Raleway", Font.BOLD, 16));
        c2.setBackground(Color.WHITE);
        c2.setBounds(350, 500, 200, 30);
        add(c2);

        c3 = new JCheckBox("Mobile Banking");
        c3.setFont(new Font("Raleway", Font.BOLD, 16));
        c3.setBackground(Color.WHITE);
        c3.setBounds(100, 550, 200, 30);
        add(c3);

        c4 = new JCheckBox("Cheque Book");
        c4.setFont(new Font("Raleway", Font.BOLD, 16));
        c4.setBackground(Color.WHITE);
        c4.setBounds(350, 550, 200, 30);
        add(c4);

        c5 = new JCheckBox("E-Statement");
        c5.setFont(new Font("Raleway", Font.BOLD, 16));
        c5.setBackground(Color.WHITE);
        c5.setBounds(100, 600, 200, 30);
        add(c5);

        c6 = new JCheckBox("EMAIL & SMS Alerts");
        c6.setFont(new Font("Raleway", Font.BOLD, 16));
        c6.setBackground(Color.WHITE);
        c6.setBounds(350, 600, 200, 30);
        add(c6);

        c7 = new JCheckBox("I hereby declare that the above-entered details are correct to the best of my knowledge");
        c7.setFont(new Font("Raleway", Font.BOLD, 12));
        c7.setBackground(Color.WHITE);
        c7.setBounds(100, 650, 700, 30);
        add(c7);

        submit = new JButton("Submit");
        submit.setFont(new Font("Raleway", Font.BOLD, 14));
        submit.setBounds(250, 720, 100, 30);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        add(submit);

        cancel = new JButton("Cancel");
        cancel.setFont(new Font("Raleway", Font.BOLD, 14));
        cancel.setBounds(420, 720, 100, 30);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        add(cancel);

        getContentPane().setBackground(Color.WHITE);
        setSize(850, 820);
        setLocation(350, 0);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
             String accountType = null;
        
        if (b1.isSelected()) {
            accountType = "Saving Account";
        } else if (b2.isSelected()) {
            accountType = "Fixed Deposit Account";
        } else if (b3.isSelected()) {
            accountType = "Recurring Deposit Account";
        } else if (b4.isSelected()) {
            accountType = "Current Account";
        }
        Random random=new Random();
       long randomPart = Math.abs(random.nextLong() % 1_000_000_0000L);

        // Ensure it fits exactly in 10 digits
        String cardnumber = "" + (5040930000000000L+randomPart );
        String pinnumber=""+Math.abs((random.nextLong()%9000L)+1000L);
        String facility="";
        if(c1.isSelected()){
            facility=facility+"ATM Card";
        }else if(c2.isSelected())
        {
            facility=facility+"Internet Banking";
        }else if(c3.isSelected()){
            facility=facility+"Mobile Banking";
        }else if(c4.isSelected()){
            facility=facility+"Cheque Book";
        }else if(c5.isSelected()){
            facility=facility+"E-Statement";
        }else if(c6.isSelected()){
            facility=facility+"EMAIL & SMS Alerts";
        }
        try{
            if(accountType.equals("")){
                JOptionPane.showMessageDialog(null,"Account Type is Required");
            }else{
                Conn conn=new Conn();
                String query1 = "INSERT INTO signup3 VALUES ('" + formno + "','" + accountType + "','" + cardnumber + "','" + pinnumber + "','" + facility + "')";
                String query2="INSERT INTO login VALUES ('" + formno + "','" + cardnumber + "','" + pinnumber + "')";
                conn.s.executeUpdate(query1);
                conn.s.executeUpdate(query2);
                 JOptionPane.showMessageDialog(null, "Card Number:"+cardnumber+"\nPin:"+pinnumber);
                 setVisible(false);
                 new Deposit(pinnumber).setVisible(false);
                
            }
        }catch(Exception e){
            System.out.print(e);
        }
        } else if (ae.getSource() == cancel) {
            JOptionPane.showMessageDialog(null, "Form Submission Cancelled");
            setVisible(false);
            new Login().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Signup3("");
    }
}
