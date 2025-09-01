import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionEvent;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
import java.lang.*;

public class bookingforthailand extends JFrame implements ActionListener, ItemListener, KeyListener {
    static ImageIcon icon1 = new ImageIcon("C:/Users/Client/OneDrive/Documents/wanderlust icon.png");
    static JCheckBox phuket = new JCheckBox("Phuket, Thailand");
    static JCheckBox kanchanaburi = new JCheckBox("Kanchanaburi, Thailand");
    static JCheckBox chiangmai = new JCheckBox("Chiang Mai, Thailand");
    static JButton back = new JButton(" <- Back");
    static JLabel people = new JLabel("Number of People");
    static JButton logout = new JButton("LOGOUT");
    static JTextArea textArea = new JTextArea();
    static JTextField people1 = new JTextField();
    static JTextField departure1 = new JTextField();
    static Font font4 = new Font("Bookman Old Style", Font.BOLD, 12);
    static Font font11 = new Font("Bookman Old Style", Font.BOLD, 18);
    static JButton book1 = new JButton("BOOK PHUKET");
    static JButton book2 = new JButton("BOOK KANCHANABURI");
    static JButton book3 = new JButton("BOOK CHIANG MAI");
    static JFrame wanderlust = new JFrame("Wanderlust Inc.");
    static JFrame wanderlust1 = new JFrame("Wanderlust Inc.");
    static JLabel phuketpic = new JLabel(new ImageIcon("C:/Users/Client/OneDrive/Documents/phuket.jpg"));
    static JLabel kanchanaburipic = new JLabel(new ImageIcon("C:/Users/Client/OneDrive/Documents/kanchanaburi.jpg"));
    static JLabel chiangmaipic = new JLabel(new ImageIcon("C:/Users/Client/OneDrive/Documents/chiang mai.jpg"));
    static JLabel logoreceipt = new JLabel(new ImageIcon("C:/Users/Client/OneDrive/Documents/logoreceipt.png"));
    static JLabel totalAmount = new JLabel(" ");
    static JLabel totalP = new JLabel(" ");
    static DateTimeFormatter date = DateTimeFormatter.ofPattern("yyyy/MM/dd hh:mm a");
    static DateTimeFormatter date2 = DateTimeFormatter.ofPattern("hh:mma MM/dd/yyyy");
    static LocalDateTime now = LocalDateTime.now();
    static int prices;
    static int total;
    static int numberOfPeople;

