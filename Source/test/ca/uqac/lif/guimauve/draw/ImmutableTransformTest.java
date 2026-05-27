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

import org.junit.Test;

import ca.uqac.lif.guimauve.draw.GeomUtils;
import ca.uqac.lif.guimauve.draw.ImmutableTransform;

/**
 * Unit tests for {@link ImmutableTransform}.
 */
public class ImmutableTransformTest
{
	
	@Test(expected=UnsupportedOperationException.class)
	public void testTransform1()
	{
		ImmutableTransform t = new ImmutableTransform(AffineTransform.getTranslateInstance(10, 10));
		t.concatenate(new AffineTransform(AffineTransform.getScaleInstance(2, 2)));
	}
	
	@Test
	public void testCompose1()
	{
		ImmutableTransform t1 = new ImmutableTransform(AffineTransform.getTranslateInstance(10, 10));
		AffineTransform t2 = AffineTransform.getTranslateInstance(5, 3);
		AffineTransform t3 = GeomUtils.compose(t1, t2);
		TestUtils.assertSame(AffineTransform.getTranslateInstance(15, 13), t3);
	}
}
