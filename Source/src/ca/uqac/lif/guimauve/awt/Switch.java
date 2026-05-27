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

import ca.uqac.lif.guimauve.event.Notifiable;

/**
 * A Switch is a Toggle that can execute an action when it is toggled on. The
 * action is defined by overriding the {@link #execute(Object...)} method.
 * @author Sylvain Hallé
 */
public class Switch<T> extends Toggle
{
	/**
	 * The notifiable to which this switch is attached. This field is used to
	 * notify the notifiable if the switch is toggled on.
	 */
	protected final Notifiable<T> m_notifiable;
	
	/**
	 * Creates a new Switch attached to the given notifiable.
	 * @param notifiable The notifiable to which this switch is attached
	 */
	public Switch(Notifiable<T> notifiable)
	{
		super();
		m_notifiable = notifiable;
	}
	
	/**
	 * Submits the switch for execution. If the switch is toggled on, the
	 * {@link #execute(Object...)} method is called with the given arguments.
	 * @param o The object to submit to the notifiable if the switch is toggled on
	 */
	public final void submit(T o)
	{
		if (m_toggled)
		{
			m_notifiable.notify(o);
		}
	}
}
