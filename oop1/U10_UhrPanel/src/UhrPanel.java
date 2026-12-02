import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;

public class UhrPanel extends JPanel implements SimpleTimerListener  {

	private static final long serialVersionUID = 1L;
	private Uhr uhr = new Uhr(10, 10);
	
	
	


	private SimpleTimer timer;

	/**
	 * <pre>
	 * - erzeugt timer mit Periode 1000 und startet ihn
	 * </pre>
	 */
	public UhrPanel() {
		
		

	}

	/**
	 * <pre>
	 * - setzt Hintergrundfarbe schwarz
	 * - zeigt Uhr an
	 * </pre>
	 */
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		// Set the background to black
		setBackground(Color.BLACK);

		// Show the watch
		
	}

	/**
	 * <pre>
	 * - Setzt Zeit der Uhr
	 * - Neuzeichnen ausloesen
	 * </pre>
	 */
	public void timerAction() {
		
		
		

	}
}
