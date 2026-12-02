import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class ErbDemoPanel extends JPanel {
	private SmartPerson smartPerson;
	private GlassPerson glassPerson; 

	public ErbDemoPanel() {
		super();
		smartPerson = new SmartPerson("Hans-Heinrich", 12);
		glassPerson = new GlassPerson("Charly", "Seestrasse 42", 123456, 42); 

	}
	
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Font fond = new Font("Arial", Font.BOLD, 15);	//Definiert neuen Schriftart
		g.setFont(fond);
		smartPerson.anzeigen(g);
		glassPerson.anzeigen(g);

	}
}

class GlassPerson extends Person {
	private String address; 
	private int telNumber; 

	public GlassPerson(String name, String address, int telNumber, int martikelNummer) {
		super(name, martikelNummer); 
		
		this.address = address; 
		this.telNumber = telNumber; 
	}

	@Override
	public void anzeigen(Graphics g) {
		g.drawString("Darf ich mich vorstellen: Ich heisse " + name, 10, 400);
		g.drawString("Meine Martrikelnummer lautet " + matrikelNumber, 10, 420);
		g.drawString("Meine Adresse lautet " + address, 10, 440);
		g.drawString("Meine Telefon Nummer lautet " + telNumber, 10, 460);
	}
}

class SmartPerson extends Person {
	private int x = 5;
	private int y = 0;

	public SmartPerson(String name) {
		super(name); 
		x = 7;
	}
	
	public SmartPerson(String name, int martikelNummer) {
		super(name, martikelNummer); 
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

	public Person(String name, int martikelNummer) {
		super();

		this.name = name;
		this.matrikelNumber = martikelNummer; 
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
