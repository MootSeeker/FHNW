import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;

import javax.swing.JTextField;

import util.Utility;

public class TopPanel extends JPanel implements ActionListener,ItemListener{
	//
	private static final long serialVersionUID = 1L;
	private JButton btOperation = new JButton("Operation");
	private JButton btTest = new JButton("Test");
	private JTextField tfHour = new JTextField("10");
	private JTextField tfMinute = new JTextField("50");
	private JTextField tfSecond = new JTextField("30");
	
	private JComboBox<String> cbDayTime = new JComboBox<String>();
	private JComboBox<String> cbWeather = new JComboBox<String>();

	
	private Clock clock =new Clock(228, 398);
	private TowerPanel towerPanel = new TowerPanel(clock);
	
	public TopPanel() {
		setLayout(null);//gegeben
		
		add(towerPanel).setBounds(0, 0, 500, 700);
		
		add(btOperation).setBounds(10, 710, 100, 20);
		add(btTest).setBounds(10, 740, 100, 20);
		add(cbDayTime).setBounds(120, 740, 60, 20);
		cbDayTime.addItem("AM");
		cbDayTime.addItem("PM");
		
		add(tfHour).setBounds(200, 740, 40, 20);
		add(tfMinute).setBounds(250, 740, 40, 20);
		add(tfSecond).setBounds(300, 740, 40, 20);
		
		JLabel tr1 = new JLabel(":");
		add(tr1).setBounds(245, 740, 5, 20);
		JLabel tr2 = new JLabel(":");
		add(tr2).setBounds(295, 740, 5, 20);
		
		add(cbWeather).setBounds(10, 770, 100, 20);
		cbWeather.addItem("Nice");
		cbWeather.addItem("Rainy");
		
		
		cbDayTime.addItemListener(this);
		cbWeather.addItemListener(this);
		
		btOperation.addActionListener(this);
		btTest.addActionListener(this);
		
	}

	
	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource().equals(btOperation)) {
			clock.mode = Clock.OPERATION; 
		}
		
		if(e.getSource().equals(btTest)) {
			clock.mode = Clock.TEST; 
			int hr = Integer.parseInt(tfHour.getText()); 
			int min = Integer.parseInt(tfMinute.getText()); 
			int sec = Integer.parseInt(tfSecond.getText()); 
			int dt = ("AM" == cbDayTime.getSelectedItem().toString()) ? 1 : 0; 
			clock.setTime(hr, min, sec, dt);
		}
		
	}

	@Override
	public void itemStateChanged(ItemEvent e) {
		if(cbWeather.getSelectedItem().equals("Nice")) {
			towerPanel.isRaining = false; 
		} else if(cbWeather.getSelectedItem().equals("Rainy")) {
			towerPanel.isRaining = true;
		} else {
			towerPanel.isRaining = false; // Abfangen wenn fehler :)
		}
		
		System.out.println("Selected: " + towerPanel.isRaining); 
	}

	
	

}
