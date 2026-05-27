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

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

import javax.swing.JPanel;

import org.junit.Before;
import org.junit.Test;

import ca.uqac.lif.guimauve.draw.Context;
import ca.uqac.lif.guimauve.draw.Easel;

/**
 * Unit tests for {@link Context}.
 */
public class EaselTest
{

	@Test
	public void testTransform1() throws InterruptedException
	{

		ControlPanel p = new ControlPanel() {
			@Override
			public void paint(Graphics g)
			{
				Easel e = new Easel((Graphics2D) g);
				e.push(AffineTransform.getTranslateInstance(5, 3));
				m_painted = true;
				same(AffineTransform.getTranslateInstance(5, 3), e.getTransform());
			}
		};
		p.setVisible(true);
		Thread.sleep(500);
		assertTrue(p.isPainted());
	}

	@Test
	public void testTransform2()
	{
		/*
		e.push(AffineTransform.getTranslateInstance(5, 3));
		e.push(AffineTransform.getTranslateInstance(1, 1));
		same(AffineTransform.getTranslateInstance(6, 4), e.getTransform());
		 */
	}

	protected static class ControlPanel extends JPanel
	{
		/**
		 * Dummy UID.
		 */
		private static final long serialVersionUID = 1L;
		
		protected boolean m_painted = false;
		
		public ControlPanel()
		{
			super();
			setSize(400, 400);
		}
		
		public boolean isPainted()
		{
			return m_painted;
		}
	}

	protected static void same(AffineTransform t1, AffineTransform t2)
	{
		assertEquals(t1.getTranslateX(), t2.getTranslateX(), 0.01);
		assertEquals(t1.getTranslateY(), t2.getTranslateY(), 0.01);
	}

}
