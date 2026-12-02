import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class ErbDemoPanel extends JPanel {
	private SmartPerson smartPerson;

	public ErbDemoPanel() {
		super();
		smartPerson = new SmartPerson("Hans-Heinrich");

	}
	
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Font fond = new Font("Arial", Font.BOLD, 15);//Definiert neuen Schriftart
		g.setFont(fond);
		smartPerson.anzeigen(g);

	}
}

class SmartPerson extends Person {
	private int x = 5;
	private int y = 0;

	public SmartPerson(String name) {
		super(name);
		x = 7;
	}

	@Override
	public void anzeigen(Graphics g) {
		g.drawString("Darf ich mich vorstellen: Ich heisse " + name, 10, 200);
		g.drawString("Meine Martrikelnummer lautet " + matrikelNumber, 10, 220);

	}
}

class Person {
	protected String name;
	protected int matrikelNumber = 16;

	public Person(String name) {
		super();

		this.name = name;
	}

	public void anzeigen(Graphics g) {
		g.drawString("ich bin der Mama-Anzeiger ", 10, 260);
	}
}

public class ErbDemoFrame extends JFrame {
	
	private ErbDemoPanel view = new ErbDemoPanel();

	public ErbDemoFrame() {
		view.setPreferredSize(new Dimension(600, 600));
		add(view);
		pack();
		setTitle("|FHNW|EIT|OOP|Vererbung|");
		setResizable(true);
		setVisible(true);
		setLocationRelativeTo(null);
	}

	public static void main(String args[]) {
		ErbDemoFrame frame = new ErbDemoFrame();
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}
