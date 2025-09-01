    import javax.swing.*;
    import java.awt.*;
    import java.awt.event.*;
    import java.awt.event.ActionEvent;
    import java.time.format.DateTimeFormatter;
    import java.time.LocalDateTime;
    import java.lang.*;
    public class alhambra1 extends JFrame implements ActionListener, KeyListener {
        static JFrame wanderlust = new JFrame("Wanderlust Inc.");
        static ImageIcon icon1 = new ImageIcon("C:/Users/Client/OneDrive/Documents/wanderlust icon.png");
        static JLabel logoreceipt = new JLabel(new ImageIcon("C:/Users/Client/OneDrive/Documents/logoreceipt.png"));
        static JLabel santorini = new JLabel ("Alhambra, Granada");
        static JLabel perperson1 = new JLabel ("per Person");
        static JLabel price1 = new JLabel ("$ 2600");
        static JLabel tourlength1 = new JLabel ("Tour Length");
        static JLabel priceperday1 = new JLabel ("Price per Day");
        static JLabel day1 = new JLabel ("4 days");
        static JLabel agerange1 = new JLabel ("Age Range");
        static JLabel operated1 = new JLabel ("Operated in");
        static JLabel language1 = new JLabel ("English, Spanish");
        static JLabel age1 = new JLabel ("14 to 70 years old");
        static JLabel travel1 = new JLabel ("Travel Style");
        static JLabel style1 = new JLabel ("Group, Fully Guided");
        static JLabel perday1 = new JLabel ("$ 650");
        static Font font = new Font("Bookman Old Style", Font.BOLD, 14);
        static Font font1 = new Font("Bookman Old Style", Font.PLAIN, 14);
        static Font font11 = new Font("Bookman Old Style", Font.BOLD, 18);
        static Font font2 = new Font("Bookman Old Style", Font.BOLD, 38);
        static Font font3 = new Font("Bookman Old Style", Font.BOLD, 30);
        static Font font4 = new Font("Bookman Old Style", Font.BOLD, 12);
        static JButton booknow1 = new JButton("BOOK NOW");
        static JButton back = new JButton(" <- Back");
        static JButton logout = new JButton("LOGOUT");
        static JTextArea textArea = new JTextArea();
        static JLabel people = new JLabel("Number of People");
        static JTextField people1 = new JTextField();
        static JFrame wanderlust1 = new JFrame("Wanderlust Inc.");
        static JLabel totalAmount = new JLabel(" ");
        static JLabel totalP = new JLabel(" ");
        static DateTimeFormatter date = DateTimeFormatter.ofPattern("yyyy/MM/dd hh:mm a");
        static DateTimeFormatter date2 = DateTimeFormatter.ofPattern("hh:mma MM/dd/yyyy");
        static LocalDateTime now = LocalDateTime.now();
        static int prices;
        static int total;
        static int numberOfPeople;
        public alhambra1(){
            wanderlust.setIconImage(icon1.getImage());
            wanderlust.setBackground(Color.decode("#E1E5F1"));
            wanderlust.setContentPane(new JLabel(new ImageIcon("C:/Users/Client/OneDrive/Documents/alhambra1.png")));
            wanderlust.pack();
            wanderlust.setLayout(null);
            wanderlust.setSize(1000, 650);
            wanderlust.setLocation(300, 100);
            wanderlust.setVisible(true);
            //
            booknow1.setFont(font11);
            santorini.setFont(font2);
            price1.setFont(font3);
            age1.setFont(font1);
            perday1.setFont(font1);
            style1.setFont(font1);
            language1.setFont(font1);
            day1.setFont(font1);
            people.setFont(font11);
            people1.setFont(font11);
            perperson1.setFont(font1);
            agerange1.setFont(font);
            travel1.setFont(font);
            operated1.setFont(font);
            tourlength1.setFont(font);
            priceperday1.setFont(font);
            //
            back.setFont(font11);
            back.setBounds(0,0,130,50);
            back.setContentAreaFilled(false);
            back.setBorderPainted(false);
            back.setForeground(Color.decode("#474D8C"));
            back.addActionListener(this);
            back.setOpaque(false);
            //
            people1.addKeyListener(this);
            //
            booknow1.addActionListener(this);
            booknow1.setEnabled(false);
            booknow1.setBackground(Color.decode("#4A508D"));
            booknow1.setBounds(840,0,150,50);
            booknow1.setForeground(Color.white);
            booknow1.setBorderPainted(false);
            //
            agerange1.setBounds(500,305,200,30);
            travel1.setBounds(500, 325, 200,30);
            operated1.setBounds(500,345,200,30);
            age1.setBounds(650,305,200,30);
            style1.setBounds(650,325,200,30);
            language1.setBounds(650,345,200,30);
            tourlength1.setBounds(500, 365, 200,30);
            day1.setBounds(650,365,200,30);
            priceperday1.setBounds(500,385,200,30);
            perday1.setBounds(650,385,200,30);
            price1.setBounds(500,425,300,30);
            perperson1.setBounds(625,425,300,30);
            santorini.setBounds(500,185,500,50);
            people.setBounds(440,500,200,30);
            people1.setBounds(400,530,250,30);
            //
            wanderlust.add(booknow1);
            wanderlust.add(priceperday1);
            wanderlust.add(perday1);
            wanderlust.add(tourlength1);
            wanderlust.add(day1);
            wanderlust.add(age1);
            wanderlust.add(style1);
            wanderlust.add(operated1);
            wanderlust.add(language1);
            wanderlust.add(agerange1);
            wanderlust.add(travel1);
            wanderlust.add(santorini);
            wanderlust.add(price1);
            wanderlust.add(perperson1);
            wanderlust.add(people);
            wanderlust.add(people1);
            wanderlust.add(back);

        }
        @Override
        public void keyTyped(KeyEvent e) {
            String number = String.valueOf(people1);
            booknow1.setEnabled((number.length() != 0));
        }

        @Override
        public void keyPressed(KeyEvent e) {
            String number = String.valueOf(people1);
            booknow1.setEnabled((number.length() != 0));
        }

        @Override
        public void keyReleased(KeyEvent e) {
            String number = String.valueOf(people1);
            booknow1.setEnabled((number.length() != 0));
        }
        public void actionPerformed(ActionEvent e) {
            if(e.getSource()==back){
                wanderlust.setVisible(false);
                new wanderlustSpotlight();
            }
            if(e.getSource()==booknow1){
                try {
                    numberOfPeople = Integer.parseInt(people1.getText());
                    prices = 2600;
                    total = numberOfPeople * 2600;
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
                String price = "2600";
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
                        "\n      Trip to: Alhambra, Granada, Spain" +
                        "\n      Trip Duration: 4 days" +
                        "\n      Aircraft: WANDER 777-040" +
                        "\n      Flight Cabin: Business Class/A" +
                        "\n      Flight Duration: 15 hrs" +
                        "\n      Flight Meals: Lunch, Dinner" +
                        "\n      Flight Distance: 9958km/6187m" +
                        "\n      Date of Booking: " + date2.format(now) +
                        "\n      Date of Departure: 8:00AM 03/27/2023" +
                        "\n      Date of Arrival: 11:00PM 03/28/2023" +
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
            if (e.getSource()==logout){
                wanderlust1.setVisible(false);
                JOptionPane.showMessageDialog(null, "Succesfully Logged Out. Thank You!", "Wanderlust Inc.", JOptionPane.INFORMATION_MESSAGE);
                System.exit(0);
            }
        }
    }
