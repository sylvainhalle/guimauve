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
 * A simple implementation of the {@link Togglable} interface that maintains
 * a boolean state indicating whether the component is toggled or not.
 * @author Sylvain Hallé
 */
public class Toggle implements Togglable
{
	/**
	 * The current toggled state of the component. True if the component is
	 * toggled, false otherwise.
	 */
	protected boolean m_toggled;
	
	/**
	 * Creates a new Toggle component, initially untoggled.
	 */
	public Toggle()
	{
		m_toggled = false;
	}
	
	@Override
	public Boolean getCurrent()
	{
		return m_toggled;
	}

	@Override
	public void setToggled(boolean toggled)
	{
		m_toggled = toggled;
	}

	@Override
	public void toggle()
	{
		m_toggled = !m_toggled;
	}

	@Override
	public void next()
	{
		toggle();
	}

	@Override
	public void previous()
	{
		toggle();
	}
}
