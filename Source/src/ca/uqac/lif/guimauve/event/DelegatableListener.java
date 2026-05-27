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

import java.awt.event.KeyListener;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

/**
 * A listener that can delegate its events to another listener. By
 * default, the delegatable listener does not do anything. It is up to
 * descending classes to override the appropriate event handling methods.
 * <p>
 * Delegation is useful when an interface enters in a specific "mode",
 * and the events received in that mode should be handled differently than
 * in the normal mode. For example, when a user is dragging an object, the
 * mouse events received during the drag should be handled differently than
 * when the user is not dragging anything. By using delegation, the code that
 * handles the drag can be separated from the code that handles the normal
 * mode.
 * 
 * @author Sylvain Hallé
 */
public interface DelegatableListener extends MouseListener, MouseMotionListener, KeyListener
{
	/**
	 * Signals to this listener that the child listener is done handling events.
	 * As a result, the current listener will resume handling events by itself.
	 */
	public void done();
}
