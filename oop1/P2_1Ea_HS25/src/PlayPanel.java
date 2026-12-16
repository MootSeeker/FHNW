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
		this.jlPoints = jlPoints; 
		
		smiley = new Avatar(100, 400, "smiley.png"); 
		monster = new Avatar(700, 100, "monster.png"); 
		
		addMouseMotionListener(this);
		
		for(int i = 0; i < sweets.length; i++) {
			sweets[i] = generateSprite(); 
		}
		
		timer.start(); 

	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	private Sprite generateSprite() {
		int xpos = 50 + (int) (Math.random() * 801);
		int ypos = 50 + (int) (Math.random() * 351);
		
		String Img; 
		Img = new String("sweet" + (int) (Math.random() * 4) + ".png"); 
		
		return new Sprite(xpos, ypos, Img); 
	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	public void paintComponent(Graphics g) {
		super.paintComponent(g);// gegeben
		g.drawImage(imBackground, 0, 0, 900, 500, null);
		
		smiley.show(g);
		monster.show(g);
		
		for(int i = 0; i < sweets.length; i++) {
			sweets[i].show(g);
		}
		

	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	@Override
	public void timerAction() {
		if(!pause) {
			timerCounter++; 
			smiley.filtPos(xSetValue, ySetValue, 0.8);
			if(levelChanged) {
				monster.setVelocity();
				levelChanged = false; 
			}
			
			smiley.update();
			monster.update();
			
			swapSweetWithPoison();
			checkMampfStatus();
			repaint();
		}
	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	private void checkMampfStatus() {
		for(int i = 0; i < sweets.length; i++) {
			if(sweets[i].mampf(smiley)){
				sweets[i] = generateSprite(); 
				jlPoints.setText(Integer.toString(Sprite.points)); 
				smiley.grow();
			}
			
			if(sweets[i].mampf(monster)) {
				sweets[i] = generateSprite();
				monster.grow();
			}
			
			if(smiley.mampf(monster)) {
				this.pause = true; 
			}
		}
		
		if(Sprite.points < -5) {
			this.pause = true; 
			System.out.println("Schade, zu viele Minuspunkte. Das Spiel ist vorbei!"); 
		}
	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	@Override
	public void mouseMoved(MouseEvent e) {
		xSetValue = e.getX(); 
		ySetValue = e.getY(); 
	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	private void swapSweetWithPoison() {
		if(timerCounter % 10 == 0) {
			for(int i = 0; i < sweets.length; i++) {
				if ((Math.random() < 0.2) && sweets[i].isTasty) {
					sweets[i].setImage("poison.png"); 
					sweets[i].isTasty = false; 
				} else {
					sweets[i].setImage("sweet" + (int) (Math.random() * 4) + ".png"); 
					sweets[i].isTasty = true; 
				}
			}
		}
	}

	// ---------------wird nicht benoetigt----------------

	@Override
	public void mouseDragged(MouseEvent e) {
		// TODO Auto-generated method stub

	}

}
