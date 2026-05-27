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

/**
 * A point that cannot be modified after it is created.
 * @author Sylvain Hallé
 */
public class ImmutablePoint2D extends Point2D
{
	/**
	 * Returns an immutable point with the same coordinates as the given point.
	 * If the given point is already an instance of {@link ImmutablePoint2D},
	 * it is returned as is. Otherwise, a new immutable point is created with
	 * the same coordinates as the given point and returned.
	 * @param p The point to convert to an immutable point
	 * @return An immutable point with the same coordinates as the given point
	 */
	public static ImmutablePoint2D getPoint(Point2D p)
	{
		if (p instanceof ImmutablePoint2D)
		{
			return (ImmutablePoint2D) p;
		}
		else
		{
			return new ImmutablePoint2D(p);
		}
	}
	
	/*@ non_null @*/ private final Point2D m_point;
	
	/**
	 * Creates a new immutable point with the same coordinates as the given point.
	 * @param p The point to copy
	 */
	private ImmutablePoint2D(Point2D p)
	{
		super();
		m_point = new Point2D.Float((float) p.getX(), (float) p.getY());
	}

	@Override
	public double getX()
	{
		return m_point.getX();
	}

	@Override
	public double getY()
	{
		return m_point.getY();
	}

	@Override
	public void setLocation(double x, double y)
	{
		throw new UnsupportedOperationException("This point is immutable");
	}
	
	@Override
	public String toString()
	{
		return String.format("(%.2f, %.2f)", getX(), getY());
	}
}
