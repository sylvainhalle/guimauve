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
package ca.uqac.lif.guimauve.event;

import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.util.List;

/**
 * A listener that can delegate the handling of events to another listener.
 * This is useful to implement a chain of responsibility pattern for event
 * handling.
 * @author Sylvain Hallé
 */
public class CompositeDelegatableListener implements DelegatableListener
{
	/**
	 * The listener to which the handling of events is currently being
	 * delegated.
	 */
	/*@ non_null @*/ protected final List<DelegatableListener> m_listeners;

	/**
	 * Creates a new composite listener.
	 * @param listeners The listeners to which the handling of events will be
	 * delegated
	 */
	public CompositeDelegatableListener(/*@ non_null @*/ List<DelegatableListener> listeners)
	{
		super();
		m_listeners = listeners;
	}

	/**
	 * Creates a new composite listener.
	 * @param listeners The listeners to which the handling of events will be
	 * delegated
	 */
	public CompositeDelegatableListener(DelegatableListener... listeners)
	{
		this(List.of(listeners));
	}

	@Override
	public void done()
	{
		// Nothing to do
	}

	@Override
	public void mouseClicked(MouseEvent e)
	{
		for (DelegatableListener l : m_listeners)
		{
			l.mouseClicked(e);
		}
	}

	@Override
	public void mouseEntered(MouseEvent e)
	{
		for (DelegatableListener l : m_listeners)
		{
			l.mouseEntered(e);
		}
	}

	@Override
	public void mouseExited(MouseEvent e)
	{
		for (DelegatableListener l : m_listeners)
		{
			l.mouseExited(e);
		}
	}

	@Override
	public void mousePressed(MouseEvent e)
	{
		for (DelegatableListener l : m_listeners)
		{
			l.mousePressed(e);
		}
	}

	@Override
	public void mouseReleased(MouseEvent e)
	{
		for (DelegatableListener l : m_listeners)
		{
			l.mouseReleased(e);
		}
	}

	@Override
	public void mouseDragged(MouseEvent e)
	{
		for (DelegatableListener l : m_listeners)
		{
			l.mouseDragged(e);
		}
	}

	@Override
	public void mouseMoved(MouseEvent e)
	{
		for (DelegatableListener l : m_listeners)
		{
			l.mouseMoved(e);
		}
	}

	@Override
	public void keyPressed(KeyEvent e)
	{
		for (DelegatableListener l : m_listeners)
		{
			l.keyPressed(e);
		}
	}

	@Override
	public void keyReleased(KeyEvent e)
	{
		for (DelegatableListener l : m_listeners)
		{
			l.keyReleased(e);
		}
	}

	@Override
	public void keyTyped(KeyEvent e)
	{
		for (DelegatableListener l : m_listeners)
		{
			l.keyTyped(e);
		}
	}

}
