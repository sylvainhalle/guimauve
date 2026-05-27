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
 * A context for drawing a {@link Drawable} object. A context is a pair of a
 * drawable object and an affine transformation to apply to it before drawing
 * it.
 * @author Sylvain Hallé
 */
public class Context implements Transformable
{
	/**
	 * The drawable object associated with this context.
	 */
	/*@ non_null @*/ protected final Drawable m_drawable;
	
	/**
	 * The transformation to apply to the drawable object before drawing it.
	 */
	protected final AffineTransform m_transform;
	
	/**
	 * Creates a new context.
	 * @param d The drawable object associated with this context
	 * @param t The transformation to apply to the drawable object before drawing it
	 */
	public Context(/*@ non_null @*/ Drawable d, AffineTransform t)
	{
		super();
		m_drawable = d;
		m_transform = t;
	}
	
	/**
	 * Creates a new context and associates it to the identity transform.
	 * @param d The drawable object associated with this context
	 */
	public Context(/*@ non_null @*/ Drawable d)
	{
		this(d, new AffineTransform());
	}
	
	/**
	 * Gets the drawable object associated with this context.
	 * @return The drawable object associated with this context
	 */
	/*@ pure non_null @*/ public Drawable getDrawable()
	{
		return m_drawable;
	}
	
	/**
	 * Gets the transformation to apply to the drawable object before drawing it.
	 * @return The transformation to apply to the drawable object before drawing it
	 */
	/*@ pure non_null @*/ public ImmutableTransform getTransform()
	{
		return new ImmutableTransform(m_transform);
	}

	@Override
	public void push(AffineTransform t)
	{
		AffineTransform at = GeomUtils.compose(m_transform, t);
		m_transform.setTransform(at);
	}

	@Override
	public void reset()
	{
		m_transform.setToIdentity();
	}
}
