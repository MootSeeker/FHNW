import java.awt.Dimension;
import java.awt.Image;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

import javax.swing.JFrame;

import util.Utility;

public class Application extends JFrame {
	private static final long serialVersionUID = 1L;
	private Image icon = Utility.loadResourceImage("icon.png");
	private TopPanel topPanel = new TopPanel();

	public Application() {

		topPanel.setPreferredSize(new Dimension(500, 800));
		add(topPanel);
		pack();
		setTitle("Zytglogge");
		setIconImage(icon);
		setResizable(false);
		setVisible(true);
		setLocationRelativeTo(null);
//		topPanel.addMouseMotionListener(new MouseMotionAdapter() {
//			public void mouseMoved(MouseEvent e) {
//				System.out.println("x: " + e.getX() + " y: " + e.getY());
//			}
//		});;

	}

	public static void main(String args[]) {
		Application frame = new Application();
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		

	}

}