    public bookingforthailand() {
        wanderlust.setIconImage(icon1.getImage());
        wanderlust.setBackground(Color.decode("#E1E5F1"));
        wanderlust.setContentPane(new JLabel(new ImageIcon("C:/Users/Client/OneDrive/Documents/TANQUE, ROXAS CITY 5800.png")));
        wanderlust.pack();
        wanderlust.setLayout(null);
        wanderlust.setSize(1000, 650);
        wanderlust.setLocation(300, 100);
        wanderlust.setVisible(true);
        //
        phuketpic.setBounds(150,115,700,393);
        kanchanaburipic.setBounds(150,115,700,393);
        chiangmaipic.setBounds(150,115,700,393);
        //
        people.setBounds(410,450,200,30);
        people1.setBounds(340,480,305,30);
        book2.setBounds(340,535,305,50);
        book1.setBounds(340,535,305,50);
        book3.setBounds(340,535,305,50);
        //
        book1.setBackground(Color.decode("#4A508D"));
        book1.setForeground(Color.white);
        book1.setBorderPainted(false);
        //
        book2.setBackground(Color.decode("#4A508D"));
        book2.setForeground(Color.white);
        book2.setBorderPainted(false);
        //
        book3.setBackground(Color.decode("#4A508D"));
        book3.setForeground(Color.white);
        book3.setBorderPainted(false);
        //
        book1.setFont(font11);
        book2.setFont(font11);
        book3.setFont(font11);
        people.setFont(font11);
        people1.setFont(font11);
        phuket.setFont(font11);
        kanchanaburi.setFont(font11);
        chiangmai.setFont(font11);
        //
        people1.setEnabled(false);
        departure1.setEnabled(false);
        //
        book1.setEnabled(false);
        book2.setEnabled(false);
        book3.setEnabled(false);
        //
        book1.addActionListener(this);
        book2.addActionListener(this);
        book3.addActionListener(this);
        //
        phuket.addItemListener(this);
        kanchanaburi.addItemListener(this);
        chiangmai.addItemListener(this);
        //
        phuket.setContentAreaFilled(false);
        kanchanaburi.setContentAreaFilled(false);
        chiangmai.setContentAreaFilled(false);
        //
        phuket.setBounds(120,150,400,30);
        kanchanaburi.setBounds(370,150,400,30);
        chiangmai.setBounds(680,150,300,30);
        //
        back.setFont(font11);
        back.setBounds(0,0,130,50);
        back.setContentAreaFilled(false);
        back.setBorderPainted(false);
        back.setForeground(Color.decode("#474D8C"));
        back.setOpaque(false);
        back.setBackground(Color.decode("#4A508D"));
        back.addActionListener(this);
        //
        phuketpic.setVisible(false);
        kanchanaburipic.setVisible(false);
        chiangmaipic.setVisible(false);
        //
        book1.setVisible(false);
        book2.setVisible(false);
        book3.setVisible(false);
        //
        people.setVisible(false);
        people1.setVisible(false);
        //
        wanderlust.add(back);
        wanderlust.add(phuket);
        wanderlust.add(kanchanaburi);
        wanderlust.add(chiangmai);
        wanderlust.add(phuketpic);
        wanderlust.add(kanchanaburipic);
        wanderlust.add(chiangmaipic);
        wanderlust.add(people);
        wanderlust.add(people1);
        wanderlust.add(book1);
        wanderlust.add(book2);
        wanderlust.add(book3);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == book1) {
            try {
                numberOfPeople = Integer.parseInt(people1.getText());
                prices = 3500;
                total = numberOfPeople * 3500;
                totalP.setText(Integer.toString(total));
                total = prices * numberOfPeople;
                totalAmount.setText(Integer.toString(total));
            } catch (NumberFormatException x) {
                JOptionPane.showMessageDialog(null, "Please Enter Valid Number.", "Error", JOptionPane.ERROR_MESSAGE);
                throw new NumberFormatException();
            }
            wanderlust.setVisible(false);
            //
            wanderlust1.setContentPane(new JLabel(new ImageIcon("C:/Users/Client/OneDrive/Documents/bggggg.png")));
            wanderlust1.pack();
            wanderlust1.setLocation(300, 100);
            wanderlust1.setVisible(true);
            wanderlust1.setLayout(null);
            wanderlust1.add(totalAmount);
            wanderlust1.setBackground(Color.decode("#E1E5F1"));
            wanderlust1.setLocation(550, 100);
            wanderlust1.setSize(500, 600);
            wanderlust1.setIconImage(icon1.getImage());
            wanderlust1.add(textArea);
            //
            textArea.setBounds(100, 10, 295, 470);
            textArea.setFont(font4);
            textArea.setBorder(BorderFactory.createBevelBorder(1));
            //
            logout = new JButton("LOGOUT");
            logout.setBounds(100, 490, 295, 50);
            logout.setFont(font11);
            logout.setOpaque(true);
            logout.setEnabled(true);
            logout.addActionListener(this);
            logout.setVisible(true);
            logout.setBackground(Color.decode("#4A508D"));
            logout.setForeground(Color.white);
            logout.setBorderPainted(false);
            add(logout);
            //
            logoreceipt.setVisible(true);
            logoreceipt.setBounds(-715, -340, 1920, 1080);
            //
            String name = "Joannou Fegarido";
            String num = people1.getText();
            String price = "3500";
            String total = totalP.getText();
            //
            textArea.setDisabledTextColor(Color.BLACK);
            textArea.setEnabled(false);
            textArea.append("\n                          " +
                    "\n                          " +
                    "\n                          " +
                    "\n                          " +
                    "\n                          " +
                    "\n                          " +
                    "\n                          " +
                    "\n                          " +
                    "\n                          " +
                    "\n                          " +
                    "\n                      IN-FLIGHT DETAILS      " +
                    "\n      Name: " + name +
                    "\n      Trip to: Phuket, Thailand" +
                    "\n      Trip Duration: 3 days" +
                    "\n      Aircraft: WANDER 777-100" +
                    "\n      Flight Cabin: Business Class/A" +
                    "\n      Flight Duration: 3 hrs" +
                    "\n      Flight Meals: Lunch" +
                    "\n      Flight Distance: 2265km/1407m" +
                    "\n      Date of Booking: " + date2.format(now) +
                    "\n      Date of Departure: 8:00AM 03/27/2023" +
                    "\n      Date of Arrival: 11:00AM 03/27/2023" +
                    "\n      Number of Passengers: " + num +
                    "\n      Ticket Price per Person: (USD) " +
                    "\n                                                   $ " + price +
                    "\n      Total Amount: (USD) " +
                    "\n                                                   $ " + total +
                    "\n                          " +
                    "\n                   " + date.format(now));
            //
            textArea.add(logoreceipt);
            wanderlust1.add(logoreceipt);
            wanderlust1.add(textArea);
            wanderlust1.add(logout);
        }
        if (ae.getSource() == book2) {
            try {
                numberOfPeople = Integer.parseInt(people1.getText());
                prices = 3000;
                total = numberOfPeople * 3000;
                totalP.setText(Integer.toString(total));
                total = prices * numberOfPeople;
                totalAmount.setText(Integer.toString(total));
            } catch (NumberFormatException x) {
                JOptionPane.showMessageDialog(null, "Please Enter Valid Number.", "Error", JOptionPane.ERROR_MESSAGE);
                throw new NumberFormatException();
            }
            wanderlust.setVisible(false);
            //
            wanderlust1.setContentPane(new JLabel(new ImageIcon("C:/Users/Client/OneDrive/Documents/bggggg.png")));
            wanderlust1.pack();
            wanderlust1.setLocation(300, 100);
            wanderlust1.setVisible(true);
            wanderlust1.setLayout(null);
            wanderlust1.add(totalAmount);
            wanderlust1.setBackground(Color.decode("#E1E5F1"));
            wanderlust1.setLocation(550, 100);
            wanderlust1.setSize(500, 600);
            wanderlust1.setIconImage(icon1.getImage());
            wanderlust1.add(textArea);
            //
            textArea.setBounds(100, 10, 295, 470);
            textArea.setFont(font4);
            textArea.setBorder(BorderFactory.createBevelBorder(1));
            //
            logout = new JButton("LOGOUT");
            logout.setBounds(100, 490, 295, 50);
            logout.setFont(font11);
            logout.setOpaque(true);
            logout.setEnabled(true);
            logout.addActionListener(this);
            logout.setVisible(true);
            logout.setBackground(Color.decode("#4A508D"));
            logout.setForeground(Color.white);
            logout.setBorderPainted(false);
            add(logout);
            //
            logoreceipt.setVisible(true);
            logoreceipt.setBounds(-715, -340, 1920, 1080);
            //
            String name = "Joannou Fegarido";
            String num = people1.getText();
            String price = "3000";
            String total = totalP.getText();
            //
            textArea.setDisabledTextColor(Color.BLACK);
            textArea.setEnabled(false);
            textArea.append("\n                          " +
                    "\n                          " +
                    "\n                          " +
                    "\n                          " +
                    "\n                          " +
                    "\n                          " +
                    "\n                          " +
                    "\n                          " +
                    "\n                          " +
                    "\n                          " +
                    "\n                      IN-FLIGHT DETAILS      " +
                    "\n      Name: " + name +
                    "\n      Trip to: Kanchanaburi, Thailand" +
                    "\n      Trip Duration: 3 days" +
                    "\n      Aircraft: WANDER 777-100" +
                    "\n      Flight Cabin: Business Class/A" +
                    "\n      Flight Duration: 3 hrs" +
                    "\n      Flight Meals: Lunch" +
                    "\n      Flight Distance: 2265km/1407m" +
                    "\n      Date of Booking: " + date2.format(now) +
                    "\n      Date of Departure: 8:00AM 03/27/2023" +
                    "\n      Date of Arrival: 11:00AM 03/27/2023" +
                    "\n      Number of Passengers: " + num +
                    "\n      Ticket Price per Person: (USD) " +
                    "\n                                                   $ " + price +
                    "\n      Total Amount: (USD) " +
                    "\n                                                   $ " + total +
                    "\n                          " +
                    "\n                   " + date.format(now));
            //
            textArea.add(logoreceipt);
            wanderlust1.add(logoreceipt);
            wanderlust1.add(textArea);
            wanderlust1.add(logout);
        }
        if (ae.getSource() == book3) {
            try {
                numberOfPeople = Integer.parseInt(people1.getText());
                prices = 2000;
                total = numberOfPeople * 2000;
                totalP.setText(Integer.toString(total));
                total = prices * numberOfPeople;
                totalAmount.setText(Integer.toString(total));
            } catch (NumberFormatException x) {
                JOptionPane.showMessageDialog(null, "Please Enter Valid Number.", "Error", JOptionPane.ERROR_MESSAGE);
                throw new NumberFormatException();
            }
            wanderlust.setVisible(false);
            //
            wanderlust1.setContentPane(new JLabel(new ImageIcon("C:/Users/Client/OneDrive/Documents/bggggg.png")));
            wanderlust1.pack();
            wanderlust1.setLocation(300, 100);
            wanderlust1.setVisible(true);
            wanderlust1.setLayout(null);
            wanderlust1.add(totalAmount);
            wanderlust1.setBackground(Color.decode("#E1E5F1"));
            wanderlust1.setLocation(550, 100);
            wanderlust1.setSize(500, 600);
            wanderlust1.setIconImage(icon1.getImage());
            wanderlust1.add(textArea);
            //
            textArea.setBounds(100, 10, 295, 470);
            textArea.setFont(font4);
            textArea.setBorder(BorderFactory.createBevelBorder(1));
            //
            logout = new JButton("LOGOUT");
            logout.setBounds(100, 490, 295, 50);
            logout.setFont(font11);
            logout.setOpaque(true);
            logout.setEnabled(true);
            logout.addActionListener(this);
            logout.setVisible(true);
            logout.setBackground(Color.decode("#4A508D"));
            logout.setForeground(Color.white);
            logout.setBorderPainted(false);
            add(logout);
            //
            logoreceipt.setVisible(true);
            logoreceipt.setBounds(-715, -340, 1920, 1080);
            //
            String name = "Joannou Fegarido";
            String num = people1.getText();
            String price = "2000";
            String total = totalP.getText();
            //
            textArea.setDisabledTextColor(Color.BLACK);
            textArea.setEnabled(false);
            textArea.append("\n                          " +
                    "\n                          " +
                    "\n                          " +
                    "\n                          " +
                    "\n                          " +
                    "\n                          " +
                    "\n                          " +
                    "\n                          " +
                    "\n                          " +
                    "\n                          " +
                    "\n                      IN-FLIGHT DETAILS      " +
                    "\n      Name: " + name +
                    "\n      Trip to: Chiang Mai, Thailand" +
                    "\n      Trip Duration: 2 days" +
                    "\n      Aircraft: WANDER 777-100" +
                    "\n      Flight Cabin: Business Class/A" +
                    "\n      Flight Duration: 3 hrs" +
                    "\n      Flight Meals: Lunch" +
                    "\n      Flight Distance: 2265km/1407m" +
                    "\n      Date of Booking: " + date2.format(now) +
                    "\n      Date of Departure: 8:00AM 03/27/2023" +
                    "\n      Date of Arrival: 11:00AM 03/27/2023" +
                    "\n      Number of Passengers: " + num +
                    "\n      Ticket Price per Person: (USD) " +
                    "\n                                                   $ " + price +
                    "\n      Total Amount: (USD) " +
                    "\n                                                   $ " + total +
                    "\n                          " +
                    "\n                   " + date.format(now));
            //
            textArea.add(logoreceipt);
            wanderlust1.add(logoreceipt);
            wanderlust1.add(textArea);
            wanderlust1.add(logout);
        }
        if (ae.getSource()==back){
            wanderlust.setVisible(false);
            new thailand1();
        }
        if (ae.getSource()==logout){
            wanderlust1.setVisible(false);
            JOptionPane.showMessageDialog(null, "Succesfully Logged Out. Thank You!", "Wanderlust Inc.", JOptionPane.INFORMATION_MESSAGE);
            System.exit(0);
        }
    }
    @Override
    public void itemStateChanged (ItemEvent ec){
        int select = ec.getStateChange();
        if (ec.getSource() == phuket) {
            prices = 3200;
            if (select == ItemEvent.SELECTED) {
                kanchanaburi.setEnabled(false);
                chiangmai.setEnabled(false);
                phuketpic.setVisible(true);
                people1.setEnabled(true);
                book1.setVisible(true);
                book1.setEnabled(true);
                people.setVisible(true);
                people1.setVisible(true);
                //
            } else {
                kanchanaburi.setEnabled(true);
                chiangmai.setEnabled(true);
                phuketpic.setVisible(false);
                people1.setEnabled(false);
                book1.setVisible(false);
                book1.setEnabled(false);
                people.setVisible(false);
                people1.setVisible(false);
            }
        } else if (ec.getSource() == kanchanaburi) {
            prices = 2300;
            if (select == ItemEvent.SELECTED) {
                phuket.setEnabled(false);
                chiangmai.setEnabled(false);
                kanchanaburipic.setVisible(true);
                people1.setEnabled(true);
                departure1.setEnabled(true);
                book2.setVisible(true);
                book2.setEnabled(true);
                people.setVisible(true);
                people1.setVisible(true);
                //
            } else {
                phuket.setEnabled(true);
                chiangmai.setEnabled(true);
                kanchanaburipic.setVisible(false);
                people1.setEnabled(false);
                departure1.setEnabled(false);
                book2.setVisible(false);
                book2.setEnabled(false);
                people.setVisible(false);
                people1.setVisible(false);
            }
        } else if (ec.getSource() == chiangmai) {
            prices = 4500;
            if (select == ItemEvent.SELECTED) {
                phuket.setEnabled(false);
                kanchanaburi.setEnabled(false);
                chiangmaipic.setVisible(true);
                people1.setEnabled(true);
                departure1.setEnabled(true);
                book3.setVisible(true);
                book3.setEnabled(true);
                people.setVisible(true);
                people1.setVisible(true);
                //
            } else {
                phuket.setEnabled(true);
                kanchanaburi.setEnabled(true);
                kanchanaburi.setVisible(false);
                people1.setEnabled(false);
                departure1.setEnabled(false);
                book3.setVisible(false);
                book3.setEnabled(false);
                people.setVisible(false);
                people1.setVisible(false);
            }
        }
    }

    @Override
    public void keyTyped (KeyEvent e){
        String number = String.valueOf(people1);
        book1.setEnabled((number.length() != 0));
        book2.setEnabled((number.length() != 0));
        book3.setEnabled((number.length() != 0));
    }

    @Override
    public void keyPressed (KeyEvent e){
        String number = String.valueOf(people1);
        book1.setEnabled((number.length() != 0));
        book2.setEnabled((number.length() != 0));
        book3.setEnabled((number.length() != 0));
    }

    @Override
    public void keyReleased (KeyEvent e){
        String number = String.valueOf(people1);
        book1.setEnabled((number.length() != 0));
        book2.setEnabled((number.length() != 0));
        book3.setEnabled((number.length() != 0));
    }
}
