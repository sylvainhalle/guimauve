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
 * An interface for components that can cycle through a finite set of states.
 * @author Sylvain Hallé
 *
 * @param <T> The type of the states that the component can cycle through.
 */
public interface Cyclable<T>
{
	/**
	 * Cycles the component to the next state.
	 */
	public CyclableAction next();
	
	/**
	 * Cycles the component to the previous state.
	 */
	public void previous();
	
	/**
	 * Returns the current state of the component.
	 * @return The current state
	 */
	public T getCurrent();
}
