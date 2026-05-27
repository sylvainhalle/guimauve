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

import org.junit.Test;

/**
 * Unit tests for {@link Grid}. 
 */
public class GridTest
{
	@Test
	public void test1()
	{
		Grid g = new Grid(new Point2D.Float(5, 5));
		{
			Point2D snapped = g.snap(new Point2D.Float(2, 2));
			TestUtils.assertSame(new Point2D.Float(0, 0), snapped);
		}
	}
	
	@Test
	public void test2()
	{
		Grid g = new Grid(new Point2D.Float(5, 5));
		{
			Point2D snapped = g.snap(new Point2D.Float(2, 8));
			TestUtils.assertSame(new Point2D.Float(0, 10), snapped);
		}
	}
	
	@Test
	public void test3()
	{
		Grid g = new Grid(new Point2D.Float(5, 5));
		{
			Point2D snapped = g.snap(new Point2D.Float(8.5f, 2));
			TestUtils.assertSame(new Point2D.Float(10, 0), snapped);
		}
	}
	
	@Test(expected = IllegalArgumentException.class)
	public void test4()
	{
		new Grid(new Point2D.Float(5.5f, 5));
	}
	
	@Test(expected = IllegalArgumentException.class)
	public void test5()
	{
		new Grid(new Point2D.Float(-5, 5));
	}
}
