
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Paint;

public class Candidate extends GraphicObject {

	public boolean devil = true;
	public boolean isVisible = true;
	

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	public Candidate(int x, int y, int width, int height, Image im) {
		
		super(x, y, width, height, im); 
		
	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	public Image getImage() {
		return super.getImage(); 
	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	public void paint(Graphics g) {
		if(isVisible) {
			super.paint(g, false);
		}
	}

	 

}
