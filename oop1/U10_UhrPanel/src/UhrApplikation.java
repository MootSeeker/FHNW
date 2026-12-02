import java.awt.Color;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;

public class UhrApplikation extends JFrame {
	private static final long serialVersionUID = 1L;
	private Image icon = Utility.loadResourceImage("heart.png");
	private UhrPanel view = new UhrPanel();

	public UhrApplikation() {
		view.setPreferredSize(new Dimension(410, 175));
		add(view);
		pack();//Causes this Window to be sized to fit the preferred size and layouts of its subcomponents
		setIconImage(icon);
		setTitle("|FHNW|OOP|7 - Segment - Uhr|");
		setForeground(Color.red);
		setBackground(Color.black);
		setResizable(false);
		setVisible(true);
		setLocationRelativeTo(null);//damit frame in Bildschirmmitte
	}
 
	public static void main(String[] args) {
		UhrApplikation frame = new UhrApplikation();
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//damit Fenster wie gewohnt geschlossen werden kann
	}
}
