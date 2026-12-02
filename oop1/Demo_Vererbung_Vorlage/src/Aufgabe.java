
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

class TestPanel extends JPanel {
	// ToDo:Im Konstruktor der Klasse soll noch Registrierung des ActionListeners
	// erfolgen. Hierzu den JButton() bei der Deklaration erzeugen. Ein Ballon
	// muss nicht erzeugt werden
	

	public void paintComponent(Graphics g) {
		g.drawString("Hier gibt es nichts zu sehen", 50, 250);
	}

}

class Ballon {

}

class BildObjekt {

}

// muss nicht veraendert werden
public class Aufgabe extends JFrame {

	private TestPanel view = new TestPanel();

	public Aufgabe() {

		view.setPreferredSize(new Dimension(520, 520));
		add(view);
		pack();
		add(view);
		

		setTitle("|FHNW|EIT|OOP|Aufgabe|");
		setLocationRelativeTo(null);
		setResizable(true);
		setVisible(true);
	}

	public static void main(String args[]) {

		Aufgabe frame = new Aufgabe();
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

	}
}