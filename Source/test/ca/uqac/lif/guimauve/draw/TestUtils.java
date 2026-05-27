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

import org.junit.Test;

import ca.uqac.lif.guimauve.draw.GeomUtils;

/**
 * Utility methods for unit tests.
 * @author Sylvain Hallé
 */
public class TestUtils
{
	@Test
	public void dummyTest()
	{
		// This test is here to make sure that the test suite runs even if no
		// actual tests are implemented yet.
	}
	
	/**
	 * Asserts that two affine transforms are the same.
	 * @param t1 The first transform
	 * @param t2 The second transform
	 */
	public static void assertSame(AffineTransform t1, AffineTransform t2)
	{
		if (!GeomUtils.same(t1, t2))
		{
			throw new AssertionError("Expected " + t1 + " but got " + t2);
		}
	}
	
	/**
	 * Asserts that two points are the same.
	 * @param p1 The first point
	 * @param p2 The second point
	 */
	public static void assertSame(Point2D p1, Point2D p2)
	{
		if (!GeomUtils.same(p1, p2))
		{
			throw new AssertionError("Expected " + p1 + " but got " + p2);
		}
	}
	
	
}
