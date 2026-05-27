package ca.uqac.lif.guimauve.draw;

import java.awt.geom.Point2D;

/** 
 * An object that occupies an area in a two-dimensional space. In addition, 
 * the object defines one or more "anchor points",
 * represented by constants, and which can be queried for the coordinates
 * of each point with respect to the object's bounding box.
 * @author Sylvain Hallé
 */
public interface Bounded
{
	/**
	 * The ID of the anchor point located at the origin of the bounding box.
	 */
	public static final int ANCHOR_TOP_LEFT = 0;

	/**
	 * The ID of the anchor point located at the center of the top edge of
	 * the bounding box.
	 */
	public static final int ANCHOR_TOP_CENTER = 1;

	/**
	 * The ID of the anchor point located at the top-right corner of the
	 * bounding box.
	 */
	public static final int ANCHOR_TOP_RIGHT = 2;

	/**
	 * The ID of the anchor point located at the center of the left edge of
	 * the bounding box.
	 */
	public static final int ANCHOR_CENTER_LEFT = 3;

	/**
	 * The ID of the anchor point located at the center of the bounding box.
	 */
	public static final int ANCHOR_CENTER = 4;

	/**
	 * The ID of the anchor point located at the center of the right edge of
	 * the bounding box.
	 */
	public static final int ANCHOR_CENTER_RIGHT = 5;

	/**
	 * The ID of the anchor point located at the bottom-left corner of the
	 * bounding box.
	 */
	public static final int ANCHOR_BOTTOM_LEFT = 6;

	/**
	 * The ID of the anchor point located at the center of the bottom edge of
	 * the bounding box.
	 */
	public static final int ANCHOR_BOTTOM_CENTER = 7;

	/**
	 * The ID of the anchor point located at the bottom-right corner of the
	 * bounding box.
	 */
	public static final int ANCHOR_BOTTOM_RIGHT = 8;

	/**
	 * Determines whether the given point is inside this bounded object.
	 * This method is used for hit testing, i.e., to determine which drawable
	 * object is under the mouse cursor when the user clicks on the canvas.
	 * @param p The point to test, in the coordinate system of the canvas
	 * @return true if the point is inside this bounded object, false
	 * otherwise
	 */
	public boolean isInside(Point2D p);

	/**
	 * Returns the size of this bounded object, in the coordinate system of the canvas.
	 * @return The size of this bounded object, as a point where
	 * the x coordinate is the width and the y coordinate is the height
	 */
	/*@ non_null @*/ public ImmutablePoint2D size();

	/**
	 * Returns the coordinates of the anchor point with the given ID. The coordinates
	 * are given with respect to the bounding box of the object, that is, the
	 * point (0, 0) corresponds to the top-left corner of the bounding box.
	 * @param id The ID of the anchor point, which is a constant defined by
	 * the implementing class
	 * @return The coordinates of the anchor point, or null if the object does
	 * not define an anchor point with the given ID
	 */
	/*@ null @*/ public default Point2D getAnchor(int id)
	{
		ImmutablePoint2D box = size();
		switch (id)
		{
			case ANCHOR_TOP_LEFT:
				return new Point2D.Float(0f, 0f);
			case ANCHOR_TOP_CENTER:
				return new Point2D.Float((float)(box.getX() / 2.0), 0f);
			case ANCHOR_TOP_RIGHT:
				return new Point2D.Float((float)box.getX(), 0f);
			case ANCHOR_CENTER_LEFT:
				return new Point2D.Float(0f, (float)(box.getY() / 2.0));
			case ANCHOR_CENTER:
				return new Point2D.Float((float)(box.getX() / 2.0), (float)(box.getY() / 2.0));
			case ANCHOR_CENTER_RIGHT:
				return new Point2D.Float((float)box.getX(), (float)(box.getY() / 2.0));
			case ANCHOR_BOTTOM_LEFT:
				return new Point2D.Float(0f, (float)box.getY());
			case ANCHOR_BOTTOM_CENTER:
				return new Point2D.Float((float)(box.getX() / 2.0), (float)box.getY());
			case ANCHOR_BOTTOM_RIGHT:
				return new Point2D.Float((float)box.getX(), (float)box.getY());
			default:
				// If the ID is not recognized, we return null
				return null;
		}
	}
}
