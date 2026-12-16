
import java.awt.Graphics;
import java.awt.Image;

import util.Utility;

public class ThrowingObject extends GraphicObject {
	
	protected int vx, vy;
	protected int xfinal, yfinal;
	public boolean isCake;
	public boolean isStrike;
	public int strikeCounter;
	public static int points;
	public Image imStrike = Utility.loadResourceImage("strike.png");
	public Image imCake = Utility.loadResourceImage("cake.png");
	public Image imHeart = Utility.loadResourceImage("heart.png");

	public ThrowingObject() {

		
	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	public ThrowingObject(int x, int y, int xfinal, int yfinal, boolean isCake) {
		super(x, y, 60, 60); 
		
		this.xfinal = xfinal; 
		this.yfinal = yfinal;
		this.isCake = isCake; 
		
		if(this.isCake) {
			setImage(imCake);
		} else {
			setImage(imHeart);
		}
		
		vx = (int)(0.1 * (this.xfinal - this.x)); 
		vy = (int)(0.1 * (this.yfinal - this.y)); 
		
		System.out.println("Klick " + xfinal + "/" + yfinal + "  vx=" + vx + " vy=" + vy);
	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	public boolean strike(Candidate obj) {
		if (Math.abs(x - obj.x) < (width + obj.width) / 2
	            && Math.abs(y - obj.y) < (height + obj.height) / 2) {
	        if (obj.isVisible) {
	            isStrike = true;
	            x = obj.x;
	            y = obj.y;
	            if (strikeCounter < 1) {
	                checkForPoints(obj.devil);
	            }
	            return true;
	        }
	    }
	    return false;

	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	@Override
	public void paint(Graphics g, boolean rotate) {
		if(this.isStrike && this.isCake) {
			g.drawImage(imStrike, x - width / 2, y - height / 2, width, height, null); 
		} else {
			super.paint(g, true);
		}
	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	public void update() {
		if(!isStrike) {
			x += vx; 
			if(vx != 0) {
				y = (int)(calcACoeff() * x * x + calcBCoeff() * x + calcCCoeff()); // Parabel (Aufgabe 7)
			} else {
				y += vy; // Klick senkrecht ueber der Kanone: gerade hoch
			}
		} else {
			strikeCounter++; 
		}

	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	private void checkForPoints(boolean devil) {
		if(isCake && devil) {
			points++; 
		}else if(!isCake && !devil) {
			points++; 
		}else {
			points--; 
		}
	}

	// -------------------------fuer Sie bereits
	// implementiert---------------------------

	private double calcACoeff() {
		double x1 = 600;
		double y1 = 500;
		double x2 = x1 - (x1 - xfinal) / 2.0 + 0.05 * (x1 - xfinal);
		double y2 = y1 - (y1 - yfinal) / 2.0 - 0.05 * (y1 - yfinal);

		return (x1 * (y2 - yfinal) + x2 * (yfinal - y1) + xfinal * (y1 - y2))
				/ ((x1 - x2) * (x1 - xfinal) * (xfinal - x2));

	}

	private double calcBCoeff() {
		double x1 = 600;
		double y1 = 500;
		double x2 = x1 - (x1 - xfinal) / 2.0 + 0.05 * (x1 - xfinal);
		double y2 = y1 - (y1 - yfinal) / 2.0 - 0.05 * (y1 - yfinal);

		return (x1 * x1 * (y2 - yfinal) + x2 * x2 * (yfinal - y1) + xfinal * xfinal * (y1 - y2))
				/ ((x1 - x2) * (x1 - xfinal) * (x2 - xfinal));

	}

	private double calcCCoeff() {
		double x1 = 600;
		double y1 = 500;
		double x2 = x1 - (x1 - xfinal) / 2.0 + 0.05 * (x1 - xfinal);
		double y2 = y1 - (y1 - yfinal) / 2.0 - 0.05 * (y1 - yfinal);

		return (x1 * x1 * (x2 * yfinal - xfinal * y2) + x1 * (xfinal * xfinal * y2 - x2 * x2 * yfinal)
				+ x2 * xfinal * y1 * (x2 - xfinal)) / ((x1 - x2) * (x1 - xfinal) * (x2 - xfinal));

	}

}