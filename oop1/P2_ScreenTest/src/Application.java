import java.awt.Dimension;
import java.awt.Image;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

import javax.swing.JFrame;

import util.Utility;

public class Application extends JFrame {
	private static final long serialVersionUID = 1L;
	private Image icon = Utility.loadResourceImage("icon.png");
	private TestPanel testPanel = new TestPanel();

	public Application() {

		testPanel.setPreferredSize(new Dimension(500, 800));
		add(testPanel);
		pack();
		setTitle("SCREENTEST");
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
