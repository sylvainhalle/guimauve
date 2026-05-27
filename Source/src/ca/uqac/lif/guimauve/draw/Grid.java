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

public class Grid
{
	/**
	 * The location of grid points, horizontally and vertically.
	 */
	/*@ non_null @*/ protected final Point2D m_dimensions;
	
	/**
	 * Creates a new grid.
	 * @param dimensions The location of grid points, horizontally and vertically.
	 * Must be positive integers.
	 */
	public Grid(/*@ non_null @*/ Point2D dimensions)
	{
		super();
		if (dimensions.getX() <= 0 || dimensions.getY() <= 0)
		{
			throw new IllegalArgumentException("Grid dimensions must be positive");
		}
		if (dimensions.getX() != (int) dimensions.getX() || dimensions.getY() != (int) dimensions.getY())
		{
			throw new IllegalArgumentException("Grid dimensions must be integers");
		}
		m_dimensions = ImmutablePoint2D.getPoint(dimensions);
	}
	
	/**
	 * Gets the location of the grid point closest to a given point.
	 * @param p The point
	 * @return The closest grid point
	 */
	public Point2D snap(Point2D p)
	{
		float x = (float) (Math.round(p.getX() / m_dimensions.getX()) * m_dimensions.getX());
		float y = (float) (Math.round(p.getY() / m_dimensions.getY()) * m_dimensions.getY());
		return new Point2D.Float(x, y);
	}
}
