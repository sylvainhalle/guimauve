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

import java.util.Stack;

/**
 * Manages a stack of actions that can be done/undone.
 */
public class History
{
	/**
	 * The stack of past actions (which can be undone).
	 */
	protected final Stack<ReversibleAction> m_pastActions;
	
	/**
	 * The stack of future actions (which can be redone).
	 */
	protected final Stack<ReversibleAction> m_futureActions;
	
	/**
	 * Creates a new history.
	 */
	public History()
	{
		super();
		m_pastActions = new Stack<ReversibleAction>();
		m_futureActions = new Stack<ReversibleAction>();
	}
	
	/**
	 * Adds an action to the stack and executes it. If the action is
	 * irreversible, this has for effect of clearing the stack.
	 * @param a The action to execute
	 */
	public void add(/*@ non_null @*/ Action a)
	{
		a.doAction();
		if (a instanceof ReversibleAction)
		{
			m_pastActions.add((ReversibleAction) a);
		}
		else
		{
			m_pastActions.clear();
		}
		m_futureActions.clear();
	}
	
	/**
	 * Determines if the last action can be undone.
	 * @return {@code true} if the action can be undone, {@code false}
	 * otherwise
	 */
	public boolean canUndo()
	{
		return !m_pastActions.isEmpty();
	}
	
	/**
	 * Determines if an action can be redone.
	 * @return {@code true} if an action can be redone, {@code false}
	 * otherwise
	 */
	public boolean canRedo()
	{
		return !m_futureActions.isEmpty();
	}
	
	/**
	 * Attempts to undo the last action.
	 */
	public void undo()
	{
		if (m_pastActions.isEmpty())
		{
			throw new IllegalStateException("Cannot undo on an empty stack");
		}
		ReversibleAction a = m_pastActions.pop();
		a.undoAction();
		m_futureActions.push(a);
	}
	
	/**
	 * Attempts to redo the next action.
	 */
	public void redo()
	{
		if (m_futureActions.isEmpty())
		{
			throw new IllegalStateException("Cannot redo on an empty stack");
		}
		ReversibleAction a = m_futureActions.pop();
		a.doAction();
		m_pastActions.push(a);
	}
	
	/**
	 * Indicates that the current state of the application has been
	 * saved, and that the stack of past actions can be cleared.
	 */
	public void save()
	{
		m_pastActions.clear();
	}
}
