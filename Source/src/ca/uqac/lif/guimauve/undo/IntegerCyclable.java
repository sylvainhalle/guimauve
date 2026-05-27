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
 * @author Sylvain Hallé
 */
public class IntegerCyclable
{
	/**
	 * The minimum value of the cycle. The component will cycle through values from
	 * this value to the maximum value.
	 */
	protected final int m_min;
	
	/**
	 * The maximum value of the cycle. The component will cycle through values from
	 * the minimum value to this value.
	 */
	protected final int m_max;
	
	public IntegerCyclable(int min, int max)
	{
		m_min = min;
		m_max = max;
	}
}
