import java.awt.Graphics;
import java.util.Calendar;
import java.util.GregorianCalendar;



public class Clock extends GraphicElement {
	// 25

	public final static int OPERATION = 0;
	public final static int TEST = 1;

	private SweepHand sweepHand;
	private MinuteHand minuteHand;
	private HourHand hourHand;
	public int second = 1;
	public int minute = 1;
	public int hour = 10;
	public int dayTime;
	public int mode = OPERATION;
	

	
	public Clock(int xHand, int yHand) {
		
		sweepHand = new SweepHand(xHand, yHand, 40); 
		
		minuteHand = new MinuteHand(xHand, yHand, 38); 
		
		hourHand = new HourHand(xHand, yHand, 25); 

		

	}


	public void show(Graphics g) {
		
		sweepHand.show(g);
		minuteHand.show(g);
		hourHand.show(g);

	}

	public void setTime(int hour, int minute, int second, int dayTime) {
		this.hour = hour; 
		this.minute = minute; 
		this.second = second; 
		this.dayTime = dayTime; 
	}

	


	public void update() {
		
		if(OPERATION == mode) {
			GregorianCalendar calendar = new GregorianCalendar(); 
			second = calendar.get(Calendar.SECOND); 
			minute = calendar.get(Calendar.MINUTE);
			hour = calendar.get(Calendar.HOUR);
			dayTime = calendar.get(Calendar.AM_PM); 
			
		} 
		
		sweepHand.setSecond(second);
		minuteHand.setMinute(minute);
		hourHand.setHour(hour);

	}
	
	//hier Methode is darkness() ergaenzen
	
	public boolean isDarkness() {
		if((dayTime == Calendar.PM) && (hour <= 6) || (dayTime == Calendar.PM) && (hour > 9)) {
			return true; 
		} else {
			return false; 
		}
	}
	

}
