package Animations;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import javax.swing.*;

public class RollingBall extends JFrame {
    private static final long serialVersionUID = 1L;

    public RollingBall() {
        double r = 30;
        double tx = 5;
        int delay = 100;
        add(new RollingBallPanel(r, tx, delay));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            RollingBall frame = new RollingBall();
            frame.setTitle("Rolling Ball");
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(280, 170);
            frame.setVisible(true);
        });
    }

    class RollingBallPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        private double m_r, m_yc, m_tx;
        private AffineTransform m_totalTF;
        private AffineTransform m_singleTranslate;
        private AffineTransform m_accuTranslate;
        private AffineTransform m_singleRot;
        private AffineTransform m_accuRot;

        public RollingBallPanel(double r, double tx, int delay) {
            this.m_r = r;
            this.m_tx = tx;
            this.m_yc = 80;

            // Initialize transforms
            m_singleRot = new AffineTransform();
            m_singleTranslate = new AffineTransform();
            m_accuRot = new AffineTransform();
            m_accuTranslate = new AffineTransform();
            m_totalTF = new AffineTransform();

            // Set per-frame rotation and translation
            m_singleRot.setToRotation(-m_tx / m_r);
            m_singleTranslate.setToTranslation(m_tx, 0);

            // Timer for animation
            Timer timer = new Timer(delay, new TimerListener());
            timer.start();
        }

        @Override
        public void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2.translate(-m_r, m_yc);
            g2.scale(1, -1);

            // Draw the rolling ball (with a small hole to visualize rotation)
            Shape ball = new Ellipse2D.Double(-m_r, -m_r, 2 * m_r, 2 * m_r);
            double rHole = 4;
            Shape hole = new Ellipse2D.Double(-rHole, -(m_r - rHole), 2 * rHole, 2 * rHole);

            Area ballA = new Area(ball);
            Area holeA = new Area(hole);
            ballA.exclusiveOr(holeA);
            Shape Ball = m_totalTF.createTransformedShape(ballA);

            g2.setColor(Color.BLUE);
            g2.fill(Ball);

            // Draw rolling path
            g2.setColor(Color.BLACK);
            Line2D path = new Line2D.Double(0, -m_r, getWidth() + m_r, -m_r);
            g2.draw(path);
        }

        class TimerListener implements ActionListener {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Update transforms
                m_accuTranslate.preConcatenate(m_singleTranslate);
                m_accuRot.preConcatenate(m_singleRot);

                m_totalTF.setTransform(m_accuTranslate);
                m_totalTF.concatenate(m_accuRot);

                // Reset when ball goes off screen
                if (m_totalTF.getTranslateX() > getWidth() + 2 * m_r) {
                    m_accuTranslate.setToIdentity();
                    m_accuRot.setToIdentity();
                    m_totalTF.setToIdentity();
                }

                repaint();
            }
        }
    }
}
