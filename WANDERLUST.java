import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionEvent;
import java.lang.*;

public class WANDERLUST extends JFrame implements ActionListener {
    static ImageIcon icon1 = new ImageIcon ("C:/Users/Client/OneDrive/Documents/wanderlust icon.png");
    static JFrame wanderlust = new JFrame ("Wanderlust Inc. ");
    static JLabel welcome = new JLabel(new ImageIcon("C:/Users/Client/OneDrive/Documents/LABEL.png"));
    static JLabel icon3 = new JLabel(new ImageIcon("C:/Users/Client/OneDrive/Documents/wanderlust icon.png"));
    static Font font = new Font("Bookman Old Style", Font.BOLD, 18);
    static JButton registration = new JButton("REGISTER");
    static JButton login = new JButton("LOGIN");
    static JButton exit = new JButton("EXIT");
    public WANDERLUST(){
        wanderlust.setIconImage(icon1.getImage());
        wanderlust.setContentPane(new JLabel(new ImageIcon("C:/Users/Client/OneDrive/Documents/wanderlust bg.jpg")));
        wanderlust.pack();
        wanderlust.setBackground(Color.decode("#E1E5F1"));
        wanderlust.setLayout(null);
        wanderlust.setSize(1000,600);
        wanderlust.setLocation(250,100);
        wanderlust.setVisible(true);
        //
        registration.setBackground(Color.decode("#4A508D"));
        login.setBackground(Color.decode("#4A508D"));
        exit.setBackground(Color.decode("#2C2F4D"));
        //
        registration.addActionListener(this);
        login.addActionListener(this);
        exit.addActionListener(this);
        //
        //
        registration.setFont(font);
        login.setFont(font);
        exit.setFont(font);
        //
        registration.setForeground(Color.white);
        login.setForeground(Color.white);
        exit.setForeground(Color.white);
        //
        welcome.setBounds(460, 80, 500,400);
        icon3.setBounds(0, 10, 500, 500);
        registration.setBounds(550, 240, 300, 50);
        login.setBounds(550, 300, 300, 50);
        exit.setBounds(550, 360, 300, 50);
        //
        wanderlust.add(welcome);
        wanderlust.add(icon3);
        wanderlust.add(registration);
        wanderlust.add(login);
        wanderlust.add(exit);
    }
    public void actionPerformed(ActionEvent e){
        if (e.getSource()==registration){
            wanderlust.setVisible(false);
            new WANDERLUSTREGISTRATION();
        }
        if (e.getSource()==login){
            wanderlust.setVisible(false);
            new WANDERLUSTLOGIN();
        }
        if (e.getSource()==exit) {
            System.exit(0);
        }
    }
}
