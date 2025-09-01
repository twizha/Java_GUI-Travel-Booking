import javax.swing.*;
import javax.swing.Timer;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class MatchingGame implements ActionListener {

    private JButton[] buttons;
    private ImageIcon[] icons;
    private int[] iconValues;
    private JButton firstButton, secondButton;

    public static void main(String[] args) {
        new MatchingGame().run();
    }

    public void run() {
        // Create and configure the JFrame and JPanel
        JFrame frame = new JFrame("Game of Thrones Matching Game");
        JPanel panel = new JPanel(new GridLayout(4, 4));
        frame.setContentPane(panel);
        frame.setSize(500, 700);
        frame.setLocation(500, 70);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Initialize the array of buttons and their values
        buttons = new JButton[16];
        iconValues = new int[16];
        icons = new ImageIcon[8];
        for (int i = 0; i < 8; i++) {
            icons[i] = new ImageIcon("C:/Users/Client/OneDrive/Documents/sigil" + i + ".jpg");
        }
        for (int i = 0; i < 16; i++) {
            buttons[i] = new JButton();
            iconValues[i] = i / 2;
            buttons[i].addActionListener(this);
            panel.add(buttons[i]);
        }

        // Shuffle the values
        for (int i = iconValues.length - 1; i > 0; i--) {
            int j = (int)(Math.random() * (i + 1));
            int temp = iconValues[i];
            iconValues[i] = iconValues[j];
            iconValues[j] = temp;
        }

        // Display the frame
        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        JButton button = (JButton)e.getSource();
        int index = -1;
        for (int i = 0; i < 16; i++) {
            if (button == buttons[i]) {
                index = i;
                break;
            }
        }
        if (index != -1 && buttons[index].isEnabled()) {
            buttons[index].setIcon(icons[iconValues[index]]);
            if (firstButton == null) {
                firstButton = buttons[index];
            } else {
                secondButton = buttons[index];
                if (iconValues[index] == iconValues[index]) {
                    firstButton.setEnabled(false);
                    secondButton.setEnabled(false);
                    firstButton.setBackground(Color.GREEN);
                    secondButton.setBackground(Color.GREEN);
                } else {
                    Timer timer = new Timer(1000, e1 -> {
                        firstButton.setIcon(null);
                        secondButton.setIcon(null);
                        firstButton = null;
                        secondButton = null;
                    });
                    timer.setRepeats(false);
                    timer.start();
                    firstButton.setBackground(Color.RED);
                    secondButton.setBackground(Color.RED);
                }
            }
        }
    }
}
