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

/**
 * A group of toggleable components, such as radio buttons, where only one
 * component can be toggled at a time.
 * @author Sylvain Hallé
 */
public class ToggleGroup
{
	/**
	 * The currently toggled component in the group. Null if no component is
	 * toggled.
	 */
	/*@ null @*/ protected Togglable m_toggled;

	/**
	 * Creates a new ToggleGroup with no toggled component.
	 */
	public ToggleGroup()
	{
		m_toggled = null;
	}

	/**
	 * Toggles the given component and untoggles any previously toggled
	 * component in the group.
	 * @param t The component to toggle
	 */
	public void toggle(Togglable t)
	{
		if (m_toggled != null)
		{
			m_toggled.setToggled(false);
		}
		t.setToggled(true);
		m_toggled = t;
	}
}
