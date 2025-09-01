import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class WANDERLUSTREGISTRATION extends JFrame implements ActionListener, KeyListener {
    static JFrame wanderlust = new JFrame("Wanderlust Inc.");
    static JLabel rr = new JLabel("REGISTRATION");
    static Font f = new Font("Bookman Old Style", Font.BOLD, 26);
    static Font fr = new Font("Bookman Old Style", Font.BOLD, 18);
    static ImageIcon icon1 = new ImageIcon("C:/Users/Client/OneDrive/Documents/wanderlust icon.png");
    static JLabel user = new JLabel("Username");
    static JTextField un = new JTextField(25);
    static JLabel email = new JLabel("Email");
    static JTextField em = new JTextField(25);
    static JLabel pass = new JLabel("Password");
    static JPasswordField pw = new JPasswordField(25);
    static JLabel cpass = new JLabel("Confirm Password");
    static JPasswordField cpw = new JPasswordField(25);
    static JButton sign = new JButton("REGISTER");

    public WANDERLUSTREGISTRATION() {
        wanderlust.setIconImage(icon1.getImage());
        wanderlust.setContentPane(new JLabel(new ImageIcon("C:/Users/Client/OneDrive/Documents/bggg.jpg")));
        wanderlust.pack();
        wanderlust.setBackground(Color.decode("#E1E5F1"));
        wanderlust.setLayout(null);
        wanderlust.setSize(1000, 600);
        wanderlust.setLocation(250, 100);
        wanderlust.setVisible(true);
        //
        rr.setFont(f);
        user.setFont(fr);
        un.setFont(fr);
        email.setFont(fr);
        em.setFont(fr);
        pass.setFont(fr);
        cpass.setFont(fr);
        sign.setFont(fr);
        //
        un.addKeyListener(this);
        em.addKeyListener(this);
        pw.addKeyListener(this);
        cpw.addKeyListener(this);
        //
        un.setForeground(Color.decode("#474D8C"));
        em.setForeground(Color.decode("#474D8C"));
        pw.setForeground(Color.decode("#474D8C"));
        cpw.setForeground(Color.decode("#474D8C"));
        //
        rr.setForeground(Color.decode("#474D8C"));
        user.setForeground(Color.decode("#474D8C"));
        pass.setForeground(Color.decode("#474D8C"));
        email.setForeground(Color.decode("#474D8C"));
        pass.setForeground(Color.decode("#474D8C"));
        cpass.setForeground(Color.decode("#474D8C"));
        //
        sign.addActionListener(this);
        sign.setEnabled(false);
        sign.setBackground(Color.decode("#4A508D"));
        sign.setForeground(Color.white);
        //
        rr.setBounds(640, 50, 220, 35);
        user.setBounds(595, 105, 100, 35);
        un.setBounds(595, 135, 305, 35);
        email.setBounds(595, 175, 100, 35);
        em.setBounds(595, 205, 305, 35);
        pass.setBounds(595, 245, 100, 35);
        pw.setBounds(595, 275, 305, 35);
        cpass.setBounds(595, 315, 180, 35);
        cpw.setBounds(595, 345, 305, 35);
        sign.setBounds(595, 395, 304, 35);
        //
        wanderlust.add(rr);
        wanderlust.add(user);
        wanderlust.add(un);
        wanderlust.add(email);
        wanderlust.add(em);
        wanderlust.add(pass);
        wanderlust.add(pw);
        wanderlust.add(cpass);
        wanderlust.add(cpw);
        wanderlust.add(sign);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == sign) {
            wanderlust.setVisible(false);
            new WANDERLUSTLOGIN();
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
        char[] pass = pw.getPassword();
        char[] cpass = cpw.getPassword();
        sign.setEnabled(un.getText().length() != 0 && (un.getText().length() != 0 && em.getText().length() != 0 && cpass != null && cpass.length != 0 && pass != null && pass.length != 0));
    }

    @Override
    public void keyPressed(KeyEvent e) {
        char[] pass = pw.getPassword();
        char[] cpass = cpw.getPassword();
        sign.setEnabled(un.getText().length() != 0 && (un.getText().length() != 0 && em.getText().length() != 0 && cpass != null && cpass.length != 0 && pass != null && pass.length != 0));
    }

    @Override
    public void keyReleased(KeyEvent e) {
        char[] pass = pw.getPassword();
        char[] cpass = cpw.getPassword();
        sign.setEnabled(un.getText().length() != 0 && (un.getText().length() != 0 && em.getText().length() != 0 && cpass != null && cpass.length != 0 && pass != null && pass.length != 0));
    }
}