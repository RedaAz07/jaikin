package chaikin;

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

public class Chaikin {
    public static List<Point> smooth(List<Point> pts) {
        if (pts == null || pts.isEmpty()) {
            return new ArrayList<>();
        }
        if (pts.size() == 1) {
            return new ArrayList<>(pts);
        }

        List<Point> newPoints = new ArrayList<>();
        newPoints.add(pts.get(0));
        for (int i = 0; i < pts.size() - 1; i++) {
            Point p0 = pts.get(i);
            Point p1 = pts.get(i + 1);

            int qx = (int) (0.75 * p0.x + 0.25 * p1.x);
            int qy = (int) (0.75 * p0.y + 0.25 * p1.y);
            int rx = (int) (0.25 * p0.x + 0.75 * p1.x);
            int ry = (int) (0.25 * p0.y + 0.75 * p1.y);

            newPoints.add(new Point(qx, qy));
            newPoints.add(new Point(rx, ry));
        }
        newPoints.add(pts.get(pts.size() - 1));
        return newPoints;
    }
}
