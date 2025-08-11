/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package banking.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Signup2 extends JFrame implements ActionListener 
    {
    
    JTextField   panTextField, aadharTextField;
    JRadioButton yes, no,y,n;
    JComboBox religion,category,occ,edu,income;
    JButton next;
    String formno;

    Signup2(String formno) {
        this.formno=formno;
        setLayout(null);
        setTitle("NEW ACCOUNT APPLICATION - PAGE 2");

        JLabel AdditionalDetails = new JLabel("Page 2: Additional Details");
        AdditionalDetails.setFont(new Font("Raleway", Font.BOLD, 20));
        AdditionalDetails.setBounds(140, 60, 400, 30);
        add(AdditionalDetails);

        JLabel name = new JLabel("Religion :");
        name.setFont(new Font("Raleway", Font.BOLD, 20));
        name.setBounds(100, 120, 200, 30);
        add(name);
        
        
        String vReligion[] ={"Hindu","Sikh","Muslim","Christian","Others"};
        religion=new JComboBox(vReligion);
        religion.setBounds(300, 120, 400, 30);
        religion.setBackground(Color.WHITE);
        add(religion);

        JLabel fname = new JLabel("Category:");
        fname.setFont(new Font("Raleway", Font.BOLD, 20));
        fname.setBounds(100, 170, 200, 30);
        add(fname);
        
        String cast[] ={"GENERAL","ST","SC","OBC"};
        category=new JComboBox(cast);
        category.setBounds(300, 170, 400, 30);
        category.setBackground(Color.WHITE);
        add(category);

        JLabel dob = new JLabel("Income:");
        dob.setFont(new Font("Raleway", Font.BOLD, 20));
        dob.setBounds(100, 220, 200, 30);
        add(dob);
        
        String incomeCategory[] ={"NULL","<2 lakh","<5 lakh","<10 lakh"};
        income=new JComboBox(incomeCategory);
        income.setBounds(300, 220, 400, 30);
        income.setBackground(Color.WHITE);
        add(income);
       
        JLabel gender = new JLabel("Educational:");
        gender.setFont(new Font("Raleway", Font.BOLD, 20));
        gender.setBounds(100, 270, 200, 30);
        add(gender);

       
        JLabel email = new JLabel("Qualification:");
        email.setFont(new Font("Raleway", Font.BOLD, 20));
        email.setBounds(100, 290, 200, 30);
        add(email);
        
        String education[] ={"Non-Grauate","Graduate","Post-Graduate","Doctrate","Others"};
        edu=new JComboBox(education);
        edu.setBounds(300, 270, 400, 30);
        edu.setBackground(Color.WHITE);
        add(edu);
 

        JLabel marital = new JLabel("Occupation:");
        marital.setFont(new Font("Raleway", Font.BOLD, 20));
        marital.setBounds(100, 370, 200, 30);
        add(marital);

        String occupation[] ={"Salaried","Self-Employee","Retired","Student","Others"};
        occ=new JComboBox(occupation);
        occ.setBounds(300, 375, 400, 30);
        occ.setBackground(Color.WHITE);
        add(occ);
        

        JLabel address = new JLabel("Pan no.:");
        address.setFont(new Font("Raleway", Font.BOLD, 20));
        address.setBounds(100, 420, 200, 30);
        add(address);

        panTextField = new JTextField();
        panTextField.setFont(new Font("Raleway", Font.PLAIN, 18));
        panTextField.setBounds(300, 420, 400, 30);
        add(panTextField);

        JLabel city = new JLabel("Aadhar no.:");
        city.setFont(new Font("Raleway", Font.BOLD, 20));
        city.setBounds(100, 470, 200, 30);
        add(city);

        aadharTextField = new JTextField();
        aadharTextField.setFont(new Font("Raleway", Font.PLAIN, 18));
        aadharTextField.setBounds(300, 470, 400, 30);
        add(aadharTextField);

        JLabel state = new JLabel("Existing account:");
        state.setFont(new Font("Raleway", Font.BOLD, 20));
        state.setBounds(100, 520, 200, 30);
        add(state);

        y = new JRadioButton("Yes");
        y.setFont(new Font("Raleway", Font.PLAIN, 18));
        y.setBackground(Color.WHITE);
        y.setBounds(300, 520, 80, 30);
        add(y);

        n = new JRadioButton("No");
        n.setFont(new Font("Raleway", Font.PLAIN, 18));
        n.setBackground(Color.WHITE);
        n.setBounds(400, 520, 100, 30);
        add(n);

        ButtonGroup Grou = new ButtonGroup();
        Grou.add(y);
        Grou.add(n);


        JLabel pincode = new JLabel("Senior citizen:");
        pincode.setFont(new Font("Raleway", Font.BOLD, 20));
        pincode.setBounds(100, 570, 200, 30);
        add(pincode);
        
        yes = new JRadioButton("Yes");
        yes.setFont(new Font("Raleway", Font.PLAIN, 18));
        yes.setBackground(Color.WHITE);
        yes.setBounds(300, 570, 80, 30);
        add(yes);

        no = new JRadioButton("No");
        no.setFont(new Font("Raleway", Font.PLAIN, 18));
        no.setBackground(Color.WHITE);
        no.setBounds(400, 570, 100, 30);
        add(no);

        ButtonGroup Group = new ButtonGroup();
        Group.add(yes);
        Group.add(no);

        next = new JButton("Next");
        next.setFont(new Font("Raleway", Font.BOLD, 18));
        next.setBounds(620, 630, 80, 30);
        next.addActionListener(this);
        add(next);

        getContentPane().setBackground(Color.WHITE);
        setSize(850, 700);
        setLocation(350, 10);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == next) {
            
            String sreligion = (String) religion.getSelectedItem();
            String scategory = (String) category.getSelectedItem();
            String sincome = (String) income.getSelectedItem();
            String seducation = (String) edu.getSelectedItem();
            String soccupation = (String) occ.getSelectedItem();
            String span = panTextField.getText();
            String saadhar = aadharTextField.getText();
            String senior = yes.isSelected() ? "Yes" : "No";
            String existingAccount = y.isSelected() ? "Yes" : "No";

            if (span.equals("") || saadhar.equals("")) {
                JOptionPane.showMessageDialog(null, "All fields are required");
            } else {
                try {
                    Conn c = new Conn();
                    String query = "INSERT INTO Signup2 (formno, religion, category, income, education, occupation, pan, aadhar, senior, existingAccount) " +
                            "VALUES ('" + formno + "', '" + sreligion + "', '" + scategory + "', '" + sincome + "', '" + seducation + "', '" + soccupation + "', '" + span + "', '" + saadhar + "', '" + senior + "', '" + existingAccount + "')";
                    c.s.executeUpdate(query);
                    JOptionPane.showMessageDialog(null, "Form Submitted Successfully");
                    
                    // Move to next form (e.g., SignupThree)
                   setVisible(false);
                    new Signup3(formno).setVisible(true);
                } catch (Exception e) {
                    System.out.println(e);
                }
            }
        }
    }

    public static void main(String[] args) {
        new Signup2 ("");
    }
}

