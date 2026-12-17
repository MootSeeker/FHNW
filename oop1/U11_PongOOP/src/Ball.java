import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;

public class Ball extends BewegtesObjekt {
	protected Rectangle rect;

	/**
	 * <pre>
	 * - Konstruktor der Super Klasse aufrufen
	 * - setRechteck mit  new Rectangle(5,5,980,590) aufrufen
	 * </pre>
	 */
	public Ball(int x, int y, int vx, int vy, Image bild) {
		super(x, y, vx, vy, bild); 
		
		setRechteck(new Rectangle(5, 5, 980, 590)); 
	}

	/**
	 * <pre>
	 * - anzeigen der Super Klasse aufrufen
	 * </pre>
	 */
	public void anzeigen(Graphics g) {
		super.anzeigen(g);
	}

	/**
	 * <pre>
	 * - Attribut setzen
	 * </pre>
	 */
	public void setRechteck(Rectangle rect) {
		this.rect = rect; 
	}

	/**
	 * <pre>
	 * - update der Super Klasse aufrufen
	 * - falls Ball linke Spielfeldgrenze verlaesst
	 * 		- vx Richtung umkehren
	 * 		- Ball auf linke Spielfeldgrenze setzen
	 * - falls Ball obere Spielfeldgrenze verlaesst
	 * 		- vy Richtung umkehren
	 * 		- Ball auf obere Spielfeldgrenze setzen
	 * - falls Ball untere Spielfeldgrenze verlaesst
	 * 		- vy Richtung umkehren
	 * 		- Ball auf untere Spielfeldgrenze setzen
	 * </pre>
	 */
	public void update() {
		super.update();
		
		if(x < rect.x + breite / 2) {
			vx = -vx;
			x = rect.x + breite / 2; 
		}
		
		if(y < rect.y + hoehe / 2) {
			vy = -vy; 
			y = rect.y + hoehe / 2; 
		}
		
		if(y > rect.y + rect.height - hoehe / 2) {
			vy = -vy; 
			y = rect.y + rect.height - hoehe / 2; 
		}
	}

}
