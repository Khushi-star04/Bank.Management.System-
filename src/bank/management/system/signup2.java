package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class signup2 extends JFrame implements ActionListener {
    JComboBox comboBox,comboBox2,comboBox3,comboBox4,comboBox5,comboBox6,comboBox7;
    JTextField textpan,textadr;
    JRadioButton r1,r2,e1,e2;
    JButton next;
    String formno;

    class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            int w = getWidth();
            int h = getHeight();

            // Example: Gradient 1 from your image
            Color topColor = Color.decode("#F8A39B");
            Color bottomColor = Color.decode("#FFC120");

            GradientPaint gp = new GradientPaint(0, 0, topColor, 0, h, bottomColor);
            g2d.setPaint(gp);
            g2d.fillRect(0, 0, w, h);
        }
    }

    signup2(String formno) {
        super("APPLICATION FORM NO.");

        setContentPane(new GradientPanel());

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/account.png"));
        Image i2=i1.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(140,5,100,100);
        add(image);
        this.formno = formno;

        ImageIcon ii1=new ImageIcon(ClassLoader.getSystemResource("icons/form.png"));
        Image ii2=ii1.getImage().getScaledInstance(60,40, Image.SCALE_DEFAULT);
        ImageIcon ii3=new ImageIcon(ii2);
        JLabel iimage=new JLabel(ii3);
        iimage.setBounds(600,1,100,80);
        add(iimage);

        JLabel l1=new JLabel("Page 2:-");
        l1.setFont(new Font("Raleway",Font.BOLD,22));
        l1.setBounds(300,30,600,40);
        add(l1);

        JLabel l2=new JLabel("Additional Details");
        l2.setFont(new Font("Raleway",Font.BOLD,22));
        l2.setBounds(300,60,600,40);
        add(l2);

        //Labelling form fields......
        JLabel l3=new JLabel("Religion:");
        l3.setFont(new Font("Raleway",Font.BOLD,18));
        l3.setBounds(100,120,100,30);
        add(l3);
        String[] rel ={"Hindu","Muslim","Sikh","Christian","Other"};
        comboBox=new JComboBox<>(rel);
        comboBox.setBackground(new Color(255,225,77));
        comboBox.setBounds(350,120,320,30);
        add(comboBox);

        JLabel l4=new JLabel("Category:");
        l4.setFont(new Font("Raleway",Font.BOLD,18));
        l4.setBounds(100,170,100,30);
        add(l4);
        String[] cat ={"General","OBC","SC","ST","Other"};
        comboBox2=new JComboBox<>(cat);
        comboBox2.setBackground(new Color(255,225,77));
        comboBox2.setBounds(350,170,320,30);
        add(comboBox2);

        JLabel l5=new JLabel("Income:");
        l5.setFont(new Font("Raleway",Font.BOLD,18));
        l5.setBounds(100,220,100,30);
        add(l5);
        String[] income ={"Null","<1,50,000","<2,50,000","Upto 10,00,000","Above 10,00,000"};
        comboBox3=new JComboBox<>(income);
        comboBox3.setBackground(new Color(255,225,77));
        comboBox3.setBounds(350,220,320,30);
        add(comboBox3);

        JLabel l6=new JLabel("Education:");
        l6.setFont(new Font("Raleway",Font.BOLD,18));
        l6.setBounds(100,270,150,30);
        add(l6);

        String[] edu ={"Graduate","Non-Graduate","Post-Graduate","Doctorate","Others Profession"};
        comboBox4=new JComboBox<>(edu);
        comboBox4.setBackground(new Color(255,225,77));
        comboBox4.setBounds(350,270,320,30);
        add(comboBox4);

        JLabel l7=new JLabel("Occupation:");
        l7.setFont(new Font("Raleway",Font.BOLD,18));
        l7.setBounds(100,340,150,30);
        add(l7);

        String[] ocup ={"Salaried","Self-Employee","Business","Retired","Other"};
        comboBox5=new JComboBox<>(ocup);
        comboBox5.setBackground(new Color(255,225,77));
        comboBox5.setBounds(350,340,320,30);
        add(comboBox5);


        JLabel l8=new JLabel("PAN Number:");
        l8.setFont(new Font("Raleway",Font.BOLD,18));
        l8.setBounds(100,390,150,30);
        add(l8);

        textpan=new JTextField();
        textpan.setFont(new Font("Raleway",Font.BOLD,18));
        textpan.setBounds(350,390,320,30);
        add(textpan);


        JLabel l9=new JLabel("Aadhar Number:");
        l9.setFont(new Font("Raleway",Font.BOLD,18));
        l9.setBounds(100,440,180,30);
        add(l9);

        textadr=new JTextField();
        textadr.setFont(new Font("Raleway",Font.BOLD,18));
        textadr.setBounds(350,440,320,30);
        add(textadr);


        JLabel l10=new JLabel("Senior Citizen");
        l10.setFont(new Font("Raleway",Font.BOLD,18));
        l10.setBounds(100,490,180,30);
        add(l10);

        r1=new JRadioButton("Yes");
        r1.setFont(new Font("Raleway",Font.BOLD,14));
        r1.setBackground(new Color(179,255,217));
        r1.setBounds(350,490,100,30);
        add(r1);

        r2=new JRadioButton("No");
        r2.setFont(new Font("Raleway",Font.BOLD,14));
        r2.setBackground(new Color(179,255,217));
        r2.setBounds(460,490,100,30);
        add(r2);


        ButtonGroup buttonGroup1=new ButtonGroup();
        buttonGroup1.add(r1);
        buttonGroup1.add(r2);

        JLabel l11=new JLabel("Existing Account");
        l11.setFont(new Font("Raleway",Font.BOLD,18));
        l11.setBounds(100,540,180,30);
        add(l11);

        e1=new JRadioButton("Yes");
        e1.setFont(new Font("Raleway",Font.BOLD,14));
        e1.setBackground(new Color(179,255,217));
        e1.setBounds(350,540,100,30);
        add(e1);

        e2=new JRadioButton("No");
        e2.setFont(new Font("Raleway",Font.BOLD,14));
        e2.setBackground(new Color(179,255,217));
        e2.setBounds(460,540,100,30);
        add(e2);

        ButtonGroup buttonGroup2=new ButtonGroup();
        buttonGroup2.add(e1);
        buttonGroup2.add(e2);

        JLabel l12=new JLabel("Form No :");
        l12.setFont(new Font("Raleway",Font.BOLD,14));
        l12.setBounds(690,18,100,30);
        add(l12);


        JLabel l13=new JLabel(formno);
        l13.setFont(new Font("Raleway",Font.BOLD,14));
        l13.setBounds(760,18,60,30);
        add(l13);


        next=new JButton("Next");
        next.setFont(new Font("Raleway",Font.BOLD,14));
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setBounds(570,640,100,30);
        next.addActionListener(this);
        add(next);


        setLayout(null);
        setSize(850,750);
        setLocation(450,80);
        getContentPane().setBackground(new Color(179,255,217));
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String rel=(String)comboBox.getSelectedItem();
        String cat=(String)comboBox2.getSelectedItem();
        String in=(String)comboBox3.getSelectedItem();
        String edu=(String)comboBox4.getSelectedItem();
        String occ=(String)comboBox5.getSelectedItem();
        String pan=textpan.getText();
        String adhar=textadr.getText();
        String scitizen=" ";
        if(r1.isSelected()) {
            scitizen="Yes";
        }else if(r2.isSelected()) {
            scitizen="No";
        }
        String eaccount=" ";
        if(e1.isSelected()) {
            eaccount="Yes";
        }else if(e2.isSelected()) {
            eaccount="No";
        }

        try{
            if(textpan.getText().isEmpty() || textadr.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null,"Fill all the fields");
            }else {
                Conn c1=new Conn();
                String q="insert into Signuptwo values('"+formno+"', '"+rel+"', '"+cat+"', '"+in+"', '"+edu+"', '"+occ+"', '"+pan+"', '"+adhar+"', '"+scitizen+"', '"+eaccount+"')";
                c1.statement.executeUpdate(q);
                new Signup3(formno);
                setVisible(false);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }


    }

    public static void main(String[] args) {
       new signup2("");
    }
}
