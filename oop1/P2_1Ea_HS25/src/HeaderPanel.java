import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class HeaderPanel extends JPanel implements ActionListener, ItemListener {
	
	private static final long serialVersionUID = 1L;
	private JButton btStartStop = new JButton("Start/Stop");
	private JLabel jlPoints = new JLabel("Points :");
	private PlayPanel playPanel = new PlayPanel(jlPoints);
	private JComboBox<String> cbLevel = new JComboBox<String>();
	private String[] items = {"1", "2", "3"};
	
	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	public HeaderPanel() {
		setLayout(null);//gegeben
		
		add(playPanel).setBounds(0, 0, 900, 500);
		add(btStartStop).setBounds(250, 550, 100, 30);
		add(cbLevel).setBounds(400, 550, 100, 30);
		for(int i = 0; i < items.length; i++) {
			cbLevel.addItem(items[i]);
		}
		JLabel level = new JLabel("Level");
		add(level).setBounds(400, 520, 100, 30); 
		add(jlPoints).setBounds(550, 550, 100, 30);
		
		btStartStop.addActionListener(this);
		cbLevel.addItemListener(this);
		
	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource().equals(btStartStop)) {
			playPanel.pause = !playPanel.pause; 
		}
		
	}

	/**
	 * <pre>
	 * - siehe Beilage
	 * </pre>
	 */
	@Override
	public void itemStateChanged(ItemEvent e) {
		if(e.getSource().equals(cbLevel)) {
			Avatar.level = Integer.parseInt(cbLevel.getSelectedItem().toString()); 	
			
			playPanel.levelChanged = true; 
		}
		
	}
	

}
