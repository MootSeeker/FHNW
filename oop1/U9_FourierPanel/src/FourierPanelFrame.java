import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class FourierPanel extends JPanel implements ActionListener {
	
	private JTextField tfAmp = new JTextField("1.0");
	private JTextField tfFreq = new JTextField("1.0");
	private JTextField tfHarm = new JTextField("10");
	private JComboBox<String> cbForm = new JComboBox<String>();
	private JButton btBerechne = new JButton("Berechne");
	private PlotPanel plotPanel = new PlotPanel();
	private double[] signal = {};

	/**
	 * <pre>
	 * - Baut GUI 
	 * - Registriert Listener
	 * </pre>
	 */
	public FourierPanel() {
		
		setLayout(null);

		// Build UI
		JLabel amplitude = new JLabel("Amplitude"); 
		amplitude.setBounds(50, 25, 125, 25);
		add(amplitude); // fügt das label zum Panel hinzu
		
		tfAmp.setBounds(175, 25, 125, 25);
		add(tfAmp); 
		
		// Create frequency label and position it with textbox
		JLabel frequence = new JLabel("Frequenz"); 
		frequence.setBounds(350, 25, 125, 25);
		add(frequence); 
		tfFreq.setBounds(475, 25, 125, 25);
		add(tfFreq); 
		
		// Create signal form label and drop down list
		JLabel signalForm = new JLabel("Signalform"); 
		signalForm.setBounds(50, 75, 125, 25);
		add(signalForm); 
		cbForm.setBounds(175, 75, 125, 25);
		cbForm.addItem("Rechteck");
		cbForm.addItem("Dreieck");
		cbForm.addItem("Sägezahn");
		cbForm.addItem("Sinus");
		add(cbForm); 
		
		// Create harming label and position it with textbox
		JLabel harmonic = new JLabel("#Harmonische"); 
		harmonic.setBounds(350, 75, 125, 25); 
		add(harmonic); 
		tfHarm.setBounds(475, 75, 125, 25);
		add(tfHarm); 
		
		// Position panel and set border so it is visible at the beginning
		plotPanel.setBounds(25, 125, 650, 400);
		plotPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		add(plotPanel); 
		
		// Position button 
		btBerechne.setBounds(25, 550, 650, 25);
		add(btBerechne); 

		// Link action listener to button 
		btBerechne.addActionListener(this);
	}

	/**
	 * <pre>
	 * - Liest Information aus GUI aus und legt sie in entsprechenden lokalen Var. ab.
	 * - Verzweigung cbForm.getSelectedIndex():
	 *   - Fall 0:
	 *     - signal gleich berechneRechteck() mit entsprechenden Parametern berechnen.
	 *   - Fall 1:
	 *     - signal gleich berechneDreieck() mit entsprechenden Parametern berechnen.
	 *   - Fall 2:
	 *     - signal gleich berechneSaegezahn() mit entsprechenden Parametern berechnen.
	 *   - default:
	 *     - signal gleich berechneRechteck() mit entsprechenden Parametern berechnen.
	 * - Setzt Signal des PlotPanels mittels setSignal().
	 * - Loest Neuzeichnen aus.
	 * </pre>
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		
		int N = 620; // Anzahl Punkte auf der x Achse
		
		double amplitude = (double)Double.parseDouble(tfAmp.getText());
		double frequency = (double)Double.parseDouble(tfFreq.getText()); 
		int harmonic = Integer.parseInt(tfHarm.getText());

		switch( cbForm.getSelectedIndex( ))
		{
		case 0: 
			System.out.println("Selected Rechteck!");
			signal = berechneRechteck(amplitude, frequency, harmonic, N);  
			break; 
			
		case 1: 
			System.out.println("Selected Dreieck!");
			signal = berechneDreieck(amplitude, frequency, harmonic, N); 
			break; 
			
		case 2: 
			System.out.println("Selected Sägezahn!");
			signal = berechneSaegezahn(amplitude, frequency, harmonic, N); 
			break; 
			
		case 3: 
			System.out.println("Selected Sinus!");
			signal = berechneSinus(amplitude, frequency, harmonic, N); 
			break; 
			
		default: 
				System.out.println("No item selected!"); 
				signal = berechneRechteck(amplitude, frequency, harmonic, N);
			break; 
		}
		
		plotPanel.setSignal(signal); 
		plotPanel.repaint(); 

	}

	/**
	 * <pre>
	 * 	-Berechnet aufgrund der Parameter Rechtecksignal
	 * </pre>
	 */
	private double[] berechneRechteck(double amp, double freq, int nHarm, int N) {
		
		double[] y = new double[N];

		for(int i = 0; i < y.length; i++) {
			double t = (double) i / (N - 1);
			y[i] = 0;
			for(int k = 1; k <= nHarm; k++) {
				y[i] += Math.sin(2 * Math.PI * freq * (2*k-1)*t) / (2*k-1); 
			}
			y[i] *= (4 * amp) / Math.PI;
		}
		
		return y;
	}

	/**
	 * <pre>
	 * 	-Berechnet aufgrund der Parameter Dreiecksignal
	 * </pre>
	 */
	private double[] berechneDreieck(double amp, double freq, int nHarm, int N) {
		
		double[] y = new double[N];

		for(int i = 0; i < y.length; i++) {
			double t = (double) i / (N - 1);
			y[i] = 0;
			for(int k = 1; k <= nHarm; k++) {
				y[i] += Math.pow(-1, k+1) * Math.sin(2 * Math.PI * freq * (2*k-1)*t) 
						/ Math.pow((2*k-1), 2); 
			}
			y[i] *= (4 * amp) / Math.PI;
		}
		
		return y;
	}

	/**
	 * <pre>
	 * 	-Berechnet aufgrund der Parameter Saegezahnsignal
	 * </pre>
	 */
	private double[] berechneSaegezahn(double amp, double freq, int nHarm, int N) {
		
		double[] y = new double[N];

		for(int i = 0; i < y.length; i++) {
			double t = (double) i / (N - 1);
			y[i] = 0;
			for(int k = 1; k <= nHarm; k++) {
				y[i] += Math.pow(-1, k+1) * Math.sin(2 * Math.PI * freq * k*t) 
						/ k; 
			}
			y[i] *= (2 * amp) / Math.PI;
		}
		
		return y;
	}
	
	/**
	 * <pre>
	 * 	-Berechnet aufgrund der Parameter Sinus signal
	 * </pre>
	 */
	private double[] berechneSinus(double amp, double freq, int nHarm, int N) {
		
		double[] y = new double[N];

		for (int n = 0; n < N; n++) {
	        double t = (double) n / (N - 1);              // Zeit von 0.0 bis 1.0
	        y[n] = amp * Math.sin(2 * Math.PI * freq * t);
	    }

		return y;
	}

}

public class FourierPanelFrame extends JFrame {
	
	private Image icon = Utility.loadResourceImage("Fourier.png");
	private FourierPanel view = new FourierPanel();

	public FourierPanelFrame() {
		
		view.setPreferredSize(new Dimension(720, 720));
		add(view);
		pack();
		setIconImage(icon);
		setTitle("|FHNW|EIT|OOP|Fourier-Panel|");
		setLocationRelativeTo(null);
		setResizable(true);
		setVisible(true);
	}

	public static void main(String[] args) {
		
		FourierPanelFrame frame = new FourierPanelFrame();
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

	}
}