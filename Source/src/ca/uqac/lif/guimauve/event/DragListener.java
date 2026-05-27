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

import java.awt.event.MouseEvent;
import java.awt.geom.Point2D;

import ca.uqac.lif.guimauve.undo.History;

/**
 * A listener for drag events.
 * @author Sylvain Hallé
 */
public class DragListener extends DelegatableListenerAdapter
{
	protected final History m_history;
	
	/**
	 * The position of the mouse at the start of the drag.
	 */
	protected final Point2D m_initialPos;
	
	public DragListener(DelegatableListener parent, History h, MouseEvent e)
	{
		super(parent);
		m_history = h;
		m_initialPos = e.getPoint();
	}
	
	@Override
	public void handleMouseMoved(MouseEvent e)
	{
		Point2D current = e.getPoint();
		
	}
	
	@Override
	public void handleMouseReleased(MouseEvent e)
	{
		finish();
	}
}
