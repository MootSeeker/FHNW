import java.awt.Graphics;
import java.awt.Image;

import javax.swing.JPanel;

import util.SimpleTimer;
import util.SimpleTimerListener;
import util.Utility;

public class TowerPanel extends JPanel implements SimpleTimerListener {
	// 
	private Image imDay = Utility.loadResourceImage("tower.jpg");
	private Image imNight = Utility.loadResourceImage("towernight.jpg");
	private Image imFullBell = Utility.loadResourceImage("fullbell.jpg");
	private Image imQuarterBell = Utility.loadResourceImage("quarterbell.jpg");
	private Image imWizzard = Utility.loadResourceImage("wizzard.png");
	private Clock clock;
	private SimpleTimer timer = new SimpleTimer(100, this);
	
	private RainDrop[] rainDrop = new RainDrop[100];  

	public boolean isRaining = false;
	//hier rainDrops ergaenzen:

	private boolean isThunder = false;
	private int counter = 0;

	public TowerPanel(Clock clock) {
		
		this.clock = clock; 
		
		// Initiailize all of them first 
		for(int i = 0; i < rainDrop.length; i++) {
			rainDrop[i] = new RainDrop(0, 0); 
		}
		
		timer.start(); 
		

	}


	
	public void paintComponent(Graphics g) {
		super.paintComponent(g);// gegeben
		
		if(clock.isDarkness()) {
			g.drawImage(imDay, 0, 0, 500, 700, null); 
		} else {
			g.drawImage(imNight, 0, 0, 500, 700, null); 
		}
		
		clock.show(g);

		if(isRaining) { // hier hat es noch einen Fehler mit dem Array
			for(int i = 0; i < rainDrop.length; i++) {
				rainDrop[i].x = randZahl(0, 500); 
				rainDrop[i].y = randZahl(0, 700); 
				rainDrop[i].show(g);  
			}
			animateThunder(g); 
		}
		
		checkBell(g); 
	}

	private int randZahl(int a, int b) {
		return (int)(a + (int) (Math.random() * b));
		
	}
	
	private void animateThunder(Graphics g) {
		if(!isThunder) {
			if(Math.random() < 0.1) {
				isThunder = true; 
			} else {
				isThunder = false; 
			}
		} else {
			if(0 == (counter % 2)) {
				g.drawImage(imWizzard, 100, 50, 300, 400, null); 
			}
			counter++; 
			if(counter == 10) {
				counter = 0; 
				isThunder = false; 
			}
		}
	}
	
	private void checkBell(Graphics g) {
		if((clock.minute == 0) && (clock.second == 0)) { // Zu volle Stunde
			g.drawImage(imQuarterBell, 280, 120, 100, 140, null); 
			g.drawImage(imFullBell, 80, 120, 100, 140, null);
		}
		if(((clock.minute % 15) == 0) && (clock.second == 0)){ // alle 15min
			g.drawImage(imQuarterBell, 280, 120, 100, 140, null);
		}
	}

	@Override
	public void timerAction() {
		clock.update();
		repaint(); 
	}

	

}
