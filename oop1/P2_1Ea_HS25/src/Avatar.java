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
		super(x, y, image);  
		
		setVelocity();

	}
	
	//----->
	/**
	 * <pre>
	 * - hier noch Methode sign() nach Aufgabenstellung ergaenzen
	 * </pre>
	 */
	private int sign() {
		return (Math.random() < 0.5) ? 1 : -1;
	}
	
	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	public void setVelocity() {
		vx = sign() * 8 * level; 
		vy = sign() * 8 * level; 
	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	public void show(Graphics g) {
		super.show(g);
	}

	
	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	public void filtPos(int xSetValue, int ySetValue, double alpha) {
		x = (int)(alpha * x + (1 - alpha) * xSetValue); 
		y = (int)(alpha * y + (1 - alpha) * ySetValue); 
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
