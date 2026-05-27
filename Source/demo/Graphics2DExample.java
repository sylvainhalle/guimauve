import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagLayout;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;

import javax.swing.JFrame;

import ca.uqac.lif.guimauve.draw.DrawableShape;
import ca.uqac.lif.guimauve.draw.Easel;
import ca.uqac.lif.guimauve.draw.FlexibleCompositeShape;

public class Graphics2DExample extends JFrame 
{
		private static final long serialVersionUID = 1L;

		public Graphics2DExample() 
		{
				super("Graphics2D Example");
				setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				setSize(400, 400);
				setVisible(true);
		}
		
		public void paint(Graphics g) 
		{
				super.paint(g);
				Graphics2D g2d = (Graphics2D) g;
				Easel easel = new Easel(g2d);
				easel.push(AffineTransform.getTranslateInstance(4, 32));
				DrawableShape shape = new DrawableShape(new Rectangle2D.Float(0, 0, 100, 100));
				FlexibleCompositeShape composite = new FlexibleCompositeShape();
				composite.add(new DrawableShape(new Rectangle2D.Float(0, 0, 50, 50)), AffineTransform.getTranslateInstance(50, 50));
				composite.draw(easel);
		}

		public static void main(String[] args) 
		{
				JFrame frame = new Graphics2DExample();
		}
}