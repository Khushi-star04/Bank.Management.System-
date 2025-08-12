package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {
    JLabel label1, label2, label3;
    JTextField textField2;
    JPasswordField passwordField3;
    JButton but1,but2,but3;

    Login() {
        super("Bank Management System");
        //Image showing code we need to write it 1st before set visibility
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/bank.png"));
        Image i2=i1.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(350,10,100,100);
        add(image);
        //Another image to show....
        ImageIcon ii1=new ImageIcon(ClassLoader.getSystemResource("icons/atm.png"));
        Image ii2=ii1.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon ii3=new ImageIcon(ii2);
        JLabel iimage=new JLabel(ii3);
        iimage.setBounds(140,350,100,100);
        add(iimage);
        //Labelling
        label1 =new JLabel("WELCOME TO ATM");
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("AvantGrade",Font.BOLD, 38));
        label1.setBounds(230,125,450,40);
        add(label1);
    //2nd card LABEL
        label2=new JLabel("Card No :");
        label2.setFont(new Font("Ralway",Font.BOLD,28));
        label2.setForeground(Color.WHITE);
        label2.setBounds(150,195,375,30);
        add(label2);
        //Text field
        textField2=new JTextField(15);
        textField2.setBounds(325,190,230,30);
        textField2.setFont(new Font("Arial",Font.BOLD,14));
        add(textField2);
        //Pin Label
        label3=new JLabel("PIN :");
        label3.setFont(new Font("Ralway",Font.BOLD,28));
        label3.setForeground(Color.WHITE);
        label3.setBounds(150,250,375,30);
        add(label3);
        //Password field
        passwordField3=new JPasswordField(15);
        passwordField3.setBounds(325,250,230,30);
        passwordField3.setFont(new Font("Arial",Font.BOLD,14));
        add(passwordField3);

        //Button adding
        but1=new JButton("SIGN IN");
        but1.setFont(new Font("Arial",Font.BOLD,14));
        but1.setBackground(Color.BLACK);
        but1.setForeground(Color.WHITE);
        but1.setBounds(310,300,100,30);
        but1.addActionListener(this);
        add(but1);

        but2=new JButton("CLEAR");
        but2.setFont(new Font("Arial",Font.BOLD,14));
        but2.setBackground(Color.BLACK);
        but2.setForeground(Color.WHITE);
        but2.setBounds(470,300,100,30);
        but2.addActionListener(this);
        add(but2);

        but3=new JButton("SIGN UP");
        but3.setFont(new Font("Arial",Font.BOLD,14));
        but3.setBackground(Color.BLACK);
        but3.setForeground(Color.WHITE);
        but3.setBounds(310,350,260,30);
        but3.addActionListener(this);
        add(but3);


        //Another image add background...
        ImageIcon iii1=new ImageIcon(ClassLoader.getSystemResource("icons/mm.jpg"));
        Image iii2=iii1.getImage().getScaledInstance(850,480, Image.SCALE_DEFAULT);
        ImageIcon iii3=new ImageIcon(iii2);
        JLabel iiimage=new JLabel(iii3);
        iiimage.setBounds(0,0,850,480);
        add(iiimage);

        //Setting Screen size
        setLayout(null);
        setSize(850,488);
        setLocation(450,200);
        //setUndecorated(true);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == but1) {
                Conn c=new Conn();
                String cardno=textField2.getText();
                String pin=passwordField3.getText();
                String q="select * from login where Card_no = '"+cardno+"' and Pin = '"+pin+"'";
                ResultSet resultSet=c.statement.executeQuery(q);
                if(resultSet.next()) {
                    setVisible(false);
                    new main_Class(pin);
                }else {
                    JOptionPane.showMessageDialog(null,"Incorrect Card Number or PIN");
                }


            }else if(e.getSource()==but2) {
                textField2.setText("");
                passwordField3.setText("");
            }else if(e.getSource()==but3) {
                new Signup();
                setVisible(false);

            }
        } catch (Exception E) {
            E.printStackTrace();
        }
    }


    public static void main(String[] args)  {
        new Login();
    }
}