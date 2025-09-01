import javax.swing.*;
import java.awt.*;

public class ScrollableProgram {
    public static void main(String[] args) {
        // Create the JFrame
        JFrame frame = new JFrame("Scrollable Program");
        Font font = new Font("Bookman Old Style", Font.BOLD, 18);
        frame.setSize(400, 300);
        frame.setLocation(500,150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create the JScrollPane
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        // Create the JTextArea
        JTextArea textArea = new JTextArea();
        textArea.setFont(font);
        textArea.setText("Hi sir Jo beke nemen libreha ko Caramel Macchiato U w U");

        // Add the JTextArea to the JScrollPane
        scrollPane.setViewportView(textArea);

        // Add the JScrollPane to the JFrame
        frame.getContentPane().add(scrollPane);

        // Display the JFrame
        frame.setVisible(true);
    }
}