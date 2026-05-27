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

import java.awt.Color;
import java.awt.Composite;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsConfiguration;
import java.awt.Image;
import java.awt.Paint;
import java.awt.Polygon;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.RenderingHints.Key;
import java.awt.Shape;
import java.awt.Stroke;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphVector;
import java.awt.geom.AffineTransform;
import java.awt.geom.NoninvertibleTransformException;
import java.awt.image.BufferedImage;
import java.awt.image.BufferedImageOp;
import java.awt.image.ImageObserver;
import java.awt.image.RenderedImage;
import java.awt.image.renderable.RenderableImage;
import java.text.AttributedCharacterIterator;
import java.util.Map;
import java.util.Stack;

/**
 * A canvas on which {@link Drawable} objects can be drawn.
 */
public class Easel extends Graphics2D implements Transformable
{

	/**
	 * The graphics context on which to draw the objects.
	 */
	/*@ non_null @*/ protected final Graphics2D m_g;
	
	/**
	 * The stack of transformations to apply to the graphics context.
	 */
	/*@ non_null @*/ protected final Stack<AffineTransform> m_transforms;
	
	/**
	 * Creates a new easel.
	 * @param g The graphics context on which to draw the objects
	 */
	public Easel(/*@ non_null @*/ Graphics2D g)
	{
		super();
		m_g = g;
		m_transforms = new Stack<>();
	}
	
	@Override
	public void reset()
	{
		m_transforms.clear();
		m_g.setTransform(new AffineTransform());
	}
	
	@Override
	public ImmutableTransform getTransform()
	{
		return new ImmutableTransform(m_g.getTransform());
	}
	
	@Override
	public void push(AffineTransform t)
	{
		m_transforms.push(t);
		AffineTransform at = m_g.getTransform();
		AffineTransform new_t = GeomUtils.compose(at, t);
		m_g.setTransform(new_t);
	}
	
	@Override
	public AffineTransform pop()
	{
		if (m_transforms.isEmpty())
		{
			return null;
		}
		AffineTransform t = m_transforms.pop();
		try 
		{
			m_g.transform(t.createInverse());
			return t;
		}
		catch (NoninvertibleTransformException e) 
		{
			// Should not happen, as the transformation is always invertible
			e.printStackTrace();
		}
		return null;
	}
	
	public void addRenderingHints(Map<?, ?> hints) {
		m_g.addRenderingHints(hints);
	}

	public void clearRect(int x, int y, int width, int height) {
		m_g.clearRect(x, y, width, height);
	}

	public void clip(Shape s) {
		m_g.clip(s);
	}

	public void clipRect(int x, int y, int width, int height) {
		m_g.clipRect(x, y, width, height);
	}

	public void copyArea(int x, int y, int width, int height, int dx, int dy) {
		m_g.copyArea(x, y, width, height, dx, dy);
	}

	public Graphics create() {
		return m_g.create();
	}

	public Graphics create(int x, int y, int width, int height) {
		return m_g.create(x, y, width, height);
	}

	public void dispose() {
		m_g.dispose();
	}

	public void draw(Shape s) {
		m_g.draw(s);
	}

	public void draw3DRect(int x, int y, int width, int height, boolean raised) {
		m_g.draw3DRect(x, y, width, height, raised);
	}

	public void drawArc(int x, int y, int width, int height, int startAngle, int arcAngle) {
		m_g.drawArc(x, y, width, height, startAngle, arcAngle);
	}

	public void drawBytes(byte[] data, int offset, int length, int x, int y) {
		m_g.drawBytes(data, offset, length, x, y);
	}

	public void drawChars(char[] data, int offset, int length, int x, int y) {
		m_g.drawChars(data, offset, length, x, y);
	}

	public void drawGlyphVector(GlyphVector g, float x, float y) {
		m_g.drawGlyphVector(g, x, y);
	}

	public void drawImage(BufferedImage img, BufferedImageOp op, int x, int y) {
		m_g.drawImage(img, op, x, y);
	}

	public boolean drawImage(Image img, AffineTransform xform, ImageObserver obs) {
		return m_g.drawImage(img, xform, obs);
	}

	public boolean drawImage(Image img, int x, int y, Color bgcolor, ImageObserver observer) {
		return m_g.drawImage(img, x, y, bgcolor, observer);
	}

	public boolean drawImage(Image img, int x, int y, ImageObserver observer) {
		return m_g.drawImage(img, x, y, observer);
	}

	public boolean drawImage(Image img, int x, int y, int width, int height, Color bgcolor, ImageObserver observer) {
		return m_g.drawImage(img, x, y, width, height, bgcolor, observer);
	}

	public boolean drawImage(Image img, int x, int y, int width, int height, ImageObserver observer) {
		return m_g.drawImage(img, x, y, width, height, observer);
	}

	public boolean drawImage(Image img, int dx1, int dy1, int dx2, int dy2, int sx1, int sy1, int sx2, int sy2,
			Color bgcolor, ImageObserver observer) {
		return m_g.drawImage(img, dx1, dy1, dx2, dy2, sx1, sy1, sx2, sy2, bgcolor, observer);
	}

	public boolean drawImage(Image img, int dx1, int dy1, int dx2, int dy2, int sx1, int sy1, int sx2, int sy2,
			ImageObserver observer) {
		return m_g.drawImage(img, dx1, dy1, dx2, dy2, sx1, sy1, sx2, sy2, observer);
	}

	public void drawLine(int x1, int y1, int x2, int y2) {
		m_g.drawLine(x1, y1, x2, y2);
	}

	public void drawOval(int x, int y, int width, int height) {
		m_g.drawOval(x, y, width, height);
	}

	public void drawPolygon(int[] xPoints, int[] yPoints, int nPoints) {
		m_g.drawPolygon(xPoints, yPoints, nPoints);
	}

	public void drawPolygon(Polygon p) {
		m_g.drawPolygon(p);
	}

	public void drawPolyline(int[] xPoints, int[] yPoints, int nPoints) {
		m_g.drawPolyline(xPoints, yPoints, nPoints);
	}

	public void drawRect(int x, int y, int width, int height) {
		m_g.drawRect(x, y, width, height);
	}

	public void drawRenderableImage(RenderableImage img, AffineTransform xform) {
		m_g.drawRenderableImage(img, xform);
	}

	public void drawRenderedImage(RenderedImage img, AffineTransform xform) {
		m_g.drawRenderedImage(img, xform);
	}

	public void drawRoundRect(int x, int y, int width, int height, int arcWidth, int arcHeight) {
		m_g.drawRoundRect(x, y, width, height, arcWidth, arcHeight);
	}

	public void drawString(AttributedCharacterIterator iterator, float x, float y) {
		m_g.drawString(iterator, x, y);
	}

	public void drawString(AttributedCharacterIterator iterator, int x, int y) {
		m_g.drawString(iterator, x, y);
	}

	public void drawString(String str, float x, float y) {
		m_g.drawString(str, x, y);
	}

	public void drawString(String str, int x, int y) {
		m_g.drawString(str, x, y);
	}

	public boolean equals(Object obj) {
		return m_g.equals(obj);
	}

	public void fill(Shape s) {
		m_g.fill(s);
	}

	public void fill3DRect(int x, int y, int width, int height, boolean raised) {
		m_g.fill3DRect(x, y, width, height, raised);
	}

	public void fillArc(int x, int y, int width, int height, int startAngle, int arcAngle) {
		m_g.fillArc(x, y, width, height, startAngle, arcAngle);
	}

	public void fillOval(int x, int y, int width, int height) {
		m_g.fillOval(x, y, width, height);
	}

	public void fillPolygon(int[] xPoints, int[] yPoints, int nPoints) {
		m_g.fillPolygon(xPoints, yPoints, nPoints);
	}

	public void fillPolygon(Polygon p) {
		m_g.fillPolygon(p);
	}

	public void fillRect(int x, int y, int width, int height) {
		m_g.fillRect(x, y, width, height);
	}

	public void fillRoundRect(int x, int y, int width, int height, int arcWidth, int arcHeight) {
		m_g.fillRoundRect(x, y, width, height, arcWidth, arcHeight);
	}

	@SuppressWarnings("removal")
	@Deprecated
	public void finalize() {
		m_g.finalize();
	}

	public Color getBackground() {
		return m_g.getBackground();
	}

	public Shape getClip() {
		return m_g.getClip();
	}

	public Rectangle getClipBounds() {
		return m_g.getClipBounds();
	}

	public Rectangle getClipBounds(Rectangle r) {
		return m_g.getClipBounds(r);
	}

	@Deprecated
	public Rectangle getClipRect() {
		return m_g.getClipRect();
	}

	public Color getColor() {
		return m_g.getColor();
	}

	public Composite getComposite() {
		return m_g.getComposite();
	}

	public GraphicsConfiguration getDeviceConfiguration() {
		return m_g.getDeviceConfiguration();
	}

	public Font getFont() {
		return m_g.getFont();
	}

	public FontMetrics getFontMetrics() {
		return m_g.getFontMetrics();
	}

	public FontMetrics getFontMetrics(Font f) {
		return m_g.getFontMetrics(f);
	}

	public FontRenderContext getFontRenderContext() {
		return m_g.getFontRenderContext();
	}

	public Paint getPaint() {
		return m_g.getPaint();
	}

	public Object getRenderingHint(Key hintKey) {
		return m_g.getRenderingHint(hintKey);
	}

	public RenderingHints getRenderingHints() {
		return m_g.getRenderingHints();
	}

	public Stroke getStroke() {
		return m_g.getStroke();
	}

	public int hashCode() {
		return m_g.hashCode();
	}

	public boolean hit(Rectangle rect, Shape s, boolean onStroke) {
		return m_g.hit(rect, s, onStroke);
	}

	public boolean hitClip(int x, int y, int width, int height) {
		return m_g.hitClip(x, y, width, height);
	}

	public void rotate(double theta, double x, double y) {
		m_g.rotate(theta, x, y);
	}

	public void rotate(double theta) {
		m_g.rotate(theta);
	}

	public void scale(double sx, double sy) {
		m_g.scale(sx, sy);
	}

	public void setBackground(Color color) {
		m_g.setBackground(color);
	}

	public void setClip(int x, int y, int width, int height) {
		m_g.setClip(x, y, width, height);
	}

	public void setClip(Shape clip) {
		m_g.setClip(clip);
	}

	public void setColor(Color c) {
		m_g.setColor(c);
	}

	public void setComposite(Composite comp) {
		m_g.setComposite(comp);
	}

	public void setFont(Font font) {
		m_g.setFont(font);
	}

	public void setPaint(Paint paint) {
		m_g.setPaint(paint);
	}

	public void setPaintMode() {
		m_g.setPaintMode();
	}

	public void setRenderingHint(Key hintKey, Object hintValue) {
		m_g.setRenderingHint(hintKey, hintValue);
	}

	public void setRenderingHints(Map<?, ?> hints) {
		m_g.setRenderingHints(hints);
	}

	public void setStroke(Stroke s) {
		m_g.setStroke(s);
	}

	public void setTransform(AffineTransform Tx) {
		m_g.setTransform(Tx);
	}

	public void setXORMode(Color c1) {
		m_g.setXORMode(c1);
	}

	public void shear(double shx, double shy) {
		m_g.shear(shx, shy);
	}

	public String toString() {
		return m_g.toString();
	}

	public void transform(AffineTransform Tx) {
		m_g.transform(Tx);
	}

	public void translate(double tx, double ty) {
		m_g.translate(tx, ty);
	}

	public void translate(int x, int y) {
		m_g.translate(x, y);
	}
}
