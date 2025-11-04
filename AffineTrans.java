package Transformation2D;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Rectangle;
import java.awt.RenderingHints;

import javax.swing.JFrame;
import javax.swing.JPanel;

import java.awt.geom.AffineTransform;

public class AffineTrans extends JFrame {
	
	private static final long serialVersionUID=1L;
	
	public AffineTrans() {
		setLayout(new GridLayout(2,3,20,25));
		add(new Transl());
	}
	
	
	private class CPanel extends JPanel{
		private static final long serialVersionUID=1L;
		protected Graphics2D g2d;
		protected int w,h;
		
		
		protected void paintComponent(Graphics g) {
			super.paintComponents(g);
			g2d=(Graphics2D)g;
			g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
								 RenderingHints.VALUE_ANTIALIAS_ON);
			w=getSize().width;
			h=getSize().height;
			
		}
	}
	
	public class Transl extends JPanel{
		private static final long serialVersionUID=1L;
		protected void paintComponent(Graphics g) {
			super.paintComponents(g);
			Graphics2D g2d=(Graphics2D)g;
			
			g2d.setColor(Color.red);
			g2d.fillRect(20, 20, 80, 50);
			
			
			//TinhTien
			g2d.translate(150, 50);
			g2d.fillRect(20, 20, 80, 50);
			g2d.drawString("TinhTien", 20, 15);
			
			g2d.translate(180, 20);
			
			//Quay
			g2d.rotate(Math.PI/4);
			g2d.fillRect(20, -30, 80, 50);
			g2d.drawString("Rotation", 20, -35);
			
			//TiLe
			AffineTransform tx1=new AffineTransform();
			g2d.setColor(Color.blue);
			tx1.translate(450, 22);
			
			tx1.scale(0.5, 0.5);
			
			g2d.setTransform(tx1);
			g2d.fillRect(0, 0, 80, 50);
			
			AffineTransform tx2= new AffineTransform();
			tx2.translate(500, 20);
			tx2.scale(1.5, 1.5);
			
			g2d.setTransform(tx2);
			g2d.fillRect(0, 0, 80, 50);
			g2d.drawString("TiLe", 80, 50);
			
			//BienDang
			
			AffineTransform tx3= new AffineTransform();
			tx3.translate(20, 190);
			
			g2d.setTransform(tx3);
			g2d.setPaint(Color.green);
			g2d.drawRect(0, 0, 160, 50);
			
			AffineTransform tx4= new AffineTransform();
			tx4.translate(20, 190);
			tx4.shear(0, 1);
			
			g2d.setTransform(tx4);
			g2d.setPaint(Color.blue);
			
			g2d.draw(new Rectangle(0,0,80,50));
			
			AffineTransform tx5= new AffineTransform();
			tx5.translate(101, 110);
			tx5.shear(0, 1);
			
			g2d.setTransform(tx5);
			g2d.setPaint(Color.red);
			g2d.drawRect(0, 0, 80, 50);
			g2d.drawString("BienDang", 90, 50);
			g2d.dispose();
			
			
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AffineTrans frame = new AffineTrans();
		frame.setTitle("Java 2D Shapes Demo");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(680,680);
		frame.setVisible(true);
		
	}

}










