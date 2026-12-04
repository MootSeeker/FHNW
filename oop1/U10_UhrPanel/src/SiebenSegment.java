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
		for(int i = 0; i < segment.length; i++) {
			segment[i].anzeigen(g);
		}
	}

	/**
	 * <pre>
	 * - setzt alle Segmente auf false
	 * - setzt Zustand der Segmente gemaess zahl (0-9) auf true oder false
	 *   Hinweis: switch case Anweisung verwenden
	 * </pre>
	 */
	public void setzeWert(int zahl) {
		// Reset all segments
		for(int i = 0; i < segment.length; i++) {
			segment[i].ein = false; 
		}
		
		switch( zahl )
		{
		case 0: 
			segment[0].ein = true;
			segment[1].ein = true;
			segment[2].ein = true;
			segment[3].ein = true;
			segment[4].ein = true;
			segment[5].ein = true;
			segment[6].ein = false;
			
			break; 
			
		case 1:
			segment[0].ein = false;
			segment[1].ein = true;
			segment[2].ein = true;
			segment[3].ein = false;
			segment[4].ein = false;
			segment[5].ein = false;
			segment[6].ein = false;

			break; 
			
		case 2: 
			segment[0].ein = true;
			segment[1].ein = true;
			segment[2].ein = false;
			segment[3].ein = true;
			segment[4].ein = true;
			segment[5].ein = false;
			segment[6].ein = true;
			
			break;
			
		case 3:
			segment[0].ein = true;
			segment[1].ein = true;
			segment[2].ein = true;
			segment[3].ein = true;
			segment[4].ein = false;
			segment[5].ein = false;
			segment[6].ein = true;
			
			break; 
			
		case 4: 
			segment[0].ein = false;
			segment[1].ein = true;
			segment[2].ein = true;
			segment[3].ein = false;
			segment[4].ein = false;
			segment[5].ein = true;
			segment[6].ein = true;
			
			break;
			
		case 5: 
			segment[0].ein = true;
			segment[1].ein = false;
			segment[2].ein = true;
			segment[3].ein = true;
			segment[4].ein = false;
			segment[5].ein = true;
			segment[6].ein = true;
			break; 
			
		case 6: 
			segment[0].ein = false;
			segment[1].ein = false;
			segment[2].ein = true;
			segment[3].ein = true;
			segment[4].ein = true;
			segment[5].ein = true;
			segment[6].ein = true;
			break; 
			
		case 7: 
			segment[0].ein = true;
			segment[1].ein = true;
			segment[2].ein = true;
			segment[3].ein = false;
			segment[4].ein = false;
			segment[5].ein = false;
			segment[6].ein = false;
			break; 
			
		case 8: 
			segment[0].ein = true;
			segment[1].ein = true;
			segment[2].ein = true;
			segment[3].ein = true;
			segment[4].ein = true;
			segment[5].ein = true;
			segment[6].ein = true;
			break; 
			
		case 9: 
			segment[0].ein = true;
			segment[1].ein = true;
			segment[2].ein = true;
			segment[3].ein = true;
			segment[4].ein = false;
			segment[5].ein = true;
			segment[6].ein = true;
			break; 
			
		default: 
			segment[0].ein = false;
			segment[1].ein = false;
			segment[2].ein = false;
			segment[3].ein = false;
			segment[4].ein = false;
			segment[5].ein = false;
			segment[6].ein = false;
			break; 
		}
	}
}
