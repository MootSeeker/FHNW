

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.Random;

import javax.swing.JPanel;
import javax.swing.JTextField;

import util.SimpleTimer;
import util.SimpleTimerListener;
import util.Utility;

public class CakePanel extends JPanel implements SimpleTimerListener, MouseListener {

	public static final int WIDTH = 700;
	public static final int HEIGHT = 600;

	private SimpleTimer timer;
	private Image imBackGround = Utility.loadResourceImage("background.png", WIDTH, HEIGHT);
	public Candidate[] candidates = new Candidate[5];
	public ThrowingObject throwingObject;
	private int[] xpos = { 80, 100, 250, 450, 630 };
	private int[] ypos = { 350, 100, 80, 150, 180 };

	public JTextField tfPoints;
	public int timerCounter;

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	public CakePanel(JTextField tfPoints) {
			
		this.tfPoints = tfPoints;

		for(int i = 0; i < candidates.length; i++) {
			candidates[i] = new Candidate(xpos[i], ypos[i], 80, 80, Utility.loadResourceImage("candidate" + i + ".png")); 
		}
		
		timer = new SimpleTimer(80, this); 
		timer.start();
		
		addMouseListener(this);
	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);// gegeben
		g.drawImage(imBackGround, 0, 0, null);// gegeben

		g.setColor(Color.GRAY);
		for(int i = 0; i < 5; i++) {
			g.fillRect(xpos[i]-50, ypos[i]-50, 100, 100);
		}

		for(int j = 0; j < candidates.length; j++) {
			candidates[j].paint(g);
		}
		
		if(throwingObject != null) {
			throwingObject.paint(g, true);
		}
	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	@Override
	public void timerAction() {
		timerCounter++; 
		if(timerCounter % 15 == 0) {
			permuteCandidates();
		}
		if(throwingObject != null) {
			throwingObject.update();
			for(int i = 0; i < candidates.length; i++) {
				if(true == throwingObject.strike(candidates[i])) {

				}
			}

			// Wurfobjekt hat das Panel verlassen -> loeschen
			if(throwingObject.x < 0 || throwingObject.x > WIDTH
					|| throwingObject.y < 0 || throwingObject.y > HEIGHT) {
				throwingObject = null;
			}
		}
		
		tfPoints.setText(Integer.toString(throwingObject.points));
		repaint();
	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	private void permuteCandidates() {
		shufflePos();
		for(int i = 0; i < candidates.length; i++) {
			candidates[i].x = xpos[i]; 
			candidates[i].y = ypos[i]; 
			candidates[i].isVisible = true; 
			if(Math.random() < 0.2) {
				candidates[i].isVisible = false;
			}
		}
		
		if((throwingObject != null) && (throwingObject.isStrike == true)) {
			throwingObject = null; 
		}
	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	private void shufflePos() {
		Random rand = new Random(); 
		for(int i = xpos.length - 1; i > 0; i--) {
			int index = rand.nextInt(i + 1); 
			if(Math.random() < 0.9) {
				// Vertauschen braucht eine Hilfsvariable, sonst geht ein Wert verloren
				int temp = xpos[i];
				xpos[i] = xpos[index];
				xpos[index] = temp;

				temp = ypos[i];
				ypos[i] = ypos[index];
				ypos[index] = temp;
			}
		}
	}
	
	// -------------------------fuer Sie bereits implementiert---------------------------

	@Override
	public void mouseClicked(MouseEvent e) {
		if (e.getButton() == MouseEvent.BUTTON1) {
			throwingObject = new ThrowingObject(600, 500, e.getX(), e.getY(), true);// cake

		} else {
			throwingObject = new ThrowingObject(600, 500, e.getX(), e.getY(), false);// heart

		}

		repaint();

	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub

	}
}
