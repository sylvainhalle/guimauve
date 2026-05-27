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

import java.awt.Shape;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

/**
 * A {@link Drawable} that wraps a {@link Shape}.
 * @author Sylvain Hallé
 */
public class DrawableShape implements Drawable
{
	/**
	 * The shape to draw.
	 */
	protected Shape m_shape;
	
	/**
	 * Creates a new drawable shape.
	 * @param s The shape to draw
	 */
	public DrawableShape(Shape s)
	{
		m_shape = s;
	}

	@Override
	public void draw(Easel g)
	{
		g.draw(m_shape);
	}

	@Override
	public boolean isInside(Point2D p)
	{
		return m_shape.contains(p);
	}

	@Override
	public ImmutablePoint2D size()
	{
		Rectangle2D bounds = m_shape.getBounds2D();
		return ImmutablePoint2D.getPoint(new Point2D.Float((float) bounds.getWidth(), (float) bounds.getHeight()));
	}
}
