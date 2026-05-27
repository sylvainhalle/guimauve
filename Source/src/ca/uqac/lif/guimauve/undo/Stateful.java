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

/**
 * An object that can save its current internal state to some object,
 * and later restore its state from one such object.
 * @author Sylvain Hallé  
 */
public interface Stateful
{
	/**
	 * Saves the internal state of the object.
	 * @return Anything that can be used at a later time to restore the
	 * object to its current state
	 */
	public Object save();
	
	/**
	 * Restores the internal state of the object to a previously-saved
	 * snapshot.
	 * @param o The snapshot produced by a previous call to {@link #save()}
	 */
	public void restore(Object o);
}
