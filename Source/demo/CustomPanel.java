import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;

import javax.swing.JPanel;

import ca.uqac.lif.guimauve.draw.DrawableShape;
import ca.uqac.lif.guimauve.draw.Easel;

class CustomPanel extends JPanel 
{
    private static final long serialVersionUID = 1L;
    
    DrawableShape shape = new DrawableShape(new Rectangle2D.Float(0, 0, 100, 100));
    
    public CustomPanel() 
		{
				super();
				setBackground(Color.RED);
				setSize(400, 400);
		}

		@Override
    protected void paintComponent(Graphics g)
		{
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        Easel easel = new Easel(g2d);
        shape.draw(easel);
    }
}