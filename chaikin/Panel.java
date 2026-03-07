package chaikin;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class Panel extends JPanel implements MouseListener, KeyListener, MouseMotionListener {

    private final List<Point> controlPoints = new ArrayList<>();
    private List<Point> currentPoints = new ArrayList<>();
    private int step = 0;
    private final int maxSteps = 7;
    private boolean animating = false;
    private Timer timer;
    private Point hoverPoint = null;

    public Panel() {
        setPreferredSize(new Dimension(800, 600));
        setBackground(Color.BLACK);
        addMouseListener(this);
        addMouseMotionListener(this);
        setFocusable(true);
        addKeyListener(this);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Draw.drawPoints(g, controlPoints);

        if (animating) {
            Draw.drawLines(g, currentPoints);
        }

        if (!animating && hoverPoint != null && !controlPoints.isEmpty()) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setColor(new Color(255, 255, 255, 80));
            float[] dash = { 6f, 4f };
            g2d.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_BUTT,
                    BasicStroke.JOIN_MITER, 10f, dash, 0f));
            Point last = controlPoints.get(controlPoints.size() - 1);
            g2d.drawLine(last.x, last.y, hoverPoint.x, hoverPoint.y);
        }

        drawInfoBox(g);
    }

    private void drawInfoBox(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        String hint = animating ? "Running..." : "Click to add points";
        String[] lines = {
                "CONTROLS",
                "Enter : Start animation",
                "Esc    : Exit",
                "C       : Clear all",
                "",
                "STATUS",
                "Points   : " + controlPoints.size(),
                "Frames : " + (animating ? "Step " + step + "/" + maxSteps : "Stopped"),
                hint
        };

        FontMetrics fm = g2d.getFontMetrics();
        int padding = 10;
        int lineHeight = fm.getHeight();
        int maxWidth = 0;
        for (String line : lines) {
            maxWidth = Math.max(maxWidth, fm.stringWidth(line));
        }
        int boxWidth = maxWidth + padding * 2;
        int boxHeight = lines.length * lineHeight + padding * 2;
        int boxX = 10, boxY = 10;

        g2d.setColor(new Color(0, 0, 0, 180));
        g2d.fillRect(boxX, boxY, boxWidth, boxHeight);

        g2d.setColor(Color.CYAN);
        g2d.setStroke(new BasicStroke(2));
        g2d.drawRect(boxX, boxY, boxWidth, boxHeight);

        g2d.setColor(Color.WHITE);
        int textY = boxY + padding + fm.getAscent();
        for (String line : lines) {
            g2d.drawString(line, boxX + padding, textY);
            textY += lineHeight;
        }
    }

    private void startAnimation() {}

    @Override
    public void mousePressed(MouseEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {}
    
    @Override
    public void mouseMoved(MouseEvent e) {}
    
    @Override
    public void mouseExited(MouseEvent e) {}
    
    public void mouseEntered(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseClicked(MouseEvent e) {}
    public void mouseDragged(MouseEvent e) {}
    public void keyTyped(KeyEvent e) {}
    public void keyReleased(KeyEvent e) {}
}
