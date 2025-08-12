package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class FastCash extends JFrame implements ActionListener {

    JButton b1,b2,b3,b4,b5,b6,b7;
    String pin;

    FastCash(String pin) {

        this.pin=pin;

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/ATM-machine.jpg"));
        Image i2=i1.getImage().getScaledInstance(1550,830, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(350,10,100,100);
        JLabel l3=new JLabel(i3);
        l3.setBounds(0,0,1550,830);
        add(l3);

        JLabel label=new JLabel("SELECT  WITHDRAWL  AMOUNT ");
        label.setBounds(390,290,700,35);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("System",Font.BOLD,23));
        l3.add(label);

        b1=new JButton("Rs. 100");
        b1.setBounds(280,412,150,30);
        b1.setBackground(new Color(65,125,128));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        l3.add(b1);

        b2=new JButton("Rs. 500");
        b2.setBounds(720,411,150,30);
        b2.setBackground(new Color(65,125,128));
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        l3.add(b2);

        b3=new JButton("Rs. 1000");
        b3.setBounds(280,451,150,30);
        b3.setBackground(new Color(65,125,128));
        b3.setForeground(Color.WHITE);
        b3.addActionListener(this);
        l3.add(b3);

        b4=new JButton("Rs. 2000");
        b4.setBounds(720,450,150,30);
        b4.setBackground(new Color(65,125,128));
        b4.setForeground(Color.WHITE);
        b4.addActionListener(this);
        l3.add(b4);

        b5=new JButton("Rs. 5000");
        b5.setBounds(280,490,150,30);
        b5.setBackground(new Color(65,125,128));
        b5.setForeground(Color.WHITE);
        b5.addActionListener(this);
        l3.add(b5);

        b6=new JButton("Rs. 10,000");
        b6.setBounds(720,488,150,30);
        b6.setBackground(new Color(65,125,128));
        b6.setForeground(Color.WHITE);
        b6.addActionListener(this);
        l3.add(b6);

        b7=new JButton("BACK");
        b7.setBounds(720,524,150,25);
        b7.setBackground(new Color(65,125,128));
        b7.setForeground(Color.WHITE);
        b7.addActionListener(this);
        l3.add(b7);

        setLayout(null);
        setSize(1550,1080);
        setLocation(0,0);
        setVisible(true);




    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b7) {
            setVisible(false);
            new main_Class(pin);
        }
        String amount=((JButton)e.getSource()).getText().substring(4);
        Conn c=new Conn();
        Date date=new Date();

        try {
            ResultSet resultSet=c.statement.executeQuery("select * from bank where Pin ='"+ pin+ "'");
            int balance=0;
            while(resultSet.next()) {
                if (resultSet.getString("Type").equals("Deposit")) {
                    balance += Integer.parseInt(resultSet.getString("Amount"));
                }else{
                    balance -=Integer.parseInt(resultSet.getString("Amount"));
                }
            }String num="17";

            if(e.getSource()!=b7 && balance < Integer.parseInt(amount)) {
                JOptionPane.showMessageDialog(null,"Insufficient Balance");
                return;
            }

            c.statement.executeUpdate("insert into bank values('"+pin+"','"+date+"','Withdrawl','"+amount+"')");
            JOptionPane.showMessageDialog(null,"Rs. "+amount+ "Debited Successfully");



        } catch (Exception ex) {
            ex.printStackTrace();
        }
        setVisible(false);
        new main_Class(pin);


    }

    public static void main(String[] args) {
        new FastCash("");

    }
}
