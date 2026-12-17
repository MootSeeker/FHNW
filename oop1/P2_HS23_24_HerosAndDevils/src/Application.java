import java.awt.Dimension;
import java.awt.Image;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;

import util.Utility;

public class Application extends JFrame {
	private static final long serialVersionUID = 1L;
	private Image icon = Utility.loadResourceImage("cake.png");
	private TopPanel topPanel = new TopPanel();

	public Application() {
	

		topPanel.setPreferredSize(new Dimension(900, 600));
		add(topPanel);
		pack();
		setTitle("Heros and Devils");
		setIconImage(icon);
		setResizable(false);
		setVisible(true);
		setLocationRelativeTo(null);

	}

	public static void main(String args[]) {     
		Application frame = new Application();
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

	}
 
}
