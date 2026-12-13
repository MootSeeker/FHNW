import java.awt.Graphics;

public class Avatar extends Sprite {
	// 17
	protected int vx;
	protected int vy;
	public static int level = 1;


	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	public Avatar(int x, int y, String image) {
		this.vx = x; 
		this.vy = y; 
		

	}
	
	//----->
	/**
	 * <pre>
	 * - hier noch Methode sign() nach Aufgabenstellung ergaenzen
	 * </pre>
	 */
	
	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	public void setVelocity() {
		
	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	public void show(Graphics g) {
		
	}

	
	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	public void filtPos(int xSetValue, int ySetValue, double alpha) {
		
	}

		
	

	// ----bereits implementiert---------------------------------------
	
	public void grow() {
		//1
		size = size + 5;
	}
	
	public void update() {
		x += vx;
		y += vy;
		if (x < 0 + size / 2) {
			vx *= -1;
			x = size / 2;
		}
		if (x > PlayPanel.WIDTH - size / 2) {
			vx *= -1;
			x = PlayPanel.WIDTH - size / 2;
		}
		if (y < 0 + size / 2) {
			vy *= -1;
			y = size / 2;
		}

		if (y > PlayPanel.HEIGHT - size / 2) {
			vy *= -1;
			y = PlayPanel.HEIGHT - size / 2;
		}

	}
}
