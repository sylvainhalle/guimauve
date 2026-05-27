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

import java.awt.Shape;
import java.awt.geom.AffineTransform;
import java.awt.geom.NoninvertibleTransformException;
import java.awt.geom.Point2D;

/**
 * An affine transform that cannot be modified after construction. This class is used to
 * avoid the need to clone affine transforms when applying them to shapes and points.
 * @author Sylvain Hallé
 */
public final class ImmutableTransform extends AffineTransform
{
	/**
	 * Dummy UID.
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The transform that this object wraps.
	 */
	/*@ non_null @*/ private final AffineTransform m_transform;
	
	/**
	 * Creates a new immutable transform.
	 * @param t The transform that this object wraps
	 */
	public ImmutableTransform(/*@ non_null @*/ AffineTransform t)
	{
		super();
		m_transform = new AffineTransform(t);
	}
	
	/**
	 * Creates a new transform that is a copy of the given transform, but
	 * is mutable.
	 * @return The copy
	 */
	/*@ pure non_null @*/ public AffineTransform getMutableCopy()
	{
		return new AffineTransform(m_transform);
	}

	public Object clone()
	{
		return m_transform.clone();
	}

	public void concatenate(AffineTransform Tx)
	{
		throw new UnsupportedOperationException();
	}

	public AffineTransform createInverse() throws NoninvertibleTransformException
	{
		return m_transform.createInverse();
	}

	public Shape createTransformedShape(Shape pSrc)
	{
		return m_transform.createTransformedShape(pSrc);
	}

	public void deltaTransform(double[] srcPts, int srcOff, double[] dstPts, int dstOff, int numPts)
	{
		m_transform.deltaTransform(srcPts, srcOff, dstPts, dstOff, numPts);
	}

	public Point2D deltaTransform(Point2D ptSrc, Point2D ptDst)
	{
		return m_transform.deltaTransform(ptSrc, ptDst);
	}

	public boolean equals(Object obj)
	{
		return m_transform.equals(obj);
	}

	public double getDeterminant()
	{
		return m_transform.getDeterminant();
	}

	public void getMatrix(double[] flatmatrix)
	{
		m_transform.getMatrix(flatmatrix);
	}

	public double getScaleX()
	{
		return m_transform.getScaleX();
	}

	public double getScaleY()
	{
		return m_transform.getScaleY();
	}

	public double getShearX()
	{
		return m_transform.getShearX();
	}

	public double getShearY()
	{
		return m_transform.getShearY();
	}

	public double getTranslateX()
	{
		return m_transform.getTranslateX();
	}

	public double getTranslateY()
	{
		return m_transform.getTranslateY();
	}

	public int getType()
	{
		return m_transform.getType();
	}

	public int hashCode()
	{
		return m_transform.hashCode();
	}

	public void inverseTransform(double[] srcPts, int srcOff, double[] dstPts, int dstOff, int numPts)
			throws NoninvertibleTransformException
	{
		m_transform.inverseTransform(srcPts, srcOff, dstPts, dstOff, numPts);
	}

	public Point2D inverseTransform(Point2D ptSrc, Point2D ptDst)
			throws NoninvertibleTransformException
	{
		return m_transform.inverseTransform(ptSrc, ptDst);
	}

	public void invert() throws NoninvertibleTransformException
	{
		throw new UnsupportedOperationException();
	}

	public boolean isIdentity()
	{
		return m_transform.isIdentity();
	}

	public void preConcatenate(AffineTransform Tx)
	{
		throw new UnsupportedOperationException();
	}

	public void quadrantRotate(int numquadrants, double anchorx, double anchory)
	{
		throw new UnsupportedOperationException();
	}

	public void quadrantRotate(int numquadrants)
	{
		throw new UnsupportedOperationException();
	}

	public void rotate(double vecx, double vecy, double anchorx, double anchory)
	{
		throw new UnsupportedOperationException();
	}

	public void rotate(double theta, double anchorx, double anchory)
	{
		throw new UnsupportedOperationException();
	}

	public void rotate(double vecx, double vecy)
	{
		throw new UnsupportedOperationException();
	}

	public void rotate(double theta)
	{
		throw new UnsupportedOperationException();
	}

	public void scale(double sx, double sy)
	{
		throw new UnsupportedOperationException();
	}

	public void setToIdentity()
	{
		throw new UnsupportedOperationException();
	}

	public void setToQuadrantRotation(int numquadrants, double anchorx, double anchory)
	{
		throw new UnsupportedOperationException();
	}

	public void setToQuadrantRotation(int numquadrants)
	{
		throw new UnsupportedOperationException();
	}

	public void setToRotation(double vecx, double vecy, double anchorx, double anchory)
	{
		throw new UnsupportedOperationException();
	}

	public void setToRotation(double theta, double anchorx, double anchory)
	{
		throw new UnsupportedOperationException();
	}

	public void setToRotation(double vecx, double vecy)
	{
		throw new UnsupportedOperationException();
	}

	public void setToRotation(double theta)
	{
		throw new UnsupportedOperationException();
	}

	public void setToScale(double sx, double sy)
	{
		throw new UnsupportedOperationException();
	}

	public void setToShear(double shx, double shy)
	{
		throw new UnsupportedOperationException();
	}

	public void setToTranslation(double tx, double ty)
	{
		throw new UnsupportedOperationException();
	}

	public void setTransform(AffineTransform Tx)
	{
		throw new UnsupportedOperationException();
	}

	public void setTransform(double m00, double m10, double m01, double m11, double m02, double m12)
	{
		throw new UnsupportedOperationException();
	}

	public void shear(double shx, double shy)
	{
		throw new UnsupportedOperationException();
	}

	public String toString()
	{
		return m_transform.toString();
	}

	public void transform(double[] srcPts, int srcOff, double[] dstPts, int dstOff, int numPts)
	{
		m_transform.transform(srcPts, srcOff, dstPts, dstOff, numPts);
	}

	public void transform(double[] srcPts, int srcOff, float[] dstPts, int dstOff, int numPts)
	{
		m_transform.transform(srcPts, srcOff, dstPts, dstOff, numPts);
	}

	public void transform(float[] srcPts, int srcOff, double[] dstPts, int dstOff, int numPts)
	{
		m_transform.transform(srcPts, srcOff, dstPts, dstOff, numPts);
	}

	public void transform(float[] srcPts, int srcOff, float[] dstPts, int dstOff, int numPts)
	{
		m_transform.transform(srcPts, srcOff, dstPts, dstOff, numPts);
	}

	public Point2D transform(Point2D ptSrc, Point2D ptDst)
	{
		return m_transform.transform(ptSrc, ptDst);
	}

	public void transform(Point2D[] ptSrc, int srcOff, Point2D[] ptDst, int dstOff, int numPts)
	{
		m_transform.transform(ptSrc, srcOff, ptDst, dstOff, numPts);
	}

	public void translate(double tx, double ty)
	{
		throw new UnsupportedOperationException();
	}

}
