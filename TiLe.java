package Transformation2D;

import java.awt.Color;
import java.awt.Graphics;

import javax.swing.JFrame;
import javax.swing.JPanel;



public class TiLe extends JFrame {
	
	private static final long serialVersionUID=1L;
	public TiLe() {
		add(new PolygonPanel());
	}
	private class PolygonPanel extends JPanel{
		private static final long serialVersionUID=1L;
		protected void paintComponent(Graphics g) {
			super.paintComponents(g);
			g.setColor(Color.RED);
			
			g.drawLine(100, 150, 100,250);
			g.drawLine(100, 150, 250,250);
			g.drawLine(100, 250, 250,250);
			
			int a[][]=new int[3][3];
			int b[][]=new int[3][3];
			int c[][]=new int[3][3];
			
			int i,j,k;
			
			a[0][0]=2;
			a[0][1]=0;
			a[0][2]=0;
			
			a[1][0]=0;
			a[1][1]=2;
			a[1][2]=0;
			
			a[2][0]=0;
			a[2][1]=0;
			a[2][2]=1;
			
			b[0][0]=100;
			b[0][1]=100;
			b[0][2]=250;

			b[1][0]=150;
			b[1][1]=250;
			b[1][2]=250;

			b[2][0]=1;
			b[2][1]=1;
			b[2][2]=1;
			
			for(i=0;i<3;i++) 
				for(j=0;j<3;j++) {
					c[i][j]=0;
					for(k=0;k<3;k++) {
						c[i][j]=(c[i][j]+(a[i][k]*b[k][j]));
					}
					System.out.println();
				}
				g.drawLine(c[0][0],c[1][0], c[0][1], c[1][1]);
				g.drawLine(c[0][1],c[1][1], c[0][2], c[1][2]);
				g.drawLine(c[0][0],c[1][0], c[0][2], c[1][2]);
			
		}
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TiLe frame = new TiLe();
		frame.setTitle("Bien Doi Ti Le");
		frame.setLocationRelativeTo(null);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(680,680);
		frame.setVisible(true);
		
	}

}

