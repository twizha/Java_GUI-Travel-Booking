import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;
public class shape extends JPanel {
    public void paintComponent(Graphics d) {
        super.paintComponent(d);

        this.setBackground(Color.decode("#E1E5F1"));

//ear
        d.setColor(Color.GRAY);
        d.drawOval(50, 100, 200, 210);
        d.fillOval(50, 100, 200, 210);

        d.setColor(Color.pink);
        d.drawOval(60, 110, 180, 190);
        d.fillOval(60, 110, 180, 190);

        d.setColor(Color.GRAY);
        d.drawOval(335, 100, 200, 210);
        d.fillOval(335, 100, 200, 210);

        d.setColor(Color.pink);
        d.drawOval(345, 110, 180, 190);
        d.fillOval(345, 110, 180, 190);
//faceshape
        d.setColor(Color.gray);
        d.drawRoundRect(170, 160, 240, 150, 50, 50);
        d.fillRoundRect(170, 160, 240, 150, 50, 50);

        d.setColor(Color.gray);
        d.drawRoundRect(170, 100, 240, 150, 50, 50);
        d.fillRoundRect(170, 100, 240, 150, 50, 50);
//eye
        d.setColor(Color.white);
        d.drawRoundRect(250, 160, 50, 80, 20, 30);
        d.fillRoundRect(250, 160, 50, 80, 20, 30);

        d.setColor(Color.BLACK);
        d.drawRoundRect(260, 160, 40, 70, 20, 30);
        d.fillRoundRect(260, 160, 40, 70, 20, 30);

        d.setColor(Color.white);
        d.drawRoundRect(310, 160, 50, 80, 20, 30);
        d.fillRoundRect(310, 160, 50, 80, 20, 30);

        d.setColor(Color.BLACK);
        d.drawRoundRect(320, 160, 40, 70, 20, 30);
        d.fillRoundRect(320, 160, 40, 70, 20, 30);
//trunk
        d.setColor(Color.gray);
        d.drawRoundRect(380, 240, 120, 70, 20, 30);
        d.fillRoundRect(380, 240, 120, 70, 20, 30);

        d.setColor(Color.gray);
        d.drawRoundRect(430, 240, 70, 140, 20, 30);
        d.fillRoundRect(430, 240, 70, 140, 20, 30);

        d.setColor(Color.gray);
        d.drawRoundRect(460, 310, 120, 70, 20, 30);
        d.fillRoundRect(460, 310, 120, 70, 20, 30);

//trunk nose
        d.setColor(Color.PINK);
        d.drawRoundRect(515, 315, 61, 60, 20, 30);
        d.fillRoundRect(515, 315, 61, 60, 20, 30);

        d.setColor(Color.decode("#F87D81"));
        d.drawRoundRect(520, 320, 21, 50, 20, 20);
        d.fillRoundRect(520, 320, 21, 50, 20, 20);

        d.setColor(Color.decode("#F87D81"));
        d.drawRoundRect(550, 320, 21, 50, 20, 20);
        d.fillRoundRect(550, 320, 21, 50, 20, 20);
    }
}
