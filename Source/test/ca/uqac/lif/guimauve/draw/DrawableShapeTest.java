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

import static org.junit.Assert.*;

import java.awt.geom.Ellipse2D;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

import org.junit.Test;

import ca.uqac.lif.guimauve.draw.Drawable;
import ca.uqac.lif.guimauve.draw.DrawableShape;

/**
 * Unit tests for {@link DrawableShape}.
 */
public class DrawableShapeTest
{
	@Test
	public void testInside1()
	{
		Rectangle2D r = new Rectangle2D.Double(0, 0, 10, 10);
		DrawableShape s = new DrawableShape(r);
		assertTrue(s.isInside(new java.awt.Point(5, 5)));
		assertFalse(s.isInside(new java.awt.Point(15, 5)));
	}

	@Test
	public void testInside2()
	{
		Ellipse2D e = new Ellipse2D.Double(0, 0, 10, 10);
		DrawableShape s = new DrawableShape(e);
		assertTrue(s.isInside(new java.awt.Point(5, 5)));
		assertFalse(s.isInside(new java.awt.Point(15, 5)));
		assertFalse(s.isInside(new java.awt.Point(0, 0)));
	}

	@Test
	public void testAnchors()
	{		
		Rectangle2D r = new Rectangle2D.Float(10, 20, 30, 40);
		DrawableShape s = new DrawableShape(r);
		{
			Point2D p = s.getAnchor(Drawable.ANCHOR_TOP_LEFT);
			assertEquals(0, p.getX(), 0.001);
			assertEquals(0, p.getY(), 0.001);
		}
		{
			Point2D p = s.getAnchor(Drawable.ANCHOR_TOP_CENTER);
			assertEquals(15, p.getX(), 0.001);
			assertEquals(0, p.getY(), 0.001);
		}
		{
			Point2D p = s.getAnchor(Drawable.ANCHOR_TOP_RIGHT);
			assertEquals(30, p.getX(), 0.001);
			assertEquals(0, p.getY(), 0.001);
		}
		{
			Point2D p = s.getAnchor(Drawable.ANCHOR_CENTER_LEFT);
			assertEquals(0, p.getX(), 0.001);
			assertEquals(20, p.getY(), 0.001);
		}
		{
			Point2D p = s.getAnchor(Drawable.ANCHOR_CENTER);
			assertEquals(15, p.getX(), 0.001);
			assertEquals(20, p.getY(), 0.001);
		}
		{
			Point2D p = s.getAnchor(Drawable.ANCHOR_CENTER_RIGHT);
			assertEquals(30, p.getX(), 0.001);
			assertEquals(20, p.getY(), 0.001);
		}
	}
}
