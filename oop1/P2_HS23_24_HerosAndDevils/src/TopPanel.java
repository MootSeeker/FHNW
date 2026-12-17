
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class TopPanel extends JPanel implements ActionListener, ItemListener {
	
	private JButton btChange = new JButton("Change Feature");
	private JComboBox<String> cbCandidate = new JComboBox<String>();
	private JTextField tfFeature = new JTextField();
	private JTextField tfPoints = new JTextField();
	private CakePanel cakePanel = new CakePanel(tfPoints);
	private String[] items = { "Terminator", "Darth Vader", "Greta", "Hannibal", "Dozent" };
	private int index;

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	public TopPanel() {
		setLayout(null);// gegeben
		
		add(cakePanel).setBounds(0, 0, 700, 600);
		
		JLabel candidate = new JLabel("Candidate"); 
		add(candidate).setBounds(720, 300, 100, 40);
		
		add(cbCandidate).setBounds(720, 330, 120, 20);
		for(int i = 0; i < items.length; i++) {
			cbCandidate.addItem(items[i]);
		}
		
		JLabel feature = new JLabel("Feature"); 
		add(feature).setBounds(720, 360, 100, 40);
		
		add(tfFeature).setBounds(720, 390, 120, 20);
		add(btChange).setBounds(720, 420, 140, 30);
		
		JLabel points = new JLabel("Points"); 
		add(points).setBounds(720, 450, 100, 40);
		add(tfPoints).setBounds(720, 480, 120, 20);
		
		cbCandidate.addItemListener(this);
		btChange.addActionListener(this);
	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);// gegeben

		g.drawImage(cakePanel.candidates[index].getImage(), 720, 50, 150, 200, null); 
		
		if(cakePanel.candidates[index].devil) {
			tfFeature.setText("Devil");
		} else {
			tfFeature.setText("Hero");
		}
	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		if(cakePanel.candidates[index].devil) {
			cakePanel.candidates[index].devil = false; 
		} else {
			cakePanel.candidates[index].devil = true; 
		}
		
		repaint(); 
	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	@Override
	public void itemStateChanged(ItemEvent e) {
		index = cbCandidate.getSelectedIndex(); 
		repaint(); 
	}

}
