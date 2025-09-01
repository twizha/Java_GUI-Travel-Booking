import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionEvent;
public class wanderlustSpotlight extends JFrame implements ActionListener {
    static ImageIcon icon1 = new ImageIcon("C:/Users/Client/OneDrive/Documents/wanderlust icon.png");
    static JLabel Destinations1 = new JLabel("WANDERLUST SPOTLIGHT");
    static Font font1 = new Font("Bookman Old Style", Font.BOLD, 18);
    static Font font2 = new Font("Bookman Old Style", Font.BOLD, 28);
    static Font fotn1 = new Font ("Bookman Old Style", Font.BOLD,14);
    static JMenuBar menubar = new JMenuBar();
    static JMenu x = new JMenu("ACCOUNT");
    static Font fotn = new Font ("Bookman Old Style", Font.PLAIN,14);
    static JMenuItem menuitem1 = new JMenuItem("Back to Wanderlust");
    static JMenuItem menuitem2 = new JMenuItem("Log Out");
    static JFrame wanderlust = new JFrame("Wanderlust Inc.");
    static JButton greece = new JButton("GREECE");
    static JButton spain = new JButton("SPAIN");
    static JButton switzerland = new JButton("SWITZERLAND");
    static JButton france = new JButton("FRANCE");
    static JButton italy = new JButton("ITALY");
    static JButton iceland = new JButton("ICELAND");
    static JButton sokor = new JButton("SOUTH KOREA");
    static JButton thai = new JButton("THAILAND");
    static JButton ph = new JButton("PHILIPPINES");
    static JButton china = new JButton("CHINA");
    static JButton japan = new JButton("JAPAN");
    static JButton sing = new JButton("SINGAPORE");
    static JButton santorini = new JButton(new ImageIcon("C:/Users/Client//OneDrive/Documents/santoriniii.png"));
    static JButton louvre = new JButton(new ImageIcon("C:/Users/Client/OneDrive/Documents/louvre.png"));
    static JButton alhambra = new JButton(new ImageIcon("C:/Users/Client/OneDrive/Documents/alhambra.png"));
    static JButton lindt = new JButton(new ImageIcon("C:/Users/Client/OneDrive/Documents/lindt.png"));
    static JButton trevi = new JButton(new ImageIcon("C:/Users/Client/OneDrive/Documents/trevi.png"));
    static JButton lagoon = new JButton(new ImageIcon("C:/Users/Client/OneDrive/Documents/blue.png"));
    static JButton sokor1 = new JButton(new ImageIcon("C:/Users/Client/OneDrive/Documents/sokor.png"));
    static JButton thai1 = new JButton(new ImageIcon("C:/Users/Client/OneDrive/Documents/thai.png"));
    static JButton boracay = new JButton(new ImageIcon("C:/Users/Client/OneDrive/Documents/boracay.png"));
    static JButton greatwall = new JButton(new ImageIcon("C:/Users/Client/OneDrive/Documents/china.png"));
    static JButton kyoto = new JButton(new ImageIcon("C:/Users/Client/OneDrive/Documents/japan.png"));
    static JButton sing1 = new JButton(new ImageIcon("C:/Users/Client/OneDrive/Documents/sing.png"));
    wanderlustSpotlight() {
        wanderlust.setContentPane(new JLabel(new ImageIcon("C:/Users/Client/OneDrive/Documents/spotlight.png")));
        wanderlust.setBackground(Color.decode("#E1E5F1"));
        wanderlust.setVisible(true);
        wanderlust.pack();
        wanderlust.setIconImage(icon1.getImage());
        wanderlust.setLayout(null);
        wanderlust.setSize(1160, 650);
        wanderlust.setLocation(200, 70);
        wanderlust.setJMenuBar(menubar);
        //
        menuitem1.setFont(fotn);
        menuitem2.setFont(fotn);
        x.setFont(fotn1);
        //
        x.add(menuitem1);
        x.add(menuitem2);
        //
        menuitem1.setForeground(Color.decode("#474D8C"));
        menuitem2.setForeground(Color.decode("#474D8C"));
        x.setForeground(Color.decode("#474D8C"));
        menubar.setBackground(Color.decode("#E1E5F1"));
        menubar.setBorderPainted(false);
        //
        menuitem1.addActionListener(this);
        menuitem2.addActionListener(this);
        //
        menubar.add(x);
        menubar.setBounds(0,0,1000,0);
        //
        santorini.addActionListener(this);
        lagoon.addActionListener(this);
        alhambra.addActionListener(this);
        louvre.addActionListener(this);
        lindt.addActionListener(this);
        trevi.addActionListener(this);
        sokor1.addActionListener(this);
        thai1.addActionListener(this);
        boracay.addActionListener(this);
        greatwall.addActionListener(this);
        kyoto.addActionListener(this);
        sing1.addActionListener(this);
        greece.addActionListener(this);
        spain.addActionListener(this);
        italy.addActionListener(this);
        france.addActionListener(this);
        switzerland.addActionListener(this);
        iceland.addActionListener(this);
        sokor.addActionListener(this);
        thai.addActionListener(this);
        ph.addActionListener(this);
        china.addActionListener(this);
        japan.addActionListener(this);
        sing.addActionListener(this);
        //
        Destinations1.setForeground(Color.decode("#F3BE4A"));
        Destinations1.setFont(font2);
        Destinations1.setBounds(381, 325, 600, 30);
        //
        greece.setBounds(25, 190, 200, 100);
        greece.setOpaque(true);
        greece.setContentAreaFilled(false);
        greece.setForeground(Color.white);
        greece.setFont(font1);
        greece.setBorderPainted(false);
        //
        iceland.setBounds(205, 190, 200, 100);
        iceland.setOpaque(true);
        iceland.setContentAreaFilled(false);
        iceland.setForeground(Color.white);
        iceland.setFont(font1);
        iceland.setBorderPainted(false);
        //
        spain.setBounds(385, 190, 200, 100);
        spain.setOpaque(true);
        spain.setContentAreaFilled(false);
        spain.setForeground(Color.white);
        spain.setFont(font1);
        spain.setBorderPainted(false);
        //
        france.setBounds(565, 190, 200, 100);
        france.setOpaque(true);
        france.setContentAreaFilled(false);
        france.setForeground(Color.white);
        france.setFont(font1);
        france.setBorderPainted(false);
        //
        italy.setBounds(925, 190, 200, 100);
        italy.setOpaque(true);
        italy.setContentAreaFilled(false);
        italy.setForeground(Color.white);
        italy.setFont(font1);
        italy.setBorderPainted(false);
        //
        switzerland.setBounds(745, 190, 200, 100);
        switzerland.setOpaque(true);
        switzerland.setContentAreaFilled(false);
        switzerland.setForeground(Color.white);
        switzerland.setFont(font1);
        switzerland.setBorderPainted(false);
        //
        sokor.setBounds(25, 400, 200, 100);
        sokor.setOpaque(true);
        sokor.setContentAreaFilled(false);
        sokor.setForeground(Color.white);
        sokor.setFont(font1);
        sokor.setBorderPainted(false);
        //
        thai.setBounds(205, 400, 200, 100);
        thai.setOpaque(true);
        thai.setContentAreaFilled(false);
        thai.setForeground(Color.white);
        thai.setFont(font1);
        thai.setBorderPainted(false);
        //
        ph.setBounds(385, 400, 200, 100);
        ph.setOpaque(true);
        ph.setContentAreaFilled(false);
        ph.setForeground(Color.white);
        ph.setFont(font1);
        ph.setBorderPainted(false);
        //
        china.setBounds(565, 400, 200, 100);
        china.setOpaque(true);
        china.setContentAreaFilled(false);
        china.setForeground(Color.white);
        china.setFont(font1);
        china.setBorderPainted(false);
        //
        japan.setBounds(745, 400, 200, 100);
        japan.setOpaque(true);
        japan.setContentAreaFilled(false);
        japan.setForeground(Color.white);
        japan.setFont(font1);
        japan.setBorderPainted(false);
        //
        sing.setBounds(925, 400, 200, 100);
        sing.setOpaque(true);
        sing.setContentAreaFilled(false);
        sing.setForeground(Color.white);
        sing.setFont(font1);
        sing.setBorderPainted(false);
        //
        santorini.setOpaque(false);
        lagoon.setOpaque(false);
        alhambra.setOpaque(false);
        louvre.setOpaque(false);
        lindt.setOpaque(false);
        trevi.setOpaque(false);
        sokor1.setOpaque(false);
        thai1.setOpaque(false);
        boracay.setOpaque(false);
        greatwall.setOpaque(false);
        kyoto.setOpaque(false);
        sing1.setOpaque(false);
        //
        santorini.setBounds(50, 160, 150, 150);
        lagoon.setBounds(230, 160, 150, 150);
        alhambra.setBounds(410, 160, 150, 150);
        louvre.setBounds(590, 160, 150, 150);
        lindt.setBounds(770, 160, 150, 150);
        trevi.setBounds(950, 160, 150, 150);
        sokor1.setBounds(50, 370, 150, 150);
        thai1.setBounds(230, 370, 150, 150);
        boracay.setBounds(410, 370, 150, 150);
        greatwall.setBounds(590, 370, 150, 150);
        kyoto.setBounds(770, 370, 150, 150);
        sing1.setBounds(950, 370, 150, 150);
        //
        wanderlust.add(greece);
        wanderlust.add(spain);
        wanderlust.add(italy);
        wanderlust.add(iceland);
        wanderlust.add(france);
        wanderlust.add(switzerland);
        wanderlust.add(sokor);
        wanderlust.add(thai);
        wanderlust.add(japan);
        wanderlust.add(sing);
        wanderlust.add(china);
        wanderlust.add(ph);
        wanderlust.add(Destinations1);
        wanderlust.add(santorini);
        wanderlust.add(lagoon);
        wanderlust.add(alhambra);
        wanderlust.add(louvre);
        wanderlust.add(lindt);
        wanderlust.add(trevi);
        wanderlust.add(sokor1);
        wanderlust.add(thai1);
        wanderlust.add(boracay);
        wanderlust.add(greatwall);
        wanderlust.add(kyoto);
        wanderlust.add(sing1);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==menuitem1){
            wanderlust.setVisible(false);
            new wanderlustaccount1();
        }
        if (e.getSource()==menuitem2){
            wanderlust.setVisible(false);
                JOptionPane.showMessageDialog(null, "Succesfully Logged Out. Thank You!", "Wanderlust Inc.", JOptionPane.INFORMATION_MESSAGE);
                System.exit(0);
        }
        if (e.getSource() == greece) {
            wanderlust.setVisible(false);
            new santorini1();
        }
        if (e.getSource() == santorini) {
            wanderlust.setVisible(false);
            new santorini1();
        }
        if (e.getSource() == iceland) {
            wanderlust.setVisible(false);
            new lagoon1();
        }
        if (e.getSource() == lagoon) {
            wanderlust.setVisible(false);
            new lagoon1();
        }
        if (e.getSource() == italy) {
            wanderlust.setVisible(false);
            new trevi1();
        }
        if (e.getSource() == trevi) {
            wanderlust.setVisible(false);
            new trevi1();
        }
        if (e.getSource() == louvre) {
            wanderlust.setVisible(false);
            new louvre1();
        }
        if (e.getSource() == france) {
            wanderlust.setVisible(false);
            new louvre1();
        }
        if (e.getSource() == spain) {
            wanderlust.setVisible(false);
            new alhambra1();
        }
        if (e.getSource() == alhambra) {
            wanderlust.setVisible(false);
            new alhambra1();
        }
        if (e.getSource() == switzerland) {
            wanderlust.setVisible(false);
            new lindt1();
        }
        if (e.getSource() == lindt) {
            wanderlust.setVisible(false);
            new lindt1();
        }
        if (e.getSource() == sokor) {
            wanderlust.setVisible(false);
            new changdeokgung1();
        }
        if (e.getSource() == sokor1) {
            wanderlust.setVisible(false);
            new changdeokgung1();
        }
        if (e.getSource() == sing) {
            wanderlust.setVisible(false);
            new studios1();
        }
        if (e.getSource() == sing1) {
            wanderlust.setVisible(false);
            new studios1();
        }
        if (e.getSource() == ph) {
            wanderlust.setVisible(false);
            new boracay1();
        }
        if (e.getSource() == boracay) {
            wanderlust.setVisible(false);
            new boracay1();
        }
        if (e.getSource() == japan) {
            wanderlust.setVisible(false);
            new kyoto1();
        }
        if (e.getSource() == kyoto) {
            wanderlust.setVisible(false);
            new kyoto1();
        }
        if (e.getSource() == thai) {
            wanderlust.setVisible(false);
            new thai1();
        }
        if (e.getSource() == thai1) {
            wanderlust.setVisible(false);
            new thai1();
        }
        if (e.getSource() == china) {
            wanderlust.setVisible(false);
            new wall1();
        }
        if (e.getSource() == greatwall) {
            wanderlust.setVisible(false);
            new wall1();
        }
    }
}
