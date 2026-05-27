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

import ca.uqac.lif.guimauve.draw.Anchor;
import ca.uqac.lif.guimauve.draw.Bounded;
import ca.uqac.lif.guimauve.draw.RigidCompositeShape;

/**
 * Unit tests for {@link Anchor}.
 */
public class AnchorTest
{
	@Test
	public void test1()
	{
		RigidCompositeShape rcs = new RigidCompositeShape(new Point2D.Float(10, 20));
		// Center is at (5, 10)
		Anchor a = new Anchor(rcs, Bounded.ANCHOR_CENTER, new Point2D.Float(5, 10));
		{
			rcs.setSize(new Point2D.Float(7, 7));
			// Center is now at (3.5, 3.5)
			AffineTransform t = a.reAnchor();
			TestUtils.assertSame(AffineTransform.getTranslateInstance(1.5, 6.5), t);
		}
		{
			rcs.setSize(new Point2D.Float(2, 30));
			// Center is now at (0.5, 14)
			AffineTransform t = a.reAnchor();
			TestUtils.assertSame(AffineTransform.getTranslateInstance(4.5, -4), t);
		}
	}
}
