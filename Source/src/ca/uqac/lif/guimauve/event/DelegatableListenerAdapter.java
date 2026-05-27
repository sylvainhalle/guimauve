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

/**
 * An adapter for {@link DelegatableListener} that provides empty implementations
 * for all methods. Subclasses can override only the methods they are interested
 * in.
 * @author Sylvain Hallé
 */
public abstract class DelegatableListenerAdapter implements DelegatableListener 
{
	/**
	 * The listener (if any) that delegated the handling of events to this
	 * listener.
	 */
	protected DelegatableListener m_parent;

	/**
	 * The listener (if any) to which the handling of events is currently
	 * being delegated.
	 */
	protected DelegatableListener m_child;

	/**
	 * Creates a new listener being delegated the events sent to a parent.
	 * @param parent The parent listener
	 */
	public DelegatableListenerAdapter(DelegatableListener parent)
	{
		super();
		m_parent = parent;
		m_child = null;
	}

	/**
	 * Creates a top-level listener.
	 */
	public DelegatableListenerAdapter()
	{
		this(null);
	}

	@Override
	public void done()
	{
		m_child = null;
	}

	/**
	 * Utility method to signal to the parent listener that the handling of
	 * events is done.
	 */
	protected final void finish()
	{
		if (m_parent != null)
		{
			m_parent.done();
		}
	}

	@Override
	public void keyTyped(KeyEvent e)
	{
		if (m_child == null)
		{
			handleKeyTyped(e);
		}
		else
		{
			m_child.keyTyped(e);
		}
	}

	@Override
	public void keyPressed(KeyEvent e)
	{
		if (m_child == null)
		{
			handleKeyPressed(e);
		}
		else
		{
			m_child.keyPressed(e);
		}
	}

	@Override
	public void keyReleased(KeyEvent e)
	{
		if (m_child == null)
		{
			handleKeyReleased(e);
		}
		else
		{
			m_child.keyReleased(e);
		}
	}

	@Override
	public void mouseClicked(MouseEvent e)
	{
		if (m_child == null)
		{
			handleMouseClicked(e);
		}
		else
		{
			m_child.mouseClicked(e);
		}
	}

	@Override
	public void mousePressed(MouseEvent e)
	{
		if (m_child == null)
		{
			handleMousePressed(e);
		}
		else
		{
			m_child.mousePressed(e);
		}
	}

	@Override
	public void mouseReleased(MouseEvent e)
	{
		if (m_child == null)
		{
			handleMouseReleased(e);
		}
		else
		{
			m_child.mouseReleased(e);
		}
	}

	@Override
	public void mouseEntered(MouseEvent e)
	{
		if (m_child == null)
		{
			handleMouseEntered(e);
		}
		else
		{
			m_child.mouseEntered(e);
		}
	}

	@Override
	public void mouseExited(MouseEvent e)
	{
		if (m_child == null)
		{
			handleMouseExited(e);
		}
		else
		{
			m_child.mouseExited(e);
		}
	}
	
	@Override
	public void mouseDragged(MouseEvent e)
	{
		if (m_child == null)
		{
			handleMouseDragged(e);
		}
		else
		{
			m_child.mouseDragged(e);
		}
	}
	
	@Override
	public void mouseMoved(MouseEvent e)
	{
		if (m_child == null)
		{
			handleMouseMoved(e);
		}
		else
		{
			m_child.mouseMoved(e);
		}
	}

	/**
	 * Handles a key typed event.
	 * @param e The event
	 */
	protected void handleMouseClicked(MouseEvent e)
	{
		// Do nothing
	}

	/**
	 * Handles a key pressed event.
	 * @param e The event
	 */
	protected void handleMouseReleased(MouseEvent e)
	{
		// Do nothing
	}

	/**
	 * Handles a key released event.
	 * @param e The event
	 */
	protected void handleMousePressed(MouseEvent e)
	{
		// Do nothing
	}

	/**
	 * Handles a mouse entered event.
	 * @param e The event
	 */
	protected void handleMouseEntered(MouseEvent e)
	{
		// Do nothing
	}

	/**
	 * Handles a mouse exited event.
	 * @param e The event
	 */
	protected void handleMouseExited(MouseEvent e)
	{
		// Do nothing
	}
	
	/**
	 * Handles a mouse dragged event.
	 * @param e The event
	 */
	protected void handleMouseDragged(MouseEvent e)
	{
		// Do nothing
	}
	
	/**
	 * Handles a mouse moved event.
	 * @param e The event
	 */
	protected void handleMouseMoved(MouseEvent e)
	{
		// Do nothing
	}

	/**
	 * Handles a key typed event.
	 * @param e The event
	 */
	protected void handleKeyTyped(KeyEvent e)
	{
		// Do nothing
	}

	/**
	 * Handles a key pressed event.
	 * @param e The event
	 */
	protected void handleKeyPressed(KeyEvent e)
	{
		// Do nothing
	}

	/**
	 * Handles a key released event.
	 * @param e The event
	 */
	protected void handleKeyReleased(KeyEvent e)
	{
		// Do nothing
	}
}
