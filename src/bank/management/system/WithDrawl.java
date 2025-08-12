package bank.management.system;

import javax.swing.*;
import javax.xml.crypto.Data;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class WithDrawl extends JFrame implements ActionListener {

    String pin;
    TextField textf;
    JButton b1,b2;

     WithDrawl(String pin) {
         this.pin=pin;

         ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/ATM-machine.jpg"));
         Image i2=i1.getImage().getScaledInstance(1550,830, Image.SCALE_DEFAULT);
         ImageIcon i3=new ImageIcon(i2);
         JLabel image=new JLabel(i3);
         image.setBounds(350,10,100,100);
         JLabel l3=new JLabel(i3);
         l3.setBounds(0,0,1550,830);
         add(l3);

         JLabel label1=new JLabel("MAXIMUM WITHDRAWAL IS RS.10,000");
         label1.setForeground(Color.WHITE);
         label1.setFont(new Font("System",Font.BOLD,16));
         label1.setBounds(440,290,700,35);
         l3.add(label1);

         JLabel label2=new JLabel("PLEASE ENTER YOUR AMOUNT");
         label2.setForeground(Color.WHITE);
         label2.setFont(new Font("System",Font.BOLD,16));
         label2.setBounds(452,320,700,35);
         l3.add(label2);

         textf=new TextField();
         textf.setBackground(new Color(65,125,128));
         textf.setForeground(Color.WHITE);
         textf.setBounds(429,360,320,25);
         textf.setFont(new Font("Raleway",Font.BOLD,18));
         l3.add(textf);

         b1=new JButton("WITHDRAWAL");
         b1.setBounds(720,475,150,30);
         b1.setBackground(new Color(65,125,128));
         b1.setForeground(Color.WHITE);
         b1.addActionListener(this);
         l3.add(b1);

         b2=new JButton("BACK");
         b2.setBounds(720,514,150,30);
         b2.setBackground(new Color(65,125,128));
         b2.setForeground(Color.WHITE);
         b2.addActionListener(this);
         l3.add(b2);

         setLayout(null);
         setSize(1550,1080);
         setLocation(0,0);
         setVisible(true);

     }

    @Override
    public void actionPerformed(ActionEvent e) {
         if(e.getSource()==b1) {
             try {
                 String amount = textf.getText();
                 Date date = new Date();
                 if (textf.getText().equals("")) {
                     JOptionPane.showMessageDialog(null, "Please enter the Amount you want to withdraw");
                 } else {
                     Conn c = new Conn();
                     ResultSet resultSet = c.statement.executeQuery("select * from bank where Pin = '" + pin + "'");
                     int balance = 0;
                     while (resultSet.next()) {
                         if (resultSet.getString("Type").equals("Deposit")) {
                             balance += Integer.parseInt(resultSet.getString("Amount"));
                         } else {
                             balance -= Integer.parseInt(resultSet.getString("Amount"));
                         }
                     }
                     if (balance < Integer.parseInt(amount)) {
                         JOptionPane.showMessageDialog(null, "Insufficient Balance");
                         return;
                     }
                     c.statement.executeUpdate("insert into bank values('" + pin + "', '" + date + "','Withdrawl','" + amount + "')");
                     JOptionPane.showMessageDialog(null, "Rs." + amount + " Debited Successfully");
                     setVisible(false);
                     new main_Class(pin);


                 }

             } catch (Exception ex) {
                 ex.printStackTrace();
             }
         } else if(e.getSource()==b2) {
             setVisible(false);
             new main_Class(pin);

         }

    }

    public static void main(String[] args) {
      new WithDrawl("");
    }
}
