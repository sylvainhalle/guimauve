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
package ca.uqac.lif.guimauve.draw;

import java.awt.geom.AffineTransform;

/**
 * An object that handles a stack of affine transforms.
 * @author Sylvain Hallé
 */
public interface Transformable
{
	/**
	 * Pushes a transformation on the stack. The current
	 * transformation is composed with
	 * the transformation passed as an argument.
	 * @param t The transformation to apply
	 */
	public void push(AffineTransform t);
	
	/**
	 * Pops the last transformation from the stack and applies its
	 * inverse to the graphics context. This has for effect to undo
	 * the last transformation applied to the graphics context.
	 * @return The affine transformation that was popped from the stack,
	 * or {@code null} if the stack is empty
	 */
	/*@ null @*/ public default AffineTransform pop()
	{
		throw new UnsupportedOperationException("This object cannot undo the transformations applied to it");
	}
	
	/**
	 * Returns the transformation currently being applied on this object.
	 * @return The transformation
	 */
	/*@ non_null @*/ public ImmutableTransform getTransform();
	
	/**
	 * Clears all transformations applied to the object.
	 */
	public void reset();
}
