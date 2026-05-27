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

import java.awt.Point;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.util.Stack;

import org.junit.Test;

import ca.uqac.lif.guimauve.draw.CompositeShape;
import ca.uqac.lif.guimauve.draw.Drawable;
import ca.uqac.lif.guimauve.draw.DrawableShape;
import ca.uqac.lif.guimauve.draw.FlexibleCompositeShape;

/**
 * Unit tests for {@link CompositeShape}.
 */
public class FlexibleCompositeShapeTest
{

	@Test
	public void testInside1()
	{
		Rectangle2D r1 = new Rectangle2D.Double(0, 0, 10, 10);
		Rectangle2D r2 = new Rectangle2D.Double(0, 0, 5, 5);
		CompositeShape s = new FlexibleCompositeShape();
		s.add(new DrawableShape(r1));
		s.add(new DrawableShape(r2));
		assertTrue(s.isInside(new Point(2, 2)));
		assertTrue(s.isInside(new Point(7, 7)));
		assertFalse(s.isInside(new Point(11, 2)));
	}
	
	@Test
	public void testInside2()
	{
		Rectangle2D r1 = new Rectangle2D.Double(0, 0, 10, 10);
		Rectangle2D r2 = new Rectangle2D.Double(0, 0, 5, 5);
		CompositeShape s = new FlexibleCompositeShape();
		s.add(new DrawableShape(r1));
		s.add(new DrawableShape(r2), AffineTransform.getTranslateInstance(10, 10));
		assertTrue(s.isInside(new Point(2, 2)));
		assertTrue(s.isInside(new Point(7, 7)));
		assertTrue(s.isInside(new Point(12, 12)));
		assertFalse(s.isInside(new Point(12, 8)));
		assertFalse(s.isInside(new Point(5, 12)));
	}
	
	@Test
	public void testUnder1()
	{
		DrawableShape r1 = new DrawableShape(new Rectangle2D.Double(0, 0, 10, 10));
		DrawableShape r2 = new DrawableShape(new Rectangle2D.Double(0, 0, 5, 5));
		CompositeShape s = new FlexibleCompositeShape();
		s.add(r1);
		s.add(r2, AffineTransform.getTranslateInstance(10, 10));
		Stack<Drawable> under = s.getDrawablesAt(new Point2D.Float(2, 2));
		assertEquals(2, under.size());
		assertEquals(r1, under.pop());
		assertEquals(s, under.pop());
	}
	
	@Test
	public void testUnder2()
	{
		DrawableShape r1 = new DrawableShape(new Rectangle2D.Double(0, 0, 10, 10));
		DrawableShape r2 = new DrawableShape(new Rectangle2D.Double(0, 0, 5, 5));
		CompositeShape s = new FlexibleCompositeShape();
		s.add(r1);
		s.add(r2);
		Stack<Drawable> under = s.getDrawablesAt(new Point2D.Float(2, 2));
		assertEquals(2, under.size());
		assertEquals(r2, under.pop());
		assertEquals(s, under.pop());
	}
	
	@Test
	public void testUnder3()
	{
		DrawableShape r1 = new DrawableShape(new Rectangle2D.Double(0, 0, 10, 10));
		DrawableShape r2 = new DrawableShape(new Rectangle2D.Double(0, 0, 5, 5));
		CompositeShape s1 = new FlexibleCompositeShape();
		s1.add(r1);
		s1.add(r2);
		CompositeShape s2 = new FlexibleCompositeShape();
		s2.add(s1, AffineTransform.getTranslateInstance(10, 10));
		Stack<Drawable> under = s2.getDrawablesAt(new Point2D.Float(2, 2));
		assertEquals(1, under.size());
		under = s2.getDrawablesAt(new Point2D.Float(12, 12));
		assertEquals(3, under.size());
		assertEquals(r2, under.pop());
		assertEquals(s1, under.pop());
		assertEquals(s2, under.pop());
	}

}
