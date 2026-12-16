
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;

import util.Utility;

public class GraphicObject {
	
	protected int x, y, width, height;
	private Image im;
	private double phi;

	public GraphicObject() {

	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	public GraphicObject(int x, int y, int width, int height) {
		this.x = x; 
		this.y = y; 
		this.width = width; 
		this.height = height; 
	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	public GraphicObject(int x, int y, int width, int height, Image im) {
		this.x = x; 
		this.y = y; 
		this.width = width; 
		this.height = height;
		this.im = im; 

	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	public void setImage(Image im) {
		this.im = im; 
	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	public Image getImage() {
		return this.im; 				
	}

	// -------------------------fuer Sie bereits implementiert---------------------------

	public void paint(Graphics g, boolean rotate) {
		if (rotate) {
			phi += Math.PI / 6;
			g.drawImage(rotateImage(im, phi), x - width / 2, y - height / 2, width, height, null);
		} else {
			g.drawImage(im, x - width / 2, y - height / 2, width, height, null);
		}

	}

	/**
	 * <pre>
	 * - Gibt mittels bild = rotateImage(bild, phi) das um den Mittelpunk um phi rotierte Bild zurueck.
	 * !! Diese Methode ist bereits implementiert !!
	 * </pre>
	 * 
	 * @param image
	 * @param angle
	 * @return
	 */
	protected Image rotateImage(Image image, double angle) {
		int h = image.getHeight(null);
		int w = image.getWidth(null);
		double alphaCenter = Math.atan2(h / 2, w / 2);
		int diag = (int) (Math.sqrt(w * w + h * h));
		BufferedImage bufferedImage = new BufferedImage((int) diag, (int) diag, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g = (Graphics2D) (bufferedImage.createGraphics());
		g.setRenderingHint(RenderingHints.KEY_ALPHA_INTERPOLATION, RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY);
		g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
		g.translate(-(diag / 2.0) * Math.cos(alphaCenter - angle) + diag / 2.0,
				-(diag / 2.0) * Math.sin(alphaCenter - angle) + diag / 2.0);
		g.rotate(-angle);
		g.drawImage(image, 0, 0, null);
		return bufferedImage;
	}

}
