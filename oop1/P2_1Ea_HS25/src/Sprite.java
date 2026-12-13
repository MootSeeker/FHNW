import java.awt.Graphics;
import java.awt.Image;

import util.Utility;

public class Sprite {
	// 22
	public static final String MONSTER = "monster";
	public static final String SMILEY = "smiley";
	public static final String CANDY = "candy";
	protected int size = 70;
	protected int x;
	protected int y;
	private Image im;
	public boolean isTasty = true;
	protected String species;
	public static int points;

	public Sprite() {
		
	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	public Sprite(int x, int y, String image) {
		this.x = x; 
		this.y = y; 
		this.im = setImage(image); 
		
		if(image.startsWith(MONSTER)) {
			species = MONSTER; 
		}else if(image.startsWith(SMILEY)) {
			species = SMILEY;
		}else {
			species = CANDY; 
		}
	}

	/**
	 * <pre>
	 * - hier noch setImage() nach Aufgabenstellung ergaenzen
	 * </pre>
	 */
	private Image setImage(String image) {
		return Utility.loadResourceImage(image, size, size); 
	}


	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	public boolean mampf(Avatar avatar) {
		// Calculate the distance between avatar and this object
		double d = Math.sqrt(Math.pow(avatar.x - this.x, 2) + Math.pow(avatar.y - this.y, 2));
		
		// Check if collision happened 
		if( d >= (this.size + avatar.size) / 2.0) {
			return false; // Too far away to eat
		}
		
		// Check who eats who
		if(this.species.equals(CANDY)) {
			if(avatar.species.equals(SMILEY)) {
				if(true == this.isTasty) {
					points++; 
				}else {
					points--;
				}
			}else {
				return true; 
			}
		}
		
		// Check if smiley gets eaten by monster
		if(this.species.equals(SMILEY) && avatar.species.equals(MONSTER)) {
			return true; 
		}
		
		return false;
	}

	// ----bereits implementiert---------------------------------------

	public void show(Graphics g) {
		g.drawImage(im, x - size / 2, y - size / 2, size, size, null);

	}
}
