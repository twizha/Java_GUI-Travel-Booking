import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionEvent;
public class switzerland1 extends JFrame implements ActionListener {
    static ImageIcon icon1 = new ImageIcon("C:/Users/Client/OneDrive/Documents/wanderlust icon.png");
    static JLabel lindt = new JLabel ("Lindt, Kilchberg, Switzerland");
    static JLabel stmoritz = new JLabel ("St. Moritz, Switzerland");
    static JLabel zermatt = new JLabel ("Zermatt, Switzerland");
    static JButton back = new JButton(" <- Back");
    static JLabel perperson1 = new JLabel ("Price per Person");
    static JLabel perperson2 = new JLabel ("Price per Person");
    static JLabel perperson3 = new JLabel ("Price per Person");
    static JLabel price1 = new JLabel ("$ 2500");
    static JLabel price2 = new JLabel ("$ 3000");
    static JLabel price3 = new JLabel ("$ 3000");
    static JLabel tourlength1 = new JLabel ("Tour Length");
    static JLabel tourlength2 = new JLabel ("Tour Length");
    static JLabel tourlength3 = new JLabel ("Tour Length");
    static JLabel priceperday1 = new JLabel ("Price per Day");
    static JLabel priceperday2 = new JLabel ("Price per Day");
    static JLabel priceperday3 = new JLabel ("Price per Day");
    static JLabel day1 = new JLabel ("2 days");
    static JLabel day2 = new JLabel ("3 days");
    static JLabel day3 = new JLabel ("3 days");
    static JLabel agerange1 = new JLabel ("Age Range");
    static JLabel agerange2 = new JLabel ("Age Range");
    static JLabel agerange3 = new JLabel ("Age Range");
    static JLabel operated1 = new JLabel ("Operated in");
    static JLabel operated2 = new JLabel ("Operated in");
    static JLabel operated3 = new JLabel ("Operated in");
    static JLabel language1 = new JLabel ("English, Swiss-German");
    static JLabel language2 = new JLabel ("English, Swiss-German");
    static JLabel language3 = new JLabel ("English, Swiss-German");
    static JLabel age1 = new JLabel ("8 to 70 years old");
    static JLabel age2 = new JLabel ("12 to 70 years old");
    static JLabel age3 = new JLabel ("12 to 70 years old");
    static JLabel travel1 = new JLabel ("Travel Style");
    static JLabel travel2 = new JLabel ("Travel Style");
    static JLabel travel3 = new JLabel ("Travel Style");
    static JLabel style1 = new JLabel ("Group, Fully Guided");
    static JLabel style2 = new JLabel ("Group, Fully Guided");
    static JLabel style3 = new JLabel ("Group, Fully Guided");
    static JLabel perday1 = new JLabel ("$ 1250");
    static JLabel perday2 = new JLabel ("$ 1000");
    static JLabel perday3 = new JLabel ("$ 1000");
    static Font font = new Font("Bookman Old Style", Font.BOLD, 14);
    static Font font1 = new Font("Bookman Old Style", Font.PLAIN, 14);
    static Font font11 = new Font("Bookman Old Style", Font.BOLD, 18);
    static Font font2 = new Font("Bookman Old Style", Font.BOLD, 26);
    static Font font3 = new Font("Bookman Old Style", Font.BOLD, 30);
    static JButton booknow1 = new JButton("BOOK NOW");
    static JFrame wanderlust = new JFrame("Wanderlust Inc.");
    public switzerland1(){
        wanderlust.setIconImage(icon1.getImage());
        wanderlust.setBackground(Color.decode("#E1E5F1"));
        wanderlust.setContentPane(new JLabel(new ImageIcon("C:/Users/Client/OneDrive/Documents/bookingforswitzerland.png")));
        wanderlust.pack();
        wanderlust.setLayout(null);
        wanderlust.setSize(1160, 650);
        wanderlust.setLocation(250, 100);
        wanderlust.setVisible(true);
        //
        back.setFont(font11);
        booknow1.setFont(font11);
        lindt.setFont(font2);
        stmoritz.setFont(font2);
        zermatt.setFont(font2);
        price1.setFont(font3);
        price2.setFont(font3);
        price3.setFont(font3);
        age1.setFont(font1);
        age2.setFont(font1);
        age3.setFont(font1);
        perday1.setFont(font1);
        perday2.setFont(font1);
        perday3.setFont(font1);
        style1.setFont(font1);
        style2.setFont(font1);
        style3.setFont(font1);
        language1.setFont(font1);
        language2.setFont(font1);
        language3.setFont(font1);
        day1.setFont(font1);
        day2.setFont(font1);
        day3.setFont(font1);
        perperson1.setFont(font1);
        perperson2.setFont(font1);
        perperson3.setFont(font1);
        perday1.setFont(font1);
        perday1.setFont(font1);
        perday1.setFont(font1);
        agerange1.setFont(font);
        agerange2.setFont(font);
        agerange3.setFont(font);
        travel1.setFont(font);
        travel2.setFont(font);
        travel3.setFont(font);
        operated1.setFont(font);
        operated2.setFont(font);
        operated3.setFont(font);
        tourlength1.setFont(font);
        tourlength2.setFont(font);
        tourlength3.setFont(font);
        priceperday1.setFont(font);
        priceperday2.setFont(font);
        priceperday3.setFont(font);
        //
        back.setBounds(0,0,130,50);
        back.setContentAreaFilled(false);
        back.setBorderPainted(false);
        back.setForeground(Color.decode("#474D8C"));
        back.addActionListener(this);
        back.setOpaque(false);
        //
        booknow1.addActionListener(this);
        booknow1.setBackground(Color.decode("#4A508D"));
        booknow1.setBounds(1000,0,150,50);
        booknow1.setForeground(Color.white);
        booknow1.setBorderPainted(false);
        //
        agerange1.setBounds(335,195,200,30);
        travel1.setBounds(335, 215, 200,30);
        operated1.setBounds(335,235,200,30);
        age1.setBounds(505,195,200,30);
        style1.setBounds(505,215,200,30);
        language1.setBounds(505,235,200,30);
        tourlength1.setBounds(765, 145, 200,30);
        day1.setBounds(765,165,200,30);
        priceperday1.setBounds(765,205,200,30);
        perday1.setBounds(765,225,200,30);
        //
        agerange2.setBounds(335,345,200,30);
        travel2.setBounds(335, 365, 200,30);
        operated2.setBounds(335,385,200,30);
        age2.setBounds(505,345,200,30);
        style2.setBounds(505,365,200,30);
        language2.setBounds(505,385,200,30);
        tourlength2.setBounds(765, 295, 200,30);
        day2.setBounds(765,315,200,30);
        priceperday2.setBounds(765,355,200,30);
        perday2.setBounds(765,375,200,30);
        //
        agerange3.setBounds(335,500,200,30);
        travel3.setBounds(335, 520, 200,30);
        operated3.setBounds(335,540,200,30);
        age3.setBounds(505,500,200,30);
        style3.setBounds(505,520,200,30);
        language3.setBounds(505,540,200,30);
        tourlength3.setBounds(765, 450, 200,30);
        day3.setBounds(765,470,200,30);
        priceperday3.setBounds(765,510,200,30);
        perday3.setBounds(765,530,200,30);
        //
        lindt.setBounds(335,135,400,30);
        stmoritz.setBounds(335,285,500,30);
        zermatt.setBounds(335,440,300,30);
        //
        price1.setBounds(950,190,300,30);
        price2.setBounds(950,330,300,30);
        price3.setBounds(950,470,300,30);
        //
        perperson1.setBounds(950,160,300,30);
        perperson2.setBounds(950,300,300,30);
        perperson3.setBounds(950,440,300,30);
        //
        wanderlust.add(booknow1);
        wanderlust.add(priceperday1);
        wanderlust.add(priceperday2);
        wanderlust.add(priceperday3);
        wanderlust.add(perday1);
        wanderlust.add(perday2);
        wanderlust.add(perday3);
        wanderlust.add(tourlength1);
        wanderlust.add(tourlength2);
        wanderlust.add(tourlength3);
        wanderlust.add(day1);
        wanderlust.add(day2);
        wanderlust.add(day3);
        wanderlust.add(age1);
        wanderlust.add(age2);
        wanderlust.add(age3);
        wanderlust.add(style1);
        wanderlust.add(style2);
        wanderlust.add(style3);
        wanderlust.add(operated1);
        wanderlust.add(operated2);
        wanderlust.add(operated3);
        wanderlust.add(language1);
        wanderlust.add(language2);
        wanderlust.add(language3);
        wanderlust.add(agerange1);
        wanderlust.add(agerange2);
        wanderlust.add(agerange3);
        wanderlust.add(travel1);
        wanderlust.add(travel2);
        wanderlust.add(travel3);
        wanderlust.add(lindt);
        wanderlust.add(stmoritz);
        wanderlust.add(zermatt);
        wanderlust.add(price1);
        wanderlust.add(price2);
        wanderlust.add(price3);
        wanderlust.add(perperson1);
        wanderlust.add(perperson2);
        wanderlust.add(perperson3);
        wanderlust.add(back);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==back){
            wanderlust.setVisible(false);
            new wanderlustaccount1();
        }
        if(e.getSource()==booknow1){
            wanderlust.setVisible(false);
            new bookingforswitzerland();
        }
    }
}