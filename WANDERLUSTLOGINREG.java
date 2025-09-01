import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionEvent;
import java.awt.print.PrinterException;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
import java.lang.*;

public class WANDERLUSTLOGINREG extends JFrame implements ActionListener, KeyListener {
    static ImageIcon icon1 = new ImageIcon("C:/Users/Client/OneDrive/Documents/wanderlust icon.png");
    static JFrame wanderlust = new JFrame("Wanderlust Inc. ");
    static JLabel welcome = new JLabel(new ImageIcon("C:/Users/Client/OneDrive/Documents/LABEL.png"));
    static JLabel icon3 = new JLabel(new ImageIcon("C:/Users/Client/OneDrive/Documents/wanderlust icon.png"));
    static Font font = new Font("Bookman Old Style", Font.BOLD, 18);
    static JButton registration = new JButton("REGISTER");
    static JButton login = new JButton("LOGIN");
    static JButton exit = new JButton("EXIT");
    static JFrame wanderlustreg = new JFrame("Wanderlust Inc.");
    static JLabel rr = new JLabel("REGISTRATION");
    static Font f = new Font("Bookman Old Style", Font.BOLD, 26);
    static Font fr = new Font("Bookman Old Style", Font.BOLD, 18);
    static JLabel name = new JLabel("Name");
    static JTextField n = new JTextField(25);
    static JLabel email = new JLabel("Email");
    static JTextField em = new JTextField(25);
    static JLabel user = new JLabel("Username");
    static JTextField un = new JTextField(25);
    static JLabel pass = new JLabel("Password");
    static JPasswordField pw = new JPasswordField(25);
    static JButton sign = new JButton("REGISTER");
    static JFrame wanderlustlog = new JFrame("Wanderlust Inc.");
    static JLabel logpass = new JLabel("Password");
    static JLabel loguser = new JLabel("Username");
    static JTextField unlog = new JTextField(30);
    static JPasswordField pwlog = new JPasswordField(30);
    static JButton b = new JButton("LOGIN");
    static ImageIcon icon = new ImageIcon("C:/Users/Client/OneDrive/Documents/wanderlust icon.png");
    static JLabel logo = new JLabel(new ImageIcon("C:/Users/Client/OneDrive/Documents/wanderlust.png"));

    public WANDERLUSTLOGINREG() {
        wanderlust.setIconImage(icon1.getImage());
        wanderlust.setContentPane(new JLabel(new ImageIcon("C:/Users/Client/OneDrive/Documents/wanderlust bg.jpg")));
        wanderlust.pack();
        wanderlust.setBackground(Color.decode("#E1E5F1"));
        wanderlust.setLayout(null);
        wanderlust.setSize(1000, 600);
        wanderlust.setLocation(250, 100);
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
        welcome.setBounds(460, 80, 500, 400);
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

    void WANDERLUSTLOGIN() {
        wanderlustlog.setContentPane(new JLabel(new ImageIcon("C:/Users/Client/OneDrive/Documents/bgg.jpg")));
        wanderlustlog.pack();
        wanderlustlog.setLocation(450, 100);
        wanderlustlog.setBackground(Color.decode("#E1E5F1"));
        wanderlustlog.setSize(700, 600);
        wanderlustlog.setVisible(true);
        wanderlustlog.setLayout(null);
        wanderlustlog.setIconImage(icon.getImage());
        wanderlustlog.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        //
        b.setOpaque(true);
        b.setEnabled(false);
        b.setBackground(Color.decode("#4A508D"));
        b.setForeground(Color.white);
        //
        unlog.addKeyListener(this);
        pwlog.addKeyListener(this);
        b.addActionListener(this);
        //
        loguser.setForeground(Color.decode("#474D8C"));
        logpass.setForeground(Color.decode("#474D8C"));
        unlog.setForeground(Color.decode("#474D8C"));
        pwlog.setForeground(Color.decode("#474D8C"));
        //
        loguser.setFont(font);
        logpass.setFont(font);
        unlog.setFont(font);
        pwlog.setFont(font);
        b.setFont(font);
        //
        loguser.setBounds(200, 270, 300, 30);
        unlog.setBounds(200, 300, 300, 35);
        logpass.setBounds(200, 345, 200, 30);
        pwlog.setBounds(200, 375, 300, 35);
        b.setBounds(200, 420, 299, 40);
        //
        wanderlust.add(loguser);
        wanderlust.add(unlog);
        wanderlust.add(logpass);
        wanderlust.add(pwlog);
        wanderlust.add(b);
    }

    void WANDERLUSTREGISTRATION() {
        wanderlustreg.setIconImage(icon1.getImage());
        wanderlustreg.setContentPane(new JLabel(new ImageIcon("C:/Users/Client/OneDrive/Documents/bggg.jpg")));
        wanderlustreg.pack();
        wanderlustreg.setBackground(Color.decode("#E1E5F1"));
        wanderlustreg.setLayout(null);
        wanderlustreg.setSize(1000, 600);
        wanderlustreg.setLocation(250, 100);
        wanderlustreg.setVisible(true);
        //
        rr.setFont(f);
        user.setFont(fr);
        un.setFont(fr);
        email.setFont(fr);
        em.setFont(fr);
        pass.setFont(fr);
        name.setFont(fr);
        sign.setFont(fr);
        //
        un.addKeyListener(this);
        em.addKeyListener(this);
        pw.addKeyListener(this);
        n.addKeyListener(this);
        //
        un.setForeground(Color.decode("#474D8C"));
        em.setForeground(Color.decode("#474D8C"));
        pw.setForeground(Color.decode("#474D8C"));
        n.setForeground(Color.decode("#474D8C"));
        //
        rr.setForeground(Color.decode("#474D8C"));
        user.setForeground(Color.decode("#474D8C"));
        pass.setForeground(Color.decode("#474D8C"));
        email.setForeground(Color.decode("#474D8C"));
        pass.setForeground(Color.decode("#474D8C"));
        n.setForeground(Color.decode("#474D8C"));
        //
        sign.addActionListener(this);
        sign.setEnabled(false);
        sign.setBackground(Color.decode("#4A508D"));
        sign.setForeground(Color.white);
        //
        rr.setBounds(640, 50, 220, 35);
        name.setBounds(595, 105, 100, 35);
        n.setBounds(595, 135, 305, 35);
        email.setBounds(595, 175, 100, 35);
        em.setBounds(595, 205, 305, 35);
        user.setBounds(595, 245, 100, 35);
        un.setBounds(595, 275, 305, 35);
        pass.setBounds(595, 315, 180, 35);
        pw.setBounds(595, 345, 305, 35);
        sign.setBounds(595, 395, 304, 35);
        //
        wanderlust.add(rr);
        wanderlust.add(user);
        wanderlust.add(un);
        wanderlust.add(email);
        wanderlust.add(em);
        wanderlust.add(pass);
        wanderlust.add(pw);
        wanderlust.add(name);
        wanderlust.add(name);
        wanderlust.add(sign);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == registration) {
            wanderlust.setVisible(false);
            new WANDERLUSTREGISTRATION();
        }
        if (e.getSource() == login) {
            char[] passlog = pw.getPassword();
            char[] logpass = pw.getPassword();
            wanderlust.setVisible(false);
            new WANDERLUSTLOGIN();
        }
        if (e.getSource() == exit) {
            System.exit(0);
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
        char[] pass = pw.getPassword();
        b.setEnabled(un.getText().length() != 0 && (un.getText().length() != 0 || pass != null) && pass.length != 0);

    }

    @Override
    public void keyPressed(KeyEvent e) {
        char[] pass = pw.getPassword();
        b.setEnabled(un.getText().length() != 0 && (un.getText().length() != 0 || pass != null) && pass.length != 0);
    }

    @Override
    public void keyReleased(KeyEvent e) {
        char[] pass = pw.getPassword();
        b.setEnabled(un.getText().length() != 0 && (un.getText().length() != 0 || pass != null) && pass.length != 0);
    }

}
