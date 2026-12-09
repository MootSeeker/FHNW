import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

public class PlotPanel extends JPanel {

	private double[] signal = {};

	public PlotPanel() {

	}

	@Override
	/**
	 * <pre>
	 * - Erzeugt lokale Ganzzahl-Arrays x und y mit gleicher Laenge wie das Signal signal.
	 * 
	 * - Fuer k gleich Null bis kleiner der Laenge von x:
	 *   - x an der Stelle k gleich  k setzen.
	 *   - y an der Stelle k gleich dem Ganzzahlanteil von 200 minus 100 mal dem Signal an der Stelle k setzen.
	 *
	 * - Farbe von g auf schwarz setzen.
	 * - Mittels ((Graphics2D) g).setStroke(new BasicStroke(1)) die Strichdicke auf 1 setzen.
	 * - Achsen mittels drawLine() zeichnen.
	 *   
	 * - Farbe von g auf blau setzen.
	 * - Mittels ((Graphics2D) g).setStroke(new BasicStroke(3)) die Strichdicke auf 3 setzen.
	 * - Mittels drawPolyline() den Plot zeichnen.
	 * 
	 * </pre>
	 */
	public void paintComponent(Graphics g) {
		int[] x = new int[signal.length];
		int[] y = new int[signal.length];
		
		super.paintComponent(g);
		
		// Calculate point positions in plot
		for(int k = 0; k < x.length; k++) {
			x[k] = k; 
			y[k] = (int)(200 - (100 * signal[k])); 
		}
		
		// Draw Black lines for plot (x and y axis) 
		g.setColor(Color.BLACK); 
		((Graphics2D) g).setStroke(new BasicStroke(1));
		
		g.drawLine(0, 200, 650, 200);
		g.drawLine(0, 0, 0, 400);
 
		// Draw the signal
		g.setColor(Color.BLUE); 
		((Graphics2D) g).setStroke(new BasicStroke(3));
		g.drawPolyline(x, y, signal.length); 
	}

	public void setSignal(double[] signal) {
		this.signal = signal;
	}

}
