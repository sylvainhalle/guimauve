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
 * An action that saves the state of an object before and after its execution,
 * allowing it to be undone and redone.
 * @author Sylvain Hallé
 */
public abstract class StatefulAction implements ReversibleAction
{
	/**
	 * The object involved in the action.
	 */
	protected final Stateful m_object;

	/**
	 * The state of the object before the action is executed.
	 */
	protected final Object m_before;

	/**
	 * The state of the object after the action is executed.
	 */
	protected Object m_after;

	/**
	 * Creates a new stateful action.
	 * @param o The object involved in the action
	 */
	public StatefulAction(Stateful o)
	{
		super();
		m_object = o;
		m_before = o.save();
	}

	@Override
	public final void doAction()
	{
		if (m_after != null)
		{
			m_object.restore(m_after);
		}
		else
		{
			execute(m_object);
			m_after = m_object.save();
		}
	}
	
	@Override
	public final void undoAction()
	{
		m_object.restore(m_before);
	}

	/**
	 * Executes the action on the object.
	 * @param o The object involved in the action
	 */
	protected abstract void execute(Stateful o);
}
