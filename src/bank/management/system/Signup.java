package bank.management.system;
import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class Signup extends JFrame implements ActionListener {
    JRadioButton r1,r2,r3,m1,m2,m3;
    JButton next;
    JTextField textName,textFnm,textEmail,textadd,textCity,textpin,textst;
    JDateChooser dateChooser;
    Random rn=new Random();
    long first4=(rn.nextLong() % 9000L) +1000L;
    String first= " "+Math.abs(first4);

    class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            int w = getWidth();
            int h = getHeight();

            // Example: Gradient 1 from your image
            Color topColor = Color.decode("#FFADF8");
            Color bottomColor = Color.decode("#655CE5");

            GradientPaint gp = new GradientPaint(0, 0, topColor, 0, h, bottomColor);
            g2d.setPaint(gp);
            g2d.fillRect(0, 0, w, h);
        }
    }

    Signup() {
        super("APPLICATION FORM");

        setContentPane(new GradientPanel());  // ✅ Set gradient background panel

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/account.png"));
        Image i2=i1.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(25,10,100,100);
        add(image);

        ImageIcon ii1=new ImageIcon(ClassLoader.getSystemResource("icons/form.png"));
        Image ii2=ii1.getImage().getScaledInstance(100,90, Image.SCALE_DEFAULT);
        ImageIcon ii3=new ImageIcon(ii2);
        JLabel iimage=new JLabel(ii3);
        iimage.setBounds(720,12,100,80);
        add(iimage);

     //Labelling Front
        JLabel label1=new JLabel("APPLICATION FORM NO."+first);
        label1.setBounds(160,20,600,40);
        label1.setFont(new Font("Raleway",Font.BOLD,38));
        add(label1);

        JLabel label2=new JLabel("Page 1");
        label2.setFont(new Font("Ralway",Font.BOLD,22));
        label2.setBounds(350,70,600,30);
        add(label2);

        JLabel label3=new JLabel("Personal Details");
        label3.setFont(new Font("Raleway",Font.BOLD,22));
        label3.setBounds(300,90,600,30);
        add(label3);
     //Form filling area
        JLabel labelname=new JLabel("Name :");
        labelname.setFont(new Font("Raleway",Font.BOLD,20));
        labelname.setBounds(100,190,100,30);
        add(labelname);

        textName=new JTextField();
        textName.setFont(new Font("Raleway",Font.BOLD,14));
        textName.setBounds(300,190,400,30);
        add(textName);

        JLabel labelfname=new JLabel("Father's Name :");
        labelfname.setFont(new Font("Raleway",Font.BOLD,20));
        labelfname.setBounds(100,240,200,30);
        add(labelfname);

        textFnm=new JTextField();
        textFnm.setFont(new Font("Raleway",Font.BOLD,14));
        textFnm.setBounds(300,240,400,30);
        add(textFnm);

        JLabel DOB=new JLabel("Date of Birth :");
        DOB.setFont(new Font("Raleway",Font.BOLD,20));
        DOB.setBounds(100,340,200,30);
        add(DOB);
        dateChooser=new JDateChooser();
        dateChooser.setForeground(new Color(105,105,105));
        dateChooser.setBounds(300,340,400,30);
        add(dateChooser);

        JLabel Gen=new JLabel("Gender :");
        Gen.setFont(new Font("Raleway",Font.BOLD,20));
        Gen.setBounds(100,290,200,30);
        add(Gen);
        r1=new JRadioButton("Male");
        r1.setFont(new Font("Raleway",Font.BOLD,14));
        r1.setBackground(new Color(238,255,153));
        r1.setBounds(300,290,60,30);
        add(r1);
        r2=new JRadioButton("Female");
        r2.setFont(new Font("Raleway",Font.BOLD,14));
        r2.setBackground(new Color(238,255,153));
        r2.setBounds(450,290,90,30);
        add(r2);

        ButtonGroup buttonGroup=new ButtonGroup();
        buttonGroup.add(r1);
        buttonGroup.add(r2);

        JLabel lbemail=new JLabel("Email ID :");
        lbemail.setFont(new Font("Raleway",Font.BOLD,20));
        lbemail.setBounds(100,390,200,30);
        add(lbemail);
        textEmail=new JTextField();
        textEmail.setFont(new Font("Raleway",Font.BOLD,14));
        textEmail.setBounds(300,390,400,30);
        add(textEmail);

        JLabel lbema=new JLabel("Marital Status :");
        lbema.setFont(new Font("Raleway",Font.BOLD,20));
        lbema.setBounds(100,440,200,30);
        add(lbema);

        m1=new JRadioButton("Married");
        m1.setFont(new Font("Raleway",Font.BOLD,14));
        m1.setBackground(new Color(238,255,153));
        m1.setBounds(300,440,100,30);
        add(m1);
        m2=new JRadioButton("Unmarried");
        m2.setFont(new Font("Raleway",Font.BOLD,14));
        m2.setBackground(new Color(238,255,153));
        m2.setBounds(450,440,100,30);
        add(m2);
        m3=new JRadioButton("Others");
        m3.setFont(new Font("Raleway",Font.BOLD,14));
        m3.setBackground(new Color(238,255,153));
        m3.setBounds(600,440,100,30);
        add(m3);

        ButtonGroup buttonGroup1=new ButtonGroup();
        buttonGroup1.add(m1);
        buttonGroup1.add(m2);
        buttonGroup1.add(m3);

        JLabel lbadd=new JLabel("Address :");
        lbadd.setFont(new Font("Raleway",Font.BOLD,20));
        lbadd.setBounds(100,490,200,30);
        add(lbadd);
        textadd=new JTextField();
        textadd.setFont(new Font("Raleway",Font.BOLD,14));
        textadd.setBounds(300,490,400,30);
        add(textadd);

        JLabel lbCity=new JLabel("City :");
        lbCity.setFont(new Font("Raleway",Font.BOLD,20));
        lbCity.setBounds(100,540,200,30);
        add(lbCity);
        textCity=new JTextField();
        textCity.setFont(new Font("Raleway",Font.BOLD,14));
        textCity.setBounds(300,540,400,30);
        add(textCity);

        JLabel lbpin=new JLabel("Pincode :");
        lbpin.setFont(new Font("Raleway",Font.BOLD,20));
        lbpin.setBounds(100,590,200,30);
        add(lbpin);
        textpin=new JTextField();
        textpin.setFont(new Font("Raleway",Font.BOLD,14));
        textpin.setBounds(300,590,400,30);
        add(textpin);

        JLabel lbst=new JLabel("State :");
        lbst.setFont(new Font("Raleway",Font.BOLD,20));
        lbst.setBounds(100,640,200,30);
        add(lbst);
        textst=new JTextField();
        textst.setFont(new Font("Raleway",Font.BOLD,14));
        textst.setBounds(300,640,400,30);
        add(textst);

        //NEXT button to load next page....
        next=new JButton("Next");
        next.setFont(new Font("Raleway",Font.BOLD,14));
        next.setBackground(Color.cyan);
        next.setForeground(Color.BLACK);
        next.setBounds(620,710,80,30);
        next.addActionListener(this);
        add(next);


        getContentPane().setBackground(new Color(238,255,153));
        setLayout(null);
        setSize(850,800);
        setLocation(360,40);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String formn = first;
        String name = textName.getText();
        String fname = textFnm.getText();
        String dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
        String gender = null;
        if (r1.isSelected()) {
            gender = "Male";
        } else if (r2.isSelected()) {
            gender = "Female";
        }
        String email = textEmail.getText();
        String marital = null;
        if (m1.isSelected()) {
            marital = "Married";
        } else if (m2.isSelected()) {
            marital = "Unmarried";
        } else if (m3.isSelected()) {
            marital = "Others";
        }
        String address = textadd.getText();
        String city = textCity.getText();
        String pincode = textpin.getText();
        String state = textst.getText();

        try {
            if (textName.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Fill all the fields");
            } else {
                Conn con1 = new Conn();
                String q = "insert into Signup values('" +formn+ "','" +name+"','" +fname+"','" +dob+"','" +gender+"','" +email+"','" +marital+"','" +address+"','" +city+"','" +pincode+"','" +state+"')";
            con1.statement.executeUpdate(q);
            new signup2(formn);
            setVisible(false);
            }
        } catch (Exception E) {
            E.printStackTrace();
        }

    }
    public static void main(String[] args) {
        new Signup();

    }
}