import java.awt.Color;
import java.awt.Dimension;
import java.awt.Image;

import javax.swing.JFrame;

public class PingPongApplikation extends JFrame {
	private Image icon = Utility.loadResourceImage("ball.png");
	private TopViewPanel view = new TopViewPanel();

	public PingPongApplikation() {
		view.setPreferredSize(new Dimension(1000, 700));
		setTitle("Ping-Pong-Game");
		setIconImage(icon);
		view.setBackground(new Color(224, 224, 224));
		add(view);
		pack();//Causes this Window to be sized to fit the preferred size and layouts of its subcomponents
		setResizable(false);
		setVisible(true);
		setLocationRelativeTo(null);//damit frame in Bildschirmmitte
	}

	public static void main(String args[]) {
		PingPongApplikation frame = new PingPongApplikation();
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//damit Fenster wie gewohnt geschlossen werden kann
	}
}
