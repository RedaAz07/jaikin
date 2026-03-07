import javax.swing.JFrame;
import chaikin.Panel;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Jaikin");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new Panel());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}