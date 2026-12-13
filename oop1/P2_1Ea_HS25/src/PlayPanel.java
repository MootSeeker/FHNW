import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;

import javax.swing.JLabel;
import javax.swing.JPanel;

import util.SimpleTimer;
import util.SimpleTimerListener;
import util.Utility;

public class PlayPanel extends JPanel implements SimpleTimerListener, MouseMotionListener {
	
	public static final int WIDTH = 900;
	public static final int HEIGHT = 500;
	private Image imBackground = Utility.loadResourceImage("background.jpg");
	private JLabel jlPoints;
	private Avatar smiley;
	private Avatar monster;
	public Sprite[] sweets = new Sprite[10];
	private SimpleTimer timer = new SimpleTimer(80, this);
	private int timerCounter;
	public boolean pause = true;
	public boolean levelChanged = false;
	private int xSetValue, ySetValue;

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	public PlayPanel(JLabel jlPoints) {
		

	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	private Sprite generateSprite() {
		
		return null; //damit Compiler happy
	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	public void paintComponent(Graphics g) {
		super.paintComponent(g);// gegeben
		g.drawImage(imBackground, 0, 0, 900, 500, null);
		

	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	@Override
	public void timerAction() {
		
	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	private void checkMampfStatus() {
		
	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	@Override
	public void mouseMoved(MouseEvent e) {
		
	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	private void swapSweetWithPoison() {
		
	}

	// ---------------wird nicht benoetigt----------------

	@Override
	public void mouseDragged(MouseEvent e) {
		// TODO Auto-generated method stub

	}

}
