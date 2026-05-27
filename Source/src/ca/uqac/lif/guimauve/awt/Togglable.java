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
package ca.uqac.lif.guimauve.awt;

import ca.uqac.lif.guimauve.undo.Cyclable;

/**
 * Interface for components that can be toggled on and off, such as checkboxes
 * or toggle buttons.
 * @author Sylvain Hallé
 */
public interface Togglable extends Cyclable<Boolean>
{
	/**
	 * Indicates whether the component is toggled or not.
	 * @return true if the component is toggled, false otherwise
	 */
	@Override
	public Boolean getCurrent();
	
	/**
	 * Sets the toggled state of the component.
	 * @param toggled The new toggled state of the component
	 */
	public void setToggled(boolean toggled);
	
	/**
	 * Toggles the state of the component. If the component is currently
	 * toggled, it becomes untoggled, and vice versa.
	 */
	public void toggle();
}
