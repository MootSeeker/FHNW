import java.awt.Dimension;
import java.awt.Image;


import javax.swing.JFrame;

import util.Utility;

public class Application extends JFrame {
	private static final long serialVersionUID = 1L;
	private Image icon = Utility.loadResourceImage("monster.png");
	private HeaderPanel headerPanel = new HeaderPanel();

	public Application() {
	
		

		headerPanel.setPreferredSize(new Dimension(900, 600));
		add(headerPanel);
		pack();
		setTitle("Monster-Fight");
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
