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

/**
 * An interface for objects that can be notified of events. The type of the
 * event is specified by the type parameter T.
 * @param <T> The type of the event that this object can be notified of
 * @author Sylvain Hallé
 */
public interface Notifiable<T>
{
	/**
	 * Notifies this object of an event.
	 * @param o The event to notify this object of
	 */
	public void notify(T o);
}
