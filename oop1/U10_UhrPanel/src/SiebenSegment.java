import java.awt.Graphics;

public class SiebenSegment extends GrafikObjekt {
	
	private Segment[] segment = new Segment[7]; 
	

	/**
	 * <pre>
	 * - Setzt Attribute der Elternklasse
	 * - Erzeugt alle sieben Segmente gemaess Skizze
	 * </pre>
	 */
	public SiebenSegment(int x, int y) {
		super(x, y);

		segment[0] = new Segment(x + 6, y + 6, Segment.HORIZONTAL);
		segment[1] = new Segment(x + 46, y + 6, Segment.VERTIKAL);
		segment[2] = new Segment(x + 46, y + 46, Segment.VERTIKAL);
		segment[3] = new Segment(x + 6, y + 86, Segment.HORIZONTAL);
		segment[4] = new Segment(x + 6, y + 46, Segment.VERTIKAL);
		segment[5] = new Segment(x + 6, y + 6, Segment.VERTIKAL);
		segment[6] = new Segment(x + 6, y + 46, Segment.HORIZONTAL);
		
	}

	/**
	 * <pre>
	 *  
	 * - zeigt alle Segmente an
	 * </pre>
	 */
	public void anzeigen(Graphics g) {

	}

	/**
	 * <pre>
	 * - setzt alle Segmente auf false
	 * - setzt Zustand der Segmente gemaess zahl (0-9) auf true oder false
	 *   Hinweis: switch case Anweisung verwenden
	 * </pre>
	 */
	public void setzeWert(int zahl) {
	

	}

}
