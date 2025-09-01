import java.awt.Color;
import javax.swing.JFrame;
public class shaperun {
    public static void main(String[] args){
        JFrame frame = new JFrame ("EWEPHANT UWU");

        shape shaperun = new shape();

        shaperun.setBackground(Color.decode("#E1E5F1"));
        frame.add(shaperun);
        frame.setSize(660,500);
        frame.setLocation(400,150);
        frame.setVisible(true);
    }
}
