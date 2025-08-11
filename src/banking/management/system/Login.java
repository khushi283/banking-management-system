/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package banking.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*; // Import ActionListener & ActionEvent
import java.sql.*;


public class Login extends JFrame implements ActionListener {
    JButton login, signup, clear;
    JTextField cardTextField;
    JPasswordField pinTextField;

    Login() {
        
       setLayout(null);
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("banking/management/icons/logo.jpg"));
        Image i2=i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(70,10,100,100);
        add(image);
        setTitle("AUTOMATED TELLER MACHINE");
        setLayout(null); // Absolute positioning

        JLabel text = new JLabel("Welcome to ATM");
        text.setFont(new Font("Osward", Font.BOLD, 32));
        text.setBounds(230, 130, 400, 40);
        add(text);

        JLabel card = new JLabel("Card No.:");
        card.setFont(new Font("Raleway", Font.BOLD, 24));
        card.setBounds(120, 200, 150, 30);
        add(card);

        cardTextField = new JTextField();
        cardTextField.setBounds(300, 200, 250, 30);
        add(cardTextField);

        JLabel pin = new JLabel("PIN:");
        pin.setFont(new Font("Raleway", Font.BOLD, 24));
        pin.setBounds(120, 250, 150, 30);
        add(pin);

        pinTextField = new JPasswordField(); // Secure PIN entry
        pinTextField.setBounds(300, 250, 250, 30);
        add(pinTextField);

        // Buttons with improved alignment and readability
        signup = new JButton("SIGN UP");
        signup.setBounds(340, 350, 130, 30);
        signup.setBackground(Color.BLACK);
        signup.setForeground(Color.WHITE);
        signup.setFont(new Font("Arial", Font.BOLD, 14));
        signup.addActionListener(this);
        add(signup);

        clear = new JButton("CLEAR");
        clear.setBounds(430, 300, 100, 30);
        clear.setBackground(Color.BLACK);
        clear.setForeground(Color.WHITE);
        clear.setFont(new Font("Arial", Font.BOLD, 14));
        clear.addActionListener(this);
        add(clear);

        login = new JButton("SIGN IN");
        login.setBounds(300, 300, 100, 30);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.setFont(new Font("Arial", Font.BOLD, 14));
        login.addActionListener(this);
        add(login);

        getContentPane().setBackground(Color.WHITE);

        setSize(700, 500);
        setLocation(350, 200);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // Corrected method signature
    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == clear) {
            cardTextField.setText("");
            pinTextField.setText("");
        } else if (ae.getSource() == login) {
            Conn conn=new Conn();
            String cardnumber = cardTextField.getText();
            String pinnumber=pinTextField.getText();
            String query = "SELECT * FROM login WHERE cardnumber='" + cardnumber + "' AND pin='" + pinnumber + "'";

            try{
                ResultSet rs = conn.s.executeQuery(query);

                if(rs.next()){
                    setVisible(false);
                    new Transaction(pinnumber).setVisible(true);
                }else{
                    JOptionPane.showMessageDialog(null,"Incorrect Card no.");
                }
                
            }catch(Exception e)
            {
                System.out.println(e);
            }
                   
        } else if (ae.getSource() == signup) {
           new Signup1().setVisible(true);
        }
    }

    public static void main(String[] args) {
            new Login();
    }
}