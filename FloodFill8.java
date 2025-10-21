package baitap;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class FloodFill8 extends JPanel implements MouseListener {

    private static final long serialVersionUID = 1L;
    private BufferedImage image;
    private Graphics2D g2;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Seed 8-Fill");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        FloodFill8 fill = new FloodFill8();

        frame.add(fill);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public FloodFill8() {
        image = new BufferedImage(500, 500, BufferedImage.TYPE_INT_RGB);
        setPreferredSize(new Dimension(image.getWidth(), image.getHeight()));
        setMinimumSize(getPreferredSize());

        // Tô nền cho BufferedImage (toàn bộ ảnh)
        g2 = image.createGraphics();
        g2.setColor(Color.BLACK);
        g2.fillRect(0, 0, image.getWidth(), image.getHeight());

        // Tô màu nền bên trong hình chữ nhật
        g2.setColor(Color.YELLOW);
        g2.fillRect(100, 100, 100, 100);

        // Vẽ viền màu đỏ cho hình chữ nhật
        g2.setColor(Color.RED);
        g2.drawRect(100, 100, 100, 100);

        setBackground(Color.LIGHT_GRAY);
        setOpaque(true);

        addMouseListener(this);
    }


    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(image, 0, 0, null); // vẽ image tại vị trí (0,0)
    }

    public void FloodFill(int seedX, int seedY, int rgb) {
        if (seedX < 0 || seedX >= image.getWidth() || seedY < 0 || seedY >= image.getHeight()) {
            return; // tránh lỗi ra ngoài vùng ảnh
        }

        if (image.getRGB(seedX, seedY) != rgb) { // nếu màu tại điểm khác màu cũ
            // thay bằng màu mới
            image.setRGB(seedX, seedY, Color.GREEN.getRGB()); // tô màu xanh lá

            repaint(); // gọi repaint để cập nhật hình

            // 8 hướng lân cận
            FloodFill(seedX - 1, seedY - 1, rgb);
            FloodFill(seedX - 1, seedY, rgb);
            FloodFill(seedX - 1, seedY + 1, rgb);
            FloodFill(seedX, seedY - 1, rgb);
            FloodFill(seedX, seedY + 1, rgb);
            FloodFill(seedX + 1, seedY - 1, rgb);
            FloodFill(seedX + 1, seedY, rgb);
            FloodFill(seedX + 1, seedY + 1, rgb);
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        FloodFill(e.getX(), e.getY(), image.getRGB(e.getX(), e.getY()));
    }

    @Override
    public void mousePressed(MouseEvent e) { }

    @Override
    public void mouseReleased(MouseEvent e) { }

    @Override
    public void mouseEntered(MouseEvent e) { }

    @Override
    public void mouseExited(MouseEvent e) { }
}
