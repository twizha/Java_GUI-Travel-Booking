import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionEvent;


public class wanderlustaccount1 extends JFrame implements ActionListener {
    static ImageIcon icon1 = new ImageIcon("C:/Users/Client/OneDrive/Documents/wanderlust icon.png");
    static JFrame wanderlust = new JFrame("Wanderlust Inc. ");
    static JMenuBar menubar = new JMenuBar();
    static JMenu x = new JMenu("ACCOUNT");
    static JMenu y = new JMenu("DESTINATIONS");
    static JMenuItem menuitem2 = new JMenuItem("Log Out");
    static JMenuItem country1 = new JMenuItem("Greece");
    static JMenuItem country2 = new JMenuItem("Spain");
    static JMenuItem country3 = new JMenuItem("Switzerland");
    static JMenuItem country4 = new JMenuItem("France");
    static JMenuItem country5 = new JMenuItem("Italy");
    static JMenuItem country6 = new JMenuItem("Iceland");
    static JMenuItem country7 = new JMenuItem("China");
    static JMenuItem country8 = new JMenuItem("Thailand");
    static JMenuItem country9 = new JMenuItem("South Korea");
    static JMenuItem country10 = new JMenuItem("Japan");
    static JMenuItem country11 = new JMenuItem("Singapore");
    static JMenuItem country12 = new JMenuItem("Philippines");
    static Font fotn = new Font ("Bookman Old Style", Font.PLAIN,14);
    static Font fotn1 = new Font ("Bookman Old Style", Font.BOLD,14);
    static Font font = new Font("Bookman Old Style", Font.PLAIN, 18);
    static Font font2 = new Font("Bookman Old Style", Font.BOLD, 24);
    static Font font3 = new Font("Bookman Old Style", Font.BOLD, 14);
    static Font font4 = new Font("Bookman Old Style", Font.BOLD, 26);
    static JLabel europe = new JLabel ("EUROPE");
    static JLabel asia = new JLabel ("ASIA");
    static JLabel adv = new JLabel ("YOUR ADVENTURE BEGINS HERE");
    static JLabel wanna = new JLabel ("Want to see what's popular? Tour the spotlight!");
    static JButton Destinations1 = new JButton("WANDERLUST SPOTLIGHT");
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

