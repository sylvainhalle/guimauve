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

public class Anchor
{
	/*@ non_null @*/ protected final Bounded m_b;
	
	protected final int m_anchor;
	
	/*@ non_null @*/ protected final Point2D m_curPos;
	
	public Anchor(/*@ non_null @*/ Bounded b, int anchor, Point2D pos)
	{
		super();
		m_b = b;
		m_anchor = anchor;
		m_curPos = new Point2D.Float();
		m_curPos.setLocation(pos);
	}
	
	/**
	 * Calculates the translation that repositions the anchor point of the object
	 * back to its specified location in its referential.
	 * @return The translation
	 */
	/*@ non_null @*/ public AffineTransform reAnchor()
	{
		Point2D new_pos = m_b.getAnchor(m_anchor);
		AffineTransform t = GeomUtils.adjust(new_pos, m_curPos);
		m_curPos.setLocation(new_pos);
		return t;
	}
	
}
