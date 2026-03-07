package chaikin;

import java.awt.*;
import java.util.List;

public class Draw {

    public static void drawPoints(Graphics g, List<Point> pts) {
        for (Point p : pts) {

            g.setColor(Color.BLACK);
            g.fillOval(p.x - 4, p.y - 4, 8, 8);
            g.setColor(Color.WHITE);
            g.drawOval(p.x - 4, p.y - 4, 8, 8);
        }
    }

    public static void drawLines(Graphics g, List<Point> pts) {
        g.setColor(Color.CYAN);

        if (pts.size() == 2) {
            g.drawLine(pts.get(0).x, pts.get(0).y, pts.get(1).x, pts.get(1).y);
        } else if (pts.size() > 2) {
            for (int i = 0; i < pts.size() - 1; i++) {
                Point p1 = pts.get(i);
                Point p2 = pts.get(i + 1);
                g.drawLine(p1.x, p1.y, p2.x, p2.y);
            }
        }
    }
}
