package baitap;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Stack;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class FloodFill4 extends JPanel implements MouseListener {

    private static final long serialVersionUID = 1L;
    private static final int WIDTH = 710;
    private static final int HEIGHT = 480;

    private static final Color RED = Color.RED;
    private BufferedImage mImage;
    private ArrayList<MyPoint> mVertices;
    private Boolean mFloodPoint;

    private void clearImage() {
        mVertices.clear();
        Graphics2D graphics2D = mImage.createGraphics();
        graphics2D.setColor(Color.BLACK);
        graphics2D.fillRect(0, 0, WIDTH, HEIGHT);
        repaint();
    }

    FloodFill4() {
        mImage = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_3BYTE_BGR);
        mVertices = new ArrayList<>();
        mFloodPoint = false;
        clearImage(); // tô nền đen ngay khi tạo
        addMouseListener(this);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(mImage, 0, 0, this);
    }

    @Override
    public void mouseClicked(MouseEvent e) {}

    private boolean isInside(int x, int y) {
        boolean result = false;
        int i, j;
        for (i = 0, j = mVertices.size() - 1; i < mVertices.size(); i++) {
            if ((mVertices.get(i).Y > y) != (mVertices.get(j).Y > y) &&
                (x < (mVertices.get(j).X - mVertices.get(i).X) *
                 (y - mVertices.get(i).Y) / (mVertices.get(j).Y - mVertices.get(i).Y)
                 + mVertices.get(i).X)) {
                result = !result;
            }
            j = i;
        }
        return result;
    }

    private void drawPolygon() {
        if (mVertices.size() >= 3) {
            int totalVertices = mVertices.size();
            Graphics2D graphics2D = mImage.createGraphics();
            graphics2D.setColor(Color.RED);

            for (int i = 0; i < totalVertices - 1; i++) {
                MyPoint current = mVertices.get(i);
                MyPoint next = mVertices.get(i + 1);
                graphics2D.drawLine(current.X, current.Y, next.X, next.Y);
            }

            MyPoint first = mVertices.get(0);
            MyPoint last = mVertices.get(totalVertices - 1);
            graphics2D.drawLine(first.X, first.Y, last.X, last.Y);

            repaint();
        }
    }

    private void drawPoint() {
        if (mVertices.size() >= 1) {
            int totalVertices = mVertices.size();
            Graphics2D graphics2D = mImage.createGraphics();
            graphics2D.setColor(Color.RED);

            for (int i = 0; i < totalVertices; i++) {
                MyPoint current = mVertices.get(i);
                graphics2D.fillOval(current.X, current.Y, 5, 5);
            }

            repaint();
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (e.getButton() == MouseEvent.BUTTON1) {
            System.out.println("Adding point = " + e.getX() + " " + e.getY());
            mVertices.add(new MyPoint(e.getX(), e.getY()));
            drawPoint();
            mFloodPoint = true;
        } else if (e.getButton() == MouseEvent.BUTTON3) {
            if (!mFloodPoint) {
                System.out.println("Drawing polygon");
                drawPolygon();
                mFloodPoint = true;
            } else {
                System.out.println("Filling polygon");
                floodFill(e.getX(), e.getY(), Color.YELLOW);
                mFloodPoint = false;
            }
        } else if (e.getButton() == MouseEvent.BUTTON2) {
            clearImage();
        }
    }

    private void floodFill(int x, int y, Color fillColor) {
        Stack<MyPoint> callStack = new Stack<>();
        callStack.add(new MyPoint(x, y));

        while (!callStack.isEmpty()) {
            MyPoint point = callStack.pop();

            if (point.X >= 0 && point.X < WIDTH && point.Y >= 0 && point.Y < HEIGHT) {
                if (isInside(point.X, point.Y)) {
                    if (mImage.getRGB(point.X, point.Y) != fillColor.getRGB()) {
                        mImage.setRGB(point.X, point.Y, fillColor.getRGB());

                        callStack.add(new MyPoint(point.X + 1, point.Y));
                        callStack.add(new MyPoint(point.X - 1, point.Y));
                        callStack.add(new MyPoint(point.X, point.Y + 1));
                        callStack.add(new MyPoint(point.X, point.Y - 1));
                    }
                }
            }
        }
        repaint();
    }

    @Override
    public void mouseReleased(MouseEvent e) {}

    @Override
    public void mouseEntered(MouseEvent e) {}

    @Override
    public void mouseExited(MouseEvent e) {}

    // Đổi tên lớp Point thành MyPoint
    class MyPoint {
        int X, Y;

        MyPoint(int X, int Y) {
            this.X = X;
            this.Y = Y;
        }

        @Override
        public String toString() {
            return "(" + X + ", " + Y + ")";
        }
    }

    public static void main(String[] args) {
        FloodFill4 app = new FloodFill4();
        JFrame jFrame = new JFrame();
        jFrame.setSize(720, 480);
        jFrame.setTitle("Seed 4-Fill");
        jFrame.setBackground(Color.BLUE);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jFrame.add(app);
        jFrame.setVisible(true);
    }
}
