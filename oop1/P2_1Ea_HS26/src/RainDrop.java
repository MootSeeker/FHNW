import java.awt.Graphics;
import java.awt.Image;

import util.Utility;

public class RainDrop extends GraphicElement {

	private Image imDrop = Utility.loadResourceImage("droplet.png");
	private Image imCloud = Utility.loadResourceImage("cloud.png");

	public RainDrop(int x, int y) {
		super(x, y);

	}

	public void show(Graphics g) {
		g.drawImage(imDrop, x, y, null);
		g.drawImage(imCloud, 0, 0, 500, 200, null);

	}

}
