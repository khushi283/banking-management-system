/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package banking.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;
public class Fastcash extends JFrame implements ActionListener  {
    JButton hundred,five,thousand,twothousand,ten,fivethousand,back;
    String pinnumber;
    Fastcash(String pinnumber)
    {
        this.pinnumber=pinnumber;
        setLayout(null);
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("banking/management/icons/atm.jpg"));
        Image i2=i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);
        
        JLabel text=new JLabel("SELECT WITHDRAWL AMOUNT");
        text.setBounds(210,300,700,35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System",Font.BOLD,16));
        image.add(text);
        hundred = new JButton("Rs 100");
        hundred.setBounds(170, 415, 150, 30);
        hundred.addActionListener(this); // Fix applied
        image.add(hundred);

        thousand = new JButton("Rs 1000");
        thousand.setBounds(355, 415, 150, 30);
        thousand.addActionListener(this); // Fix applied
        image.add(thousand);

        five = new JButton("Rs 500");
        five.setBounds(355, 450, 150, 30);
        five.addActionListener(this); // Fix applied
        image.add(five);

        fivethousand = new JButton("Rs 5000");
        fivethousand.setBounds(170, 450, 150, 30);
        fivethousand.addActionListener(this); // Fix applied
        image.add(fivethousand);

        twothousand = new JButton("Rs 2000");
        twothousand.setBounds(170, 485, 150, 30);
        twothousand.addActionListener(this); // Fix applied
        image.add(twothousand);

        ten = new JButton("Rs 10000");
        ten.setBounds(355, 485, 150, 30);
        ten.addActionListener(this); // Fix applied
        image.add(ten);

        back = new JButton("Back");
        back.setBounds(355, 520, 150, 30);
        back.addActionListener(this);
        image.add(back);

        
        
        
        setUndecorated(true);
        setSize(900, 900);
        setLocation(300, 0);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()==back)
        {
            setVisible(false);
            new Transaction(pinnumber).setVisible(true);
        }else{
            String amount=((JButton)ae.getSource()).getText().substring(3);
            Conn c =new Conn();
            try{
                ResultSet rs=c.s.executeQuery("select*from bank where pinnumber='"+pinnumber+"'");
                int balance=0;
                while(rs.next()){
                    if(rs.getString("type").equals("Deposit")){
                        balance+=Integer.parseInt(rs.getString("amount"));
                        
                    }else{
                        balance-=Integer.parseInt(rs.getString("amount"));
                    }
                }
                if(ae.getSource() != back && balance < Integer.parseInt(amount)){
                    JOptionPane.showMessageDialog(null,"Insufficient Balance");
                    return;
                }
                Date date=new Date();
                String query="insert into bank values('"+pinnumber+"','"+date+"','Withdrawl','"+amount+"')";
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"Rs"+amount+" Debited Successfully");
                setVisible(false);
                new Transaction(pinnumber).setVisible(true);
            }catch(Exception e)
            {
                System.out.println(e);
            }
        }
    }
    public static void main(String args[])
    {
        new Fastcash("");
    }
            
    
}
