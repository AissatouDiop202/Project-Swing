import javax.swing.*;
import java.awt.*;

public class AnalogClock extends JComponent implements HourDisplay {

    private int size;
    private int h, m, s;

    public AnalogClock(int size) {
        this.size = size;
        this.setPreferredSize(new Dimension(size, size));
        refreshTime();
    }

    private void refreshTime() {
        h = Horloge.getHour();
        m = Horloge.getMinute();
        s = Horloge.getSecond();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int hgt = getHeight();
        int r = Math.min(w, hgt) / 2 - 10;
        int cx = w / 2;
        int cy = hgt / 2;

        // Fond
        g2.setColor(new Color(187, 210, 225));
        g2.fillOval(cx - r, cy - r, 2*r, 2*r);

        // Bord cadran
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(2f));
        g2.drawOval(cx - r, cy - r, 2*r, 2*r);

        // 12 graduations
        for (int i = 0; i < 12; i++) {
            double angle = Math.PI*2 * i / 12 - Math.PI/2;
            int x1 = cx + (int)((r - 5) * Math.cos(angle));
            int y1 = cy + (int)((r - 5) * Math.sin(angle));
            int x2 = cx + (int)((r - 15) * Math.cos(angle));
            int y2 = cy + (int)((r - 15) * Math.sin(angle));
            g2.drawLine(x1, y1, x2, y2);
        }

        // Angles aiguilles
        double sAngle = 2*Math.PI * s/60 - Math.PI/2;
        double mAngle = 2*Math.PI * (m + s/60.0)/60 - Math.PI/2;
        double hAngle = 2*Math.PI * ((h%12) + m/60.0)/12 - Math.PI/2;

        // Aiguille des heures
        g2.setStroke(new BasicStroke(4f));
        int hx = cx + (int)(r * 0.5 * Math.cos(hAngle));
        int hy = cy + (int)(r * 0.5 * Math.sin(hAngle));
        g2.drawLine(cx, cy, hx, hy);

        // Aiguille des minutes
        g2.setStroke(new BasicStroke(3f));
        int mx = cx + (int)(r * 0.75 * Math.cos(mAngle));
        int my = cy + (int)(r * 0.75 * Math.sin(mAngle));
        g2.drawLine(cx, cy, mx, my);

        // Aiguille des secondes
        g2.setColor(Color.RED);
        g2.setStroke(new BasicStroke(1.5f));
        int sx = cx + (int)(r * 0.85 * Math.cos(sAngle));
        int sy = cy + (int)(r * 0.85 * Math.sin(sAngle));
        g2.drawLine(cx, cy, sx, sy);

        g2.dispose();
    }

    @Override
    public Component getComponent() {
        return this;
    }

    @Override
    public void oneSecondMore() {
        refreshTime();
        repaint();
    }
}
