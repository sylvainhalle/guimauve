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
import java.awt.geom.NoninvertibleTransformException;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.Stack;

/**
 * A composite shape is a collection of drawable objects, each associated with
 * a transformation. When the composite shape is drawn, each object is drawn
 * after applying its transformation.
 * @author Sylvain Hallé
 */
public abstract class CompositeShape implements Drawable
{
	/**
	 * The list of drawable objects and their associated transformations.
	 */
	/*@ non_null @*/ protected final List<Context> m_objects;

	/**
	 * Creates a new empty composite shape.
	 */
	protected CompositeShape()
	{
		super();
		m_objects = new ArrayList<>();
	}

	/**
	 * Adds a drawable object to this composite shape, with the given
	 * transformation.
	 * @param d The drawable object to add
	 * @param t The transformation to apply to the drawable object before
	 * drawing it
	 */
	public void add(/*@ non_null @*/ Drawable d, AffineTransform t)
	{
		m_objects.add(new Context(d, t));
	}

	/**
	 * Adds a drawable object to this composite shape, with the identity
	 * transformation.
	 * @param d The drawable object to add
	 */
	public void add(/*@ non_null @*/ Drawable d)
	{
		add(d, new AffineTransform());
	}

	/**
	 * Adds a collection of contexts to this composite shape.
	 * @param contexts The contexts to add
	 */
	public void add(Collection<Context> contexts)
	{
		m_objects.addAll(contexts);
	}

	/**
	 * Gets the stack of drawable objects that are located at the given point.
	 * The stack is ordered from the topmost object (the one that is visible to
	 * the user) to the bottommost one (the one that is drawn first).
	 * @param p The point to check
	 * @return The stack of drawable objects that are located at the given point
	 */
	public Stack<Drawable> getDrawablesAt(Point2D p)
	{
		Stack<Drawable> result = new Stack<>();
		result.push(this);
		ListIterator<Context> it = m_objects.listIterator(m_objects.size());
		while (it.hasPrevious())
		{
			Context c = it.previous();
			AffineTransform t = c.getTransform();
			Point2D transformedPoint;
			try
			{
				transformedPoint = t.createInverse().transform(p, null);
			} 
			catch (NoninvertibleTransformException e) 
			{
				// Should not happen, but if it does, we consider that the point is not
				// inside the drawable object
				e.printStackTrace();
				continue;
			}
			if (c.getDrawable().isInside(transformedPoint))
			{
				if (c.getDrawable() instanceof CompositeShape)
				{
					CompositeShape composite = (CompositeShape) c.getDrawable();
					Stack<Drawable> subResult = composite.getDrawablesAt(transformedPoint);
					if (subResult.size() > 1)
					{
						// If the composite shape contains more than one drawable object at the given point,
						// we add them to the result stack
						result.addAll(subResult);
					}
				}
				else
				{
					result.push(c.getDrawable());
				}
				// We stop at the first drawable object that contains the point, because
				// we assume that the objects are drawn in order, and that the first one
				// that contains the point is the one that is visible to the user
				break;
			}
		}
		return result;
	}

	@Override
	public boolean isInside(Point2D p)
	{
		for (Context c : m_objects)
		{
			AffineTransform t = c.getTransform();
			Point2D transformedPoint;
			try
			{
				transformedPoint = (Point2D) t.createInverse().transform(p, null);
			} 
			catch (NoninvertibleTransformException e) 
			{
				// Should not happen, but if it does, we consider that the point is not
				// inside the drawable object
				e.printStackTrace();
				continue;
			}
			if (c.getDrawable().isInside(transformedPoint))
			{
				return true;
			}
		}
		return false;
	}



}
