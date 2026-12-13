import java.awt.Image;

public class Schlaeger extends BildObjekt {
	
	/**
	 * <pre>
	 * - Konstruktor der Super Klasse aufrufen
	 * </pre>
	 */
	public Schlaeger(int x, int y, Image bild) {
		super(x, y, bild);
	}
	
	/**
	 * <pre>
	 * - Attribute setzen
	 * </pre>
	 */
	public void setPosition(int x, int y) {
		this.x = x; 
		this.y = y; 
		
	}

	/**
	 * <pre>
	 * - falls sich Schlaeger und bewegtes Objekt beruehrt
	 * 		- vx Richtung des bewegten Objekts umkehren
	 * 		- bewegtesObjek.x auf x - (breite + bewegtesObjekt.breite) / 2  setzen
	 * 		- wahr zurueckgeben
	 * - sonst
	 * 		- falsch zurueckgeben
	 * </pre>
	 */
	public boolean kollisionTesten(BewegtesObjekt bewegtesObjekt) {
		
	    if (Math.abs(this.x - bewegtesObjekt.x)
	            <= (breite + bewegtesObjekt.breite) / 2
	        && Math.abs(this.y - bewegtesObjekt.y)
	            <= (hoehe + bewegtesObjekt.hoehe) / 2) {

	        bewegtesObjekt.vx = -bewegtesObjekt.vx;
	        bewegtesObjekt.x = this.x - (breite + bewegtesObjekt.breite) / 2;

	        return true;
	    } else {
	        return false;
	    }
	}
}
