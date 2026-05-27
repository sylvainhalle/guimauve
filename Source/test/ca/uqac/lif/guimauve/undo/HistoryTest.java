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
public class HistoryTest
{
	@Test
	public void test1()
	{
		Counter c = new Counter();
		assertEquals(0, c.value());
		History h = new History();
		assertFalse(h.canUndo());
		assertFalse(h.canRedo());
		h.add(c.new Increment(2));
		assertEquals(2, c.value());
		assertTrue(h.canUndo());
		assertFalse(h.canRedo());
		h.add(c.new Increment(3));
		assertEquals(5, c.value());
		assertTrue(h.canUndo());
		assertFalse(h.canRedo());
		h.undo();
		assertEquals(2, c.value());
		assertTrue(h.canUndo());
		assertTrue(h.canRedo());
		h.undo();
		assertEquals(0, c.value());
		assertFalse(h.canUndo());
		assertTrue(h.canRedo());
		h.redo();
		assertEquals(2, c.value());
		assertTrue(h.canUndo());
		assertTrue(h.canRedo());
		h.redo();
		assertEquals(5, c.value());
		assertTrue(h.canUndo());
		assertFalse(h.canRedo());
	}

	@Test
	public void test2()
	{
		Counter c = new Counter();
		assertEquals(0, c.value());
		History h = new History();
		h.add(c.new Increment(2));
		assertEquals(2, c.value());
		assertTrue(h.canUndo());
		assertFalse(h.canRedo());
		h.add(c.new Increment(4));
		assertEquals(6, c.value());
		assertTrue(h.canUndo());
		assertFalse(h.canRedo());
		h.undo();
		assertEquals(2, c.value());
		assertTrue(h.canUndo());
		assertTrue(h.canRedo());
		h.add(c.new Increment(5));
		assertEquals(7, c.value());
		assertTrue(h.canUndo());
		assertFalse(h.canRedo());
	}
	
	@Test
	public void test3()
	{
		Counter c = new Counter();
		assertEquals(0, c.value());
		History h = new History();
		h.add(c.new Increment(2));
		assertEquals(2, c.value());
		assertTrue(h.canUndo());
		assertFalse(h.canRedo());
		h.add(c.new Increment(4));
		assertEquals(6, c.value());
		assertTrue(h.canUndo());
		assertFalse(h.canRedo());
		h.undo();
		assertEquals(2, c.value());
		assertTrue(h.canUndo());
		assertTrue(h.canRedo());
		h.add(c.new Reset());
		assertEquals(1000, c.value());
		assertFalse(h.canUndo());
		assertFalse(h.canRedo());
	}

	protected static class Counter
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

		protected class Reset implements Action
		{
			@Override
			public void doAction()
			{
				m_value = 1000;
			}
		}

		protected class Increment implements ReversibleAction
		{
			protected final int m_inc;

			Increment(int x)
			{
				super();
				m_inc = x;
			}

			@Override
			public void doAction()
			{
				m_value += m_inc;
			}

			@Override
			public void undoAction()
			{
				m_value -= m_inc;
			}
		}
	}
}
