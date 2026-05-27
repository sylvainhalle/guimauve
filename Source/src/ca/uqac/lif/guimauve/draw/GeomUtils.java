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
import java.awt.geom.Point2D;

/**
 * Utility methods to manipulate shapes and points.
 * @author Sylvain Hallé
 */
public abstract class GeomUtils
{
	/**
	 * Invisible constructor.
	 */
	private GeomUtils()
	{
		super();
	}
	
	/**
	 * Composes two affine transforms. The resulting transform is the same
	 * as applying the first transform, then the second transform. This method is
	 * useful because either the first or the second argument may be an instance
	 * of {@link ImmutableTransform}, in which case {@link AffineTransform#concatenate(AffineTransform)}
	 * does not work.
	 * @param t1 The first transform
	 * @param t2 The second transform
	 * @return
	 */
	/*@ non_null @*/ public static AffineTransform compose(/*@ non_null @*/ AffineTransform t1, /*@ non_null @*/ AffineTransform t2)
	{
		AffineTransform at1, at2;
		if (t1 instanceof ImmutableTransform)
		{
			at1 = ((ImmutableTransform) t1).getMutableCopy();
		}
		else
		{
			at1 = t1;
		}
		if (t2 instanceof ImmutableTransform)
		{
			at2 = ((ImmutableTransform) t2).getMutableCopy();
		}
		else
		{
			at2 = t2;
		}
		AffineTransform out = new AffineTransform(at1);
		out.concatenate(at2);
		return out;
	}
	
	/**
	 * Computes the <em>translation</em> transform that moves the first point to
	 * the second point.
	 * @param current The point to move
	 * @param target The point to move it to
	 * @return The translation transform that moves the first point to the second point
	 */
	/*@ non_null @*/ public static AffineTransform adjust(Point2D current, Point2D target)
	{
		return AffineTransform.getTranslateInstance(target.getX() - current.getX(), target.getY() - current.getY());
	}
	
	/**
	 * Applies an affine transform to a point.
	 * @param source The source point
	 * @param t The affine transform
	 * @return The point after applying the transformation
	 */
	/*@ non_null @*/ public static Point2D convertTo(/*@ non_null @*/ Point2D source, /*@ non_null @*/ AffineTransform t)
	{
		Point2D target = new Point2D.Float();
		return t.transform(source, target);
	}
	
	/**
	 * Checks if two affine transforms are the same. This method is needed because
	 * the {@link AffineTransform#equals(Object)} method does not compare the
	 * coefficients of the transform, but only checks if the two objects are the
	 * same instance.
	 * @param t1 The first transform
	 * @param t2 The second transform
	 * @return <tt>true</tt> if the two transforms are the same, <tt>false</tt> otherwise
	 */
	public static boolean same(AffineTransform t1, AffineTransform t2)
	{
		return t1.getScaleX() == t2.getScaleX()
				&& t1.getShearX() == t2.getShearX()
				&& t1.getTranslateX() == t2.getTranslateX()
				&& t1.getShearY() == t2.getShearY()
				&& t1.getScaleY() == t2.getScaleY()
				&& t1.getTranslateY() == t2.getTranslateY();
	}
	
	/**
	 * Checks if two points are the same. This method is needed because the
	 * {@link Point2D#equals(Object)} method does not compare the coordinates of
	 * the points, but only checks if the two objects are the same instance.
	 * @param p1 The first point
	 * @param p2 The second point
	 * @return <tt>true</tt> if the two points are the same, <tt>false</tt> otherwise
	 */
	public static boolean same(Point2D p1, Point2D p2)
	{
		return p1.getX() == p2.getX() && p1.getY() == p2.getY();
	}	
}
