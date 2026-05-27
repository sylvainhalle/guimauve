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
package ca.uqac.lif.guimauve.undo;

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Unit tests for {@link History}.
 */
public class StatefulActionTest
{
	@Test
	public void test1()
	{
		Counter c = new Counter();
		assertEquals(0, c.value());
		History h = new History();
		h.add(c.new Increment(2));
		assertEquals(2, c.value());
		h.add(c.new Increment(3));
		assertEquals(5, c.value());
		h.undo();
		assertEquals(2, c.value());
		h.redo();
		assertEquals(5, c.value());
	}

	protected static class Counter implements Stateful
	{
		int m_value = 0;

		public void increment(int x)
		{
			m_value += x;
		}

		public int value()
		{
			return m_value;
		}
		
		@Override
		public Integer save()
		{
			return m_value;
		}
		
		@Override
		public void restore(Object x)
		{
			m_value = (Integer) x;
		}

		protected class Increment extends StatefulAction
		{
			protected final int m_inc;

			Increment(int x)
			{
				super(Counter.this);
				m_inc = x;
			}

			@Override
			public void execute(Stateful o)
			{
				m_value += m_inc;
			}
		}
	}
}
