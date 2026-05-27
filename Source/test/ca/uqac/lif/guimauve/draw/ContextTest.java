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

import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

import org.junit.Test;

import ca.uqac.lif.guimauve.draw.Context;
import ca.uqac.lif.guimauve.draw.DrawableShape;
import ca.uqac.lif.guimauve.draw.GeomUtils;

/**
 * Unit tests for {@link Context}.
 */
public class ContextTest
{

	@Test
	public void testTransform1()
	{
		Context c = new Context(new DrawableShape(new Rectangle2D.Float(0, 0, 10, 10)));
		Point2D p = new Point2D.Float(1, 1);
		assertEquals(new Point2D.Float(1, 1), GeomUtils.convertTo(p, c.getTransform()));
	}
	
	@Test
	public void testTransform2()
	{
		Context c = new Context(new DrawableShape(new Rectangle2D.Float(0, 0, 10, 10)));
		c.push(AffineTransform.getTranslateInstance(5, 3));
		Point2D p = new Point2D.Float(1, 1);
		assertEquals(new Point2D.Float(6, 4), GeomUtils.convertTo(p, c.getTransform()));
		c.reset();
		assertEquals(new Point2D.Float(1, 1), GeomUtils.convertTo(p, c.getTransform()));
	}
	
	@Test
	public void testTransform3()
	{
		Context c = new Context(new DrawableShape(new Rectangle2D.Float(0, 0, 10, 10)));
		c.push(AffineTransform.getTranslateInstance(5, 3));
		Point2D p = new Point2D.Float(1, 1);
		assertEquals(new Point2D.Float(6, 4), GeomUtils.convertTo(p, c.getTransform()));
		c.push(AffineTransform.getTranslateInstance(1, 2));
		assertEquals(new Point2D.Float(7, 6), GeomUtils.convertTo(p, c.getTransform()));
	}

}
