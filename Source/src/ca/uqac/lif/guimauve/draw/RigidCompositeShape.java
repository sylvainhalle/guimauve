/*
    High-level primitives for GUIMauve, a GUI library for Java
    Copyright (C) 2026 Sylvain Hallé

    This program is free software: you can redistribute it and/or modify
    it under the terms of the GNU Lesser General Public License as published
    by the Free Software Foundation, either version 3 of the License, or
    (at your option) any later version.

    This program is distributed in the hope that it will be useful,
    but WITHOUT ANY WARRANTY; without even the implied warranty of
    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
    GNU Lesser General Public License for more details.

    You should have received a copy of the GNU Lesser General Public License
    along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package ca.uqac.lif.guimauve.draw;

import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

/**
 * A composite shape that does not resize its bounds to fit the size of its content.
 * @author Sylvain Hallé
 */
public class RigidCompositeShape extends CompositeShape implements RigidBounded
{	
	/**
	 * The current size of this composite shape, as a point where the x coordinate is
	 * the width and the y coordinate is the height. This size is fixed and does not
	 * change when new objects are added to the composite shape.
	 */
	/*@ non_null @*/ protected final Point2D m_size;
	
	/**
	 * Creates a new empty rigid composite shape with the given size.
	 * @param size The size of this composite shape, as a point where
	 * the x coordinate is the width and the y coordinate is the height
	 */
	public RigidCompositeShape(Point2D size)
	{
		super();
		m_size = new Point2D.Float((float) size.getX(), (float) size.getY());
	}
	
	/**
	 * Sets the size of this composite shape. The size is given as a point
	 * where the x coordinate is the width and the y coordinate is the height.
	 * @param size The new size of this composite shape
	 */
	@Override
	public void setSize(Point2D size)
	{
		m_size.setLocation(size);
	}

	@Override
	public void draw(Easel g)
	{
		Rectangle2D clip = new Rectangle2D.Float(0, 0, (float) m_size.getX(), (float) m_size.getY());
		g.setClip(clip);
		for (Context c : m_objects)
		{
			g.push(c.getTransform());
			c.getDrawable().draw(g);
			g.pop();
		}
		g.setClip(null);
	}
	
	@Override
	public boolean isInside(Point2D p)
	{
		if (p.getX() < 0 || p.getY() < 0 || p.getX() > m_size.getX() || p.getY() > m_size.getY())
		{
			// Point is outside the rigid bounds of the composite shape
			return false;
		}
		return super.isInside(p);
	}

	@Override
	public ImmutablePoint2D size()
	{
		return ImmutablePoint2D.getPoint(m_size);
	}
}
