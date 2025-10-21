package baitap;
import javax.swing.*;
import java.awt.*;

public class BresRetanglebyGPT extends JPanel {
    private static final long serialVersionUID = 1L;
    private static final int WIDTH = 600;
    private static final int HEIGHT = 600;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Toa độ và kích thước hình chữ nhật
        int x0 = 200, y0 = 200;
        int w = 200, h = 300;

        // Tô màu bên trong bằng các dòng ngang
        g.setColor(Color.CYAN);  // Màu tô trong
        for (int y = y0 + 1; y < y0 + h; y++) {
            drawLine(g, x0 + 1, y, x0 + w - 1, y);
        }

        // Vẽ viền hình chữ nhật bằng Bresenham
        g.setColor(Color.BLACK); // Màu viền
        drawLine(g, x0, y0, x0 + w, y0); // Top
        drawLine(g, x0 + w, y0, x0 + w, y0 + h); // Right
        drawLine(g, x0 + w, y0 + h, x0, y0 + h); // Bottom
        drawLine(g, x0, y0 + h, x0, y0); // Left
    }

    // Thuật toán Bresenham vẽ đường thẳng
    private void drawLine(Graphics g, int x0, int y0, int x1, int y1) {
        int dx = Math.abs(x1 - x0);
        int dy = Math.abs(y1 - y0);
        int sx = x0 < x1 ? 1 : -1;
        int sy = y0 < y1 ? 1 : -1;
        int err = dx - dy;

        while (true) {
            g.drawLine(x0, y0, x0, y0); // Vẽ điểm ảnh

            if (x0 == x1 && y0 == y1) break;

            int e2 = 2 * err;
            if (e2 > -dy) {
                err -= dy;
                x0 += sx;
            }
            if (e2 < dx) {
                err += dx;
                y0 += sy;
            }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Bresenham Rectangle with Fill");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.add(new BresRetanglebyGPT());
        frame.setVisible(true);
    }
}