    public wanderlustaccount1() {
        wanderlust.setIconImage(icon1.getImage());
        wanderlust.setBackground(Color.decode("#E1E5F1"));
        wanderlust.setContentPane(new JLabel(new ImageIcon("C:/Users/Client/OneDrive/Documents/hmm.jpg")));
        wanderlust.pack();
        wanderlust.setLayout(null);
        wanderlust.setSize(1000, 600);
        wanderlust.setLocation(300, 100);
        wanderlust.setVisible(true);
        wanderlust.setJMenuBar(menubar);
        //
        menuitem2.setFont(fotn);
        country1.setFont(fotn);
        country2.setFont(fotn);
        country3.setFont(fotn);
        country4.setFont(fotn);
        country5.setFont(fotn);
        country6.setFont(fotn);
        country7.setFont(fotn);
        country8.setFont(fotn);
        country9.setFont(fotn);
        country10.setFont(fotn);
        country11.setFont(fotn);
        country12.setFont(fotn);
        x.setFont(fotn1);
        y.setFont(fotn1);
        //
        x.add(menuitem2);
        y.add(country1);
        y.add(country2);
        y.add(country3);
        y.add(country4);
        y.add(country5);
        y.add(country6);
        y.add(country7);
        y.add(country8);
        y.add(country9);
        y.add(country10);
        y.add(country11);
        y.add(country12);
        //
        menuitem2.setForeground(Color.decode("#474D8C"));
        country1.setForeground(Color.decode("#474D8C"));
        country2.setForeground(Color.decode("#474D8C"));
        country3.setForeground(Color.decode("#474D8C"));
        country4.setForeground(Color.decode("#474D8C"));
        country5.setForeground(Color.decode("#474D8C"));
        country6.setForeground(Color.decode("#474D8C"));
        country7.setForeground(Color.decode("#474D8C"));
        country8.setForeground(Color.decode("#474D8C"));
        country9.setForeground(Color.decode("#474D8C"));
        country10.setForeground(Color.decode("#474D8C"));
        country11.setForeground(Color.decode("#474D8C"));
        country12.setForeground(Color.decode("#474D8C"));
        y.setForeground(Color.decode("#474D8C"));
        x.setForeground(Color.decode("#474D8C"));
        menubar.setBackground(Color.decode("#E1E5F1"));
        menubar.setBorderPainted(false);
        //
        menuitem2.addActionListener(this);
        country1.addActionListener(this);
        country2.addActionListener(this);
        country3.addActionListener(this);
        country4.addActionListener(this);
        country5.addActionListener(this);
        country6.addActionListener(this);
        country7.addActionListener(this);
        country8.addActionListener(this);
        country9.addActionListener(this);
        country10.addActionListener(this);
        country11.addActionListener(this);
        country12.addActionListener(this);
        //
        menubar.add(x);
        menubar.add(y);
        menubar.setBounds(0,0,1000,0);
        //
        europe.setBounds(170, 380, 300, 30);
        europe.setForeground(Color.white);
        europe.setFont(font2);
        //
        asia.setBounds(720, 380, 300, 30);
        asia.setForeground(Color.white);
        asia.setFont(font2);
        //
        adv.setBounds(250, 150, 500, 30);
        adv.setForeground(Color.white);
        adv.setFont(font4);
        //
        wanna.setBounds(270, 180, 600, 30);
        wanna.setForeground(Color.white);
        wanna.setFont(font);
        //
        Destinations1.setOpaque(true);
        Destinations1.setContentAreaFilled(false);
        Destinations1.setForeground(Color.decode("#F3BE4A"));
        Destinations1.addActionListener(this);
        Destinations1.setFont(font2);
        Destinations1.setBorderPainted(false);
        Destinations1.setBounds(180, 225, 600, 30);
        //
        greece.setOpaque(true);
        greece.setContentAreaFilled(false);
        greece.setForeground(Color.decode("#474D8C"));
        greece.addActionListener(this);
        greece.setFont(font3);
        greece.setBorderPainted(false);
        greece.setBounds(40, 455, 100, 30);
        //
        spain.setOpaque(true);
        spain.setContentAreaFilled(false);
        spain.setForeground(Color.decode("#474D8C"));
        spain.addActionListener(this);
        spain.setFont(font3);
        spain.setBorderPainted(false);
        spain.setBounds(31, 475, 100, 30);
        //
        switzerland.setOpaque(true);
        switzerland.setContentAreaFilled(false);
        switzerland.setForeground(Color.decode("#474D8C"));
        switzerland.addActionListener(this);
        switzerland.setFont(font3);
        switzerland.setBorderPainted(false);
        switzerland.setBounds(39, 495, 150, 30);
        //
        france.setOpaque(true);
        france.setContentAreaFilled(false);
        france.setForeground(Color.decode("#474D8C"));
        france.addActionListener(this);
        france.setFont(font3);
        france.setBorderPainted(false);
        france.setBounds(207, 455, 100, 30);
        //
        italy.setOpaque(true);
        italy.setContentAreaFilled(false);
        italy.setForeground(Color.decode("#474D8C"));
        italy.addActionListener(this);
        italy.setFont(font3);
        italy.setBorderPainted(false);
        italy.setBounds(200, 475, 100, 30);
        //
        iceland.setOpaque(true);
        iceland.setContentAreaFilled(false);
        iceland.setForeground(Color.decode("#474D8C"));
        iceland.addActionListener(this);
        iceland.setFont(font3);
        iceland.setBorderPainted(false);
        iceland.setBounds(172, 495, 180, 30);
        //
        ph.setOpaque(true);
        ph.setContentAreaFilled(false);
        ph.setForeground(Color.decode("#474D8C"));
        ph.addActionListener(this);
        ph.setFont(font3);
        ph.setBorderPainted(false);
        ph.setBounds(720, 495, 180, 30);
        //
        china.setOpaque(true);
        china.setContentAreaFilled(false);
        china.setForeground(Color.decode("#474D8C"));
        china.addActionListener(this);
        china.setFont(font3);
        china.setBorderPainted(false);
        china.setBounds(518, 455, 180, 30);
        //
        sokor.setOpaque(true);
        sokor.setContentAreaFilled(false);
        sokor.setForeground(Color.decode("#474D8C"));
        sokor.addActionListener(this);
        sokor.setFont(font3);
        sokor.setBorderPainted(false);
        sokor.setBounds(550, 495, 180, 30);
        //
        japan.setOpaque(true);
        japan.setContentAreaFilled(false);
        japan.setForeground(Color.decode("#474D8C"));
        japan.addActionListener(this);
        japan.setFont(font3);
        japan.setBorderPainted(false);
        japan.setBounds(697, 455, 180, 30);
        //
        thai.setOpaque(true);
        thai.setContentAreaFilled(false);
        thai.setForeground(Color.decode("#474D8C"));
        thai.addActionListener(this);
        thai.setFont(font3);
        thai.setBorderPainted(false);
        thai.setBounds(533, 475, 180, 30);
        //
        sing.setOpaque(true);
        sing.setContentAreaFilled(false);
        sing.setForeground(Color.decode("#474D8C"));
        sing.addActionListener(this);
        sing.setFont(font3);
        sing.setBorderPainted(false);
        sing.setBounds(717, 475, 180, 30);
        //
        wanderlust.add(adv);
        wanderlust.add(wanna);
        wanderlust.add(Destinations1);
        wanderlust.add(europe);
        wanderlust.add(asia);
        wanderlust.add(greece);
        wanderlust.add(spain);
        wanderlust.add(switzerland);
        wanderlust.add(france);
        wanderlust.add(italy);
        wanderlust.add(iceland);
        wanderlust.add(ph);
        wanderlust.add(china);
        wanderlust.add(thai);
        wanderlust.add(sokor);
        wanderlust.add(japan);
        wanderlust.add(sing);
    }
    public void actionPerformed(ActionEvent e){
        if (e.getSource()==menuitem2){
            wanderlust.setVisible(false);
            JOptionPane.showMessageDialog(null, "Succesfully Logged Out. Thank You!", "Wanderlust Inc.", JOptionPane.INFORMATION_MESSAGE);
            System.exit(0);
        }
        if(e.getSource()==Destinations1){
            wanderlust.setVisible(false);
            new wanderlustSpotlight();
        }
        if(e.getSource()==country1) {
            wanderlust.setVisible(false);
            new greece1();
        }
        if(e.getSource()==greece){
            wanderlust.setVisible(false);
            new greece1();
        }
        if(e.getSource()==spain){
            wanderlust.setVisible(false);
            new spain1();
        }
        if(e.getSource()==country2){
            wanderlust.setVisible(false);
            new spain1();
        }
        if(e.getSource()==switzerland){
            wanderlust.setVisible(false);
            new switzerland1();
        }
        if(e.getSource()==country3){
            wanderlust.setVisible(false);
            new switzerland1();
        }
        if(e.getSource()==france){
            wanderlust.setVisible(false);
            new france1();
        }
        if(e.getSource()==country4){
            wanderlust.setVisible(false);
            new france1();
        }
        if(e.getSource()==italy){
            wanderlust.setVisible(false);
            new italy1();
        }
        if(e.getSource()==country5){
            wanderlust.setVisible(false);
            new italy1();
        }
        if(e.getSource()==iceland){
            wanderlust.setVisible(false);
            new iceland1();
        }
        if(e.getSource()==country6){
            wanderlust.setVisible(false);
            new iceland1();
        }
        if(e.getSource()==china){
            wanderlust.setVisible(false);
            new china1();
        }
        if(e.getSource()==country7){
            wanderlust.setVisible(false);
            new china1();
        }
        if(e.getSource()==thai){
            wanderlust.setVisible(false);
            new thailand1();
        }
        if(e.getSource()==country8){
            wanderlust.setVisible(false);
            new thailand1();
        }
        if(e.getSource()==sokor){
            wanderlust.setVisible(false);
            new sokor1();
        }
        if(e.getSource()==country9){
            wanderlust.setVisible(false);
            new sokor1();
        }
        if(e.getSource()==japan){
            wanderlust.setVisible(false);
            new japan1();
        }
        if(e.getSource()==country10){
            wanderlust.setVisible(false);
            new japan1();
        }
        if(e.getSource()==ph){
            wanderlust.setVisible(false);
            new philippines1();
        }
        if(e.getSource()==country12){
            wanderlust.setVisible(false);
            new philippines1();
        }
        if(e.getSource()==sing){
            wanderlust.setVisible(false);
            new singapore1();
        }
        if(e.getSource()==country11){
            wanderlust.setVisible(false);
            new singapore1();
        }
    }
}