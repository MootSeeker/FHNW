import java.awt.Color;
import java.awt.Graphics;
import java.util.GregorianCalendar;
import java.util.Calendar;

public class Uhr extends GrafikObjekt {
	private int stunde = 0; 
	private int minute = 0; 
	private int sekunde = 0; 
	
	private SiebenSegment[] siebenSegment = new SiebenSegment[6]; 

	/**
	 * <pre>
	 * - Setzt Attribute der Elternklasse
	 * - Erzeugt alle sechs siebenSegmente gemaess Skizze
	 * </pre>
	 */
	public Uhr(int x, int y) {
		super(x, y);
		
		siebenSegment[5] = new SiebenSegment(x + 8,y + 8);
		siebenSegment[4] = new SiebenSegment(x + 68,y + 8);
		siebenSegment[3] = new SiebenSegment(x + 132,y + 8);
		siebenSegment[2] = new SiebenSegment(x + 192,y + 8);
		siebenSegment[1] = new SiebenSegment(x + 256,y + 8);
		siebenSegment[0] = new SiebenSegment(x + 316,y + 8);

	}

	/**
	 * <pre>
	 * - zeigt alle siebenSegmente an
	 * - setzt Farbe auf rot
	 * - zeichnet mit fillRect alle vier Trennpunkte gemaess Skizze
	 *   Hinweis: x Koordinaten (x + 124), (x + 248)
	 *            y Koordinaten (y + 32), (y +72)
	 * </pre>
	 */
	public void anzeigen(Graphics g) {
		

	}

	/**
	 * <pre>
	 * - GregorianCalendar calendar = new GregorianCalendar()
	 * - stunde = calendar.get(Calendar.HOUR_OF_DAY)
	 * - minute = calendar.get(Calendar.MINUTE)
	 * - sekunde = calendar.get(Calendar.SECOND)
	 * - setzt alle 6 Ziffern entsprechend der Zeit
	 * </pre>
	 */
	public void setzeZeit() {
		

	}

}
