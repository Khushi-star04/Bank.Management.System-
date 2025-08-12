package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Pin extends JFrame implements ActionListener {
    JButton b1,b2;
    JPasswordField p1,p2;
    String pin;
    Pin( String pin) {
        this.pin=pin;

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/ATM-machine.jpg"));
        Image i2=i1.getImage().getScaledInstance(1550,830, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(350,10,100,100);
        JLabel l3=new JLabel(i3);
        l3.setBounds(0,0,1550,830);
        add(l3);

        JLabel label1=new JLabel("CHANGE YOUR PIN");
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("System",Font.BOLD,18));
        label1.setBounds(420,290,400,35);
        l3.add(label1);

        JLabel label2=new JLabel("NEW PIN");
        label2.setForeground(Color.WHITE);
        label2.setFont(new Font("System",Font.BOLD,16));
        label2.setBounds(420,330,150,35);
        l3.add(label2);

        p1=new JPasswordField();
        p1.setBackground(new Color(65,125,128));
        p1.setForeground(Color.WHITE);
        p1.setBounds(600,330,200,35);
        p1.setFont(new Font("Raleway",Font.BOLD,18));
        l3.add(p1);

        JLabel label3=new JLabel("Re-Enter NEW PIN");
        label3.setForeground(Color.WHITE);
        label3.setFont(new Font("System",Font.BOLD,16));
        label3.setBounds(420,370,400,35);
        l3.add(label3);

        p2=new JPasswordField();
        p2.setBackground(new Color(65,125,128));
        p2.setForeground(Color.WHITE);
        p2.setBounds(600,375,200,35);
        p2.setFont(new Font("Raleway",Font.BOLD,18));
        l3.add(p2);

        b1=new JButton("CHANGE");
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

        setSize(1550,1080);
        setLayout(null);
        setLocation(0,0);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {
            String pin1 = p1.getText();
            String pin2 = p2.getText();

            if(!pin1.equals(pin2)) {
                JOptionPane.showMessageDialog(null,"Entered PIN does'nt match");
                return;
            }
            if(e.getSource()==b1) {
                if(p1.getText().equals("")) {
                    JOptionPane.showMessageDialog(null,"Entered NEW PIN ");
                     return;
                }
                if(p2.getText().equals("")) {
                    JOptionPane.showMessageDialog(null," Re-enter NEW PIN ");
                    return;

                }
                Conn c=new Conn();
                String q1="update bank set Pin = '"+pin1+"'  where Pin = '"+pin+"'";
                String q2="update login set Pin = '"+pin1+"' where Pin = '"+pin+"'";
                String q3="update signup3 set Pin = '"+pin1+"'  where Pin = '"+pin+"'";

                c.statement.executeUpdate(q1);
                c.statement.executeUpdate(q2);
                c.statement.executeUpdate(q3);

                JOptionPane.showMessageDialog(null,"PIN change successfully");
                setVisible(false);
                new main_Class(pin);

            } else if(e.getSource()==b2) {
              new main_Class(pin);//you need to write here pin1 for update while depositing money and in main_class also pass pin1....
              setVisible(false);
            }


        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    public static void main(String[] args) {
        new Pin("");

    }
}
