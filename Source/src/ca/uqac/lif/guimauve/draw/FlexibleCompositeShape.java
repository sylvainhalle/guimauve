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

import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;

/**
 * A composite shape that resizes its bounds to fit the size of its content.
 * @author Sylvain Hallé
 */
public class FlexibleCompositeShape extends CompositeShape
{
	/**
	 * Creates a new empty flexible composite shape.
	 */
	public FlexibleCompositeShape()
	{
		super();
	}
	
	@Override
	public void draw(Easel g)
	{
		for (Context c : m_objects)
		{
			g.push(c.getTransform());
			c.getDrawable().draw(g);
			g.pop();
		}
	}
	
	@Override
	public ImmutablePoint2D size()
	{
		double maxX = 0;
		double maxY = 0;
		for (Context c : m_objects)
		{
			Point2D s = c.getDrawable().size();
			AffineTransform t = c.getTransform();
			Point2D transformed_size = GeomUtils.convertTo(s, t);
			maxX = Math.max(maxX, transformed_size.getX());
			maxY = Math.max(maxY, transformed_size.getY());
		}
		return ImmutablePoint2D.getPoint(new Point2D.Float((float) maxX, (float) maxY));
	}
}
