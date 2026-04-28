import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;
import java.util.Random;

public class AbstractArtDemo extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        Random rand = new Random();

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2d.setColor(new Color(20, 20, 30));
        g2d.fillRect(0, 0, getWidth(), getHeight());

        for (int i = 0; i < 40; i++) {
            int x = rand.nextInt(getWidth());
            int y = rand.nextInt(getHeight());
            int width = rand.nextInt(200);
            int height = rand.nextInt(200);

            Color randomColor = new Color(rand.nextInt(256), rand.nextInt(256), rand.nextInt(256), 150);
            g2d.setColor(randomColor);

            int shapeType = rand.nextInt(3);
            if (shapeType == 0) {
                g2d.fill(new Ellipse2D.Double(x, y, width, width));
            } else if (shapeType == 1) {
                g2d.setStroke(new BasicStroke(rand.nextInt(5)));
                g2d.draw(new Line2D.Double(x, y, x + width, y + height));
            } else {
                AffineTransform old = g2d.getTransform();
                g2d.rotate(Math.toRadians(rand.nextInt(360)), x, y);
                g2d.fillRect(x, y, width, height);
                g2d.setTransform(old);
            }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Extra Credit: Abstract Digital Art");
        frame.add(new AbstractArtDemo());
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}