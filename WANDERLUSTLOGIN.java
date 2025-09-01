import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
public class WANDERLUSTLOGIN extends JFrame implements ActionListener, KeyListener {
    static JFrame wanderlust = new JFrame("Wanderlust Inc.");
    static JLabel pass = new JLabel("Password");
    static JLabel user = new JLabel("Username");
    static JTextField un = new JTextField(30);
    static JPasswordField pw = new JPasswordField(30);
    static JButton b = new JButton("LOGIN");
    static Font font = new Font("Bookman Old Style", Font.BOLD, 18);
    static ImageIcon icon = new ImageIcon("C:/Users/Client/OneDrive/Documents/wanderlust icon.png");
    static JLabel logo = new JLabel(new ImageIcon("C:/Users/Client/OneDrive/Documents/wanderlust.png"));
    public WANDERLUSTLOGIN() {
        wanderlust.setContentPane(new JLabel(new ImageIcon("C:/Users/Client/OneDrive/Documents/bgg.jpg")));
        wanderlust.pack();
        wanderlust.setLocation(450, 100);
        wanderlust.setBackground(Color.decode("#E1E5F1"));
        wanderlust.setSize(700, 600);
        wanderlust.setVisible(true);
        wanderlust.setLayout(null);
        wanderlust.setIconImage(icon.getImage());
        wanderlust.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        //
        b.setOpaque(true);
        b.setEnabled(false);
        b.setBackground(Color.decode("#4A508D"));
        b.setForeground(Color.white);
        //
        un.addKeyListener(this);
        pw.addKeyListener(this);
        b.addActionListener(this);
        //
        user.setForeground(Color.decode("#474D8C"));
        pass.setForeground(Color.decode("#474D8C"));
        un.setForeground(Color.decode("#474D8C"));
        pw.setForeground(Color.decode("#474D8C"));
        //
        user.setFont(font);
        pass.setFont(font);
        un.setFont(font);
        pw.setFont(font);
        b.setFont(font);
        //
        user.setBounds(200, 270, 300, 30);
        un.setBounds(200, 300, 300, 35);
        pass.setBounds(200, 345, 200, 30);
        pw.setBounds(200, 375, 300, 35);
        b.setBounds(200, 420, 299, 40);
        //
        wanderlust.add(user);
        wanderlust.add(un);
        wanderlust.add(pass);
        wanderlust.add(pw);
        wanderlust.add(b);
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
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b) {
            String userName = un.getText();
            char[] pass = pw.getPassword();
            char[] pw1 = new char[]{'a', 'n', 'd', 'r', 'e', 'a'};
            char[] pw2 = new char[]{'l', 'a', 'r', 'i', 'o', 's', 'a'};
            char[] pw3 = new char[]{'f', 'e', 'g', 'a', 'r', 'i', 'd', 'o'};
            if (userName.equals("trizha") && Arrays.equals(pass, pw1)) {
                wanderlust.setVisible(false);
                new wanderlustaccount1();
            } else if (userName.equals("shanelle") && Arrays.equals(pass, pw2)) {
                wanderlust.setVisible(false);
                new wanderlustaccount1();
            } else if (userName.equals("joannou") && Arrays.equals(pass, pw3)) {
                wanderlust.setVisible(false);
                new wanderlustaccount1();
            } else {
                JOptionPane.showMessageDialog(null, "Invalid Credentials. Access Denied.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}