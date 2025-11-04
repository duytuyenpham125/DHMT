package Transformation2D;

import java.awt.*;
import java.awt.geom.Line2D;
import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class HouseTrans extends JFrame {
    private static final long serialVersionUID = 1L;

    MyCanvas canvas;
    JSlider sliderTransX, sliderTransY, sliderRotateTheta,
            sliderRotateX, sliderRotateY, sliderScaleX,
            sliderScaleY, sliderWidth;

    double transX = 0.0, transY = 0.0,
           rotateTheta = 0.0, rotateX = 150, rotateY = 150,
           scaleX = 1.0, scaleY = 1.0;

    float width = 1.0f;

    public HouseTrans() {
        setLayout(new BorderLayout());

        JPanel controlPanel = new JPanel(new GridLayout(3, 3));
        add(controlPanel, BorderLayout.NORTH);

        // Translation
        controlPanel.add(new JLabel("Translate(dx,dy):"));
        sliderTransX = setSlider(controlPanel, JSlider.HORIZONTAL, 0, 300, 150, 100, 50);
        sliderTransY = setSlider(controlPanel, JSlider.HORIZONTAL, 0, 300, 150, 100, 50);

        // Rotation
        controlPanel.add(new JLabel("Rotate(Theta,ox,oy):"));
        sliderRotateTheta = setSlider(controlPanel, JSlider.HORIZONTAL, 0, 360, 0, 90, 45);

        JPanel subPanel = new JPanel(new GridLayout(1, 2));
        sliderRotateX = setSlider(subPanel, JSlider.HORIZONTAL, 0, 300, 150, 150, 50);
        sliderRotateY = setSlider(subPanel, JSlider.HORIZONTAL, 0, 300, 150, 150, 50);
        controlPanel.add(subPanel);

        // Scaling
        controlPanel.add(new JLabel("Scale(sx,sy)x10E-2:"));
        sliderScaleX = setSlider(controlPanel, JSlider.HORIZONTAL, 0, 200, 100, 100, 10);
        sliderScaleY = setSlider(controlPanel, JSlider.HORIZONTAL, 0, 200, 100, 100, 10);

        // Width Control
        JLabel label4 = new JLabel("Width Control:", JLabel.RIGHT);
        sliderWidth = new JSlider(JSlider.HORIZONTAL, 0, 20, 1);
        sliderWidth.setPaintTicks(true);
        sliderWidth.setMajorTickSpacing(5);
        sliderWidth.setMinorTickSpacing(1);
        sliderWidth.setPaintLabels(true);
        sliderWidth.addChangeListener(e -> {
            width = sliderWidth.getValue();
            canvas.repaint();
        });

        JPanel widthPanel = new JPanel(new GridLayout(1, 2));
        widthPanel.add(label4);
        widthPanel.add(sliderWidth);
        add(widthPanel, BorderLayout.SOUTH);

        // Canvas
        canvas = new MyCanvas();
        canvas.setBackground(Color.WHITE);
        add(canvas, BorderLayout.CENTER);
    }

    public JSlider setSlider(JPanel panel, int orientation,
                             int minimumValue, int maximumValue, int initValue,
                             int majorTickSpacing, int minorTickSpacing) {
        JSlider slider = new JSlider(orientation, minimumValue, maximumValue, initValue);
        slider.setPaintTicks(true);
        slider.setMajorTickSpacing(majorTickSpacing);
        slider.setMinorTickSpacing(minorTickSpacing);
        slider.setPaintLabels(true);

        slider.addChangeListener(e -> {
            JSlider tempSlider = (JSlider) e.getSource();
            if (tempSlider.equals(sliderTransX)) {
                transX = sliderTransX.getValue() - 150.0;
            } else if (tempSlider.equals(sliderTransY)) {
                transY = sliderTransY.getValue() - 150.0;
            } else if (tempSlider.equals(sliderRotateTheta)) {
                rotateTheta = sliderRotateTheta.getValue() * Math.PI / 180;
            } else if (tempSlider.equals(sliderRotateX)) {
                rotateX = sliderRotateX.getValue();
            } else if (tempSlider.equals(sliderRotateY)) {
                rotateY = sliderRotateY.getValue();
            } else if (tempSlider.equals(sliderScaleX)) {
                scaleX = Math.max(0.01, sliderScaleX.getValue() / 100.0);
            } else if (tempSlider.equals(sliderScaleY)) {
                scaleY = Math.max(0.01, sliderScaleY.getValue() / 100.0);
            }
            canvas.repaint();
        });

        panel.add(slider);
        return slider;
    }

    class MyCanvas extends Canvas {
        private static final long serialVersionUID = 1L;

        public void paint(Graphics g) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.translate(transX, transY);
            g2d.rotate(rotateTheta, rotateX, rotateY);
            g2d.scale(scaleX, scaleY);
            g2d.setStroke(new BasicStroke(width));
            g2d.setColor(Color.BLUE);
            drawHome(g2d);
        }

        public void drawHome(Graphics2D g2d) {
            Line2D[] lines = {
                new Line2D.Float(100, 200, 200, 200),
                new Line2D.Float(100, 200, 100, 100),
                new Line2D.Float(100, 100, 150, 50),
                new Line2D.Float(150, 50, 200, 100),
                new Line2D.Float(200, 100, 200, 200),
                new Line2D.Float(140, 200, 140, 150),
                new Line2D.Float(140, 150, 160, 150),
                new Line2D.Float(160, 150, 160, 200)
            };
            for (Line2D line : lines) g2d.draw(line);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            HouseTrans frame = new HouseTrans();
            frame.setTitle("House Transformation");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(700, 550);
            frame.setVisible(true);
        });
    }
}
