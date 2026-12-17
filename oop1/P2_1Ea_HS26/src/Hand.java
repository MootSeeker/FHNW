import java.awt.BasicStroke;
import java.awt.Graphics;
import java.awt.Graphics2D;
//
public class Hand extends GraphicElement {
	
	protected double angle;
	protected int r;

	public Hand() {
		//Standardkonstruktor wird nur zum Compilieren benötigt
	}


	public Hand(int x, int y, int r) {
		super(x, y);
		
		this.r = r; 
		
	}

	
	public void setAngle(double angle) {
		this.angle = angle; 
	}

	
	public void show(Graphics g) {
		g.drawLine(x, y, (int)(x+(r*Math.sin(angle))), (int)(y-(r*Math.cos(angle))));
		g.fillOval(x-4, y-4, 8, 8);
	}
}

class HourHand extends Hand {
	

	
	public HourHand(int x, int y, int r) {
		super(x, y, r); 
	}


	public void setHour(double hour) {
		setAngle(hour * Math.cos(Math.toRadians(angle)));
		
	}


	public void show(Graphics g) {
		((Graphics2D) g).setStroke(new BasicStroke(2.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));//gegeben
		super.show(g);
		
	}

}

class MinuteHand extends Hand {

	
	public MinuteHand(int x, int y, int r) {
		super(x, y, r);
	}

	
	public void setMinute(double minute) {
		setAngle(minute * Math.cos(Math.toRadians(angle)));
	}


	public void show(Graphics g) {
		((Graphics2D) g).setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));//gegeben
		super.show(g);
	}

}

class SweepHand extends Hand {

	
	public SweepHand(int x, int y, int r) {
		super(x, y, r);
	}

	
	public void setSecond(double second) {
		setAngle(second * Math.cos(Math.toRadians(angle)));
	}


	public void show(Graphics g) {
		((Graphics2D) g).setStroke(new BasicStroke(1.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));//gegeben
		super.show(g);
		
	}

}
