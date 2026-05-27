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
 * A simple implementation of the Cyclable interface for integers. This class
 * allows cycling through a finite set of integer values, defined by a minimum
 * and maximum value.
 */
public class CyclableAction implements ReversibleAction
{
	/**
	 * The cyclable object that is the target of this action. 
	 */
	protected final Cyclable<?> m_cyclable;

	/**
	 * If true, this action will cycle forward (call next() on the cyclable object).
	 * If false, this action will cycle backward (call previous() on the cyclable object).
	 */
	protected final boolean m_forward;

	/**
	 * Creates a new action that will cycle the given cyclable object when executed.
	 * @param cyclable The cyclable object that is the target of this action
	 * @param forward If true, this action will cycle forward (call next() on
	 * the cyclable object).
	 */
	public CyclableAction(Cyclable<?> cyclable, boolean forward)
	{
		super();
		m_cyclable = cyclable;
		m_forward = forward;
	}

	@Override
	public void undoAction()
	{
		if (m_forward)
			m_cyclable.previous();
		else
			m_cyclable.next();
	}

	@Override
	public void doAction()
	{
		if (m_forward)
			m_cyclable.next();
		else
			m_cyclable.previous();
	}
}
