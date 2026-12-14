/*
 *  >>> FÜR DIE PRÜFUNG: Spickzettel.java öffnen (kurze Rezepte nach Aufgabe). <<<
 *  Diese Datei ist das ausführliche NACHSCHLAGEWERK mit Demo (Run) und Selbsttests.
 *
 * =====================================================================================
 *  OOP1 – PRÜFUNGS-SAMMLUNG: KNIFFLIGKEITEN, FORMELN, MATRIZEN, BEWEGUNG, KURVEN
 * =====================================================================================
 *
 *  Gesammelt aus allen Projekten des Semesters (U2 … U11, Demos, Muster-Lösungen).
 *  Alles hier KOMPILIERT. Starten (Run) öffnet eine Demo, in der ein Ball jeder
 *  Kurve folgt (Parabel, e-Funktion, Sinus, Kreis, Wurf …), und druckt die
 *  Matrix-Tests in die Konsole.
 *
 *  SUCHEN: Ctrl+F nach dem Tag in eckigen Klammern, z.B.  [K05]  oder nach
 *          Stichworten wie  #PARABEL  #EFUNKTION  #MATRIX  #KOLLISION
 *
 *  ┌──────┬─────────────────────────────────────────────────────────────────────────┐
 *  │ Tag  │ Inhalt                                                                  │
 *  ├──────┼─────────────────────────────────────────────────────────────────────────┤
 *  │ [K01]│ Rechnen in Java: int-Division, Casts, Runden, Zufall, Modulo  #CAST     │
 *  │ [K02]│ Formeln programmieren (Physik/ET/Mathe)  #FORMEL #RNETZ #BMI #QUADGL    │
 *  │ [K03]│ Matrizen & Arrays: +, *, Transponierte, Det, Gauss, Pascal  #MATRIX     │
 *  │ [K04]│ Welt-Koordinaten -> Pixel (y-Achse zeigt NACH UNTEN!)  #KOORDINATEN     │
 *  │ [K05]│ Kurven: Gerade, Parabel, e-Funktion, Sinus, Kreis, Spirale  #KURVE      │
 *  │ [K06]│ Bewegung: Timer-Muster, Geschwindigkeit, Wurf, Ziel, Rotation #BEWEGUNG │
 *  │ [K07]│ Kollision & Abprallen (Rand, Rechteck, Kreis, Pong)  #KOLLISION         │
 *  │ [K08]│ Funktionen plotten mit drawPolyline, Achsen  #PLOT                      │
 *  │ [K09]│ Fourier-Reihen (Rechteck, Dreieck, Sägezahn)  #FOURIER                  │
 *  │ [K10]│ OOP: Vererbung BildObjekt->BewegtesObjekt->Ball, super, this  #OOP      │
 *  │ [K11]│ Events: Button, Maus, Tastatur, ComboBox, Textfeld  #EVENT              │
 *  │[K11b]│ Maus & Tastatur komplett: implements, Ziehen, Fokus, flüssig  #MAUS     │
 *  │[K11c]│ Toggle: pause = !pause; Ternär ? :, Modulo-Zyklus  #TOGGLE              │
 *  │ [K12]│ GUI-Grundgerüst & Zeichnen (Frame/Panel, Polygon, Text)  #GUI           │
 *  │      │   + add-Muster: setBounds allein zeigt NICHTS, add() nötig  #ADD        │
 *  │ [K13]│ Stolperfallen aus den EIGENEN Projekten (echte Bugs!)  #BUG             │
 *  │ [K14]│ Fehlermeldungen -> Ursache  #FEHLER                                     │
 *  │ [K15]│ Strings vergleichen: equals, Teile, substring, indexOf  #STRING         │
 *  │ [K16]│ Umwandeln: String->int (parseInt), double, char, GUI  #PARSE            │
 *  │ [K99]│ DEMO: KurvenDemoPanel (alle Kurven animiert)  #DEMO                     │
 *  └──────┴─────────────────────────────────────────────────────────────────────────┘
 *
 *  DIE 8 WICHTIGSTEN REGELN (falls du nur eine Minute hast):
 *   0. Strings IMMER mit s.equals("x") vergleichen, nie mit ==.  Teile: [K15]
 *   1. int / int  ist ganzzahlig:  1/2 == 0,  4/3*PI*r*r*r ist FALSCH -> 4.0/3.
 *   2. y wächst NACH UNTEN. "Nach oben bewegen" = y verkleinern.
 *   3. Positionen bei Bewegung als DOUBLE speichern, erst beim Zeichnen (int) casten.
 *   4. Bewegung: Timer ändert Zustand + repaint(). paintComponent zeichnet NUR.
 *      Keine Schleife/Animation in paintComponent!
 *   5. Math.sin/cos brauchen RADIANT: Math.toRadians(grad).
 *   6. Math.log = ln (natürlicher Log), Math.log10 = log10, Math.exp(x) = e^x.
 *   7. Matrix C = A*B:  C[i][j] += A[i][k] * B[k][j]   (k läuft über Spalten von A).
 */

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Polygon;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Vector;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class Kniffligkeiten {

	/** Startet Matrix-Selbsttest (Konsole) und die Kurven-Demo [K99]. */
	public static void main(String[] args) {
		K03_Matrizen.selbsttest();
		K02_Formeln.selbsttest();
		K15_Strings.selbsttest();
		K11c_Toggle.selbsttest();
		K16_Umwandlungen.selbsttest();

		KurvenDemoFrame frame = new KurvenDemoFrame();
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

	// =================================================================================
	// [K01] RECHNEN IN JAVA: int-Division, Casts, Runden, Zufall, Modulo   #CAST #RUNDEN
	// =================================================================================
	static class K01_Rechnen {

		static void beispiele() {
			// --- int-Division ------------------------------------------------- #INTDIV
			int a = 7, b = 2;
			int q = a / b;              // 3   (Rest wird abgeschnitten, NICHT gerundet)
			int r = a % b;              // 1   (Modulo = Rest)
			double d1 = a / b;          // 3.0 !! Division passiert ZUERST als int
			double d2 = (double) a / b; // 3.5 richtig: einen Operanden casten
			double d3 = a / 2.0;        // 3.5 richtig: Literal mit .0
			double kugel = 4.0 / 3 * Math.PI * Math.pow(2, 3); // 4/3 wäre 1 !!

			// typische Falle: Zeit/Anteil in Schleife
			int N = 620;
			int i = 10;
			double t_falsch = i / (N - 1);            // 0.0 für alle i < N-1
			double t_richtig = (double) i / (N - 1);  // 0.0162...

			// Falle in Ballon.flaeche(): d ist int -> d/2 abgeschnitten
			int d = 51;
			double fl_falsch = Math.PI * Math.pow(d / 2, 2);   // nimmt 25 statt 25.5
			double fl_richtig = Math.PI * Math.pow(d / 2.0, 2);

			// --- Casts ------------------------------------------------------- #CAST
			int x = (int) 3.99;            // 3   (abschneiden, nicht runden)
			int xNeg = (int) -3.99;        // -3  (Richtung 0!)
			int gerundet = (int) Math.round(3.5); // 4   Math.round liefert long -> casten
			int y = (int) (getHoehe() * 0.75);    // Klammer um ganzen Ausdruck!
			// int y = (int) getHoehe() * 0.75;   // FEHLER: double -> int geht nicht
			float f = 12.25f;              // float-Literal braucht f
			// float f2 = 12.25;           // FEHLER: 12.25 ist double

			// compound assignment castet versteckt!  #VERSTECKTERCAST
			int pos = 100;
			pos += 0.5;   // pos bleibt 100 !  (= (int)(100 + 0.5))
			pos += -1.5;  // pos wird 98 (98.5 -> 98) -> Bewegung asymmetrisch
			// => Positionen bei Bewegung als double speichern, siehe [K06]

			// --- Runden auf n Stellen ---------------------------------------- #RUNDEN
			double wert = 3.14159;
			double r1 = Math.round(wert * 10) / 10.0;     // 3.1   (1 Stelle)
			double r2 = Math.round(wert * 100) / 100.0;   // 3.14  (2 Stellen)
			// Math.round(wert*10)/10  -> long/int Division -> 3 !!  (.0 nicht vergessen)
			String s = String.format("%.2f", wert);       // "3.14" nur für Anzeige
			// Achtung: String.format nutzt Ländereinstellung -> evtl. "3,14";
			// Double.parseDouble("3,14") wirft dann NumberFormatException.
			double aufrunden = Math.ceil(2.1);   // 3.0
			double abrunden = Math.floor(2.9);   // 2.0

			// --- Zufall ------------------------------------------------------ #ZUFALL
			// Math.random() liefert [0, 1)  (0 inklusive, 1 exklusive)
			int w6 = (int) (Math.random() * 6) + 1;          // 1..6
			int von = -10, bis = -5;
			int z = (int) (von + (bis - von + 1) * Math.random()); // von..bis (inkl.) PONG
			// Achtung bei negativen Zahlen: (int) schneidet Richtung 0 ab,
			// besser: von + (int)((bis - von + 1) * Math.random())
			int z2 = von + (int) ((bis - von + 1) * Math.random());
			double zd = 2.5 + Math.random() * (7.5 - 2.5);  // double in [2.5, 7.5)
			// Zufälliges Array-Element:
			Color[] farben = { Color.RED, Color.GREEN, Color.BLUE };
			Color zufall = farben[(int) (Math.random() * farben.length)];
			// Zufällige Position so, dass Objekt (Grösse G) ganz sichtbar ist:
			int G = 80, breite = 600, hoehe = 400;
			int px = (int) (Math.random() * (breite - G));       // linke obere Ecke
			int pxMitte = G / 2 + (int) (Math.random() * (breite - G)); // Mitte

			// --- Modulo-Tricks ----------------------------------------------- #MODULO
			boolean gerade = (a % 2 == 0);
			int einer = 47 % 10;      // 7   Ziffer extrahieren (Uhr: sekunde % 10)
			int zehner = 47 / 10;     // 4   (Uhr: sekunde / 10)
			int xWrap = (650 + 1) % 600;  // 51: läuft rechts raus -> links wieder rein
			// Achtung: (-5) % 3 == -2 in Java (negativ!). Sicher: ((v % n) + n) % n
			int xWrapNeg = ((-5 % 600) + 600) % 600;   // 595

			// --- Vergleich von double ----------------------------------------- #EPS
			boolean gleich_falsch = (0.1 + 0.2 == 0.3);              // false !!
			boolean gleich_richtig = Math.abs((0.1 + 0.2) - 0.3) < 1e-9;  // true

			// --- Strings <-> Zahlen ------------------------------------------- #PARSE
			int n = Integer.parseInt("42");
			double dd = Double.parseDouble("1.5");         // Punkt, kein Komma!
			String s1 = "" + n;                            // Zahl -> String
			String s2 = Integer.toString(n);
			String s3 = String.valueOf(dd);
			// Achtung: "Summe " + 1 + 2  ergibt "Summe 12" !   -> "Summe " + (1 + 2)
			String falle = "Summe " + 1 + 2;
			String ok = "Summe " + (1 + 2);

			// --- Wertebereiche ----------------------------------------------- #OVERFLOW
			int max = Integer.MAX_VALUE;   // 2147483647
			int ueberlauf = max + 1;       // -2147483648  (kein Fehler, still!)
			long gross = (long) max + 1;   // 2147483648 richtig

			unbenutzt(q, r, d1, d2, d3, kugel, t_falsch, t_richtig, fl_falsch, fl_richtig, x, xNeg,
					gerundet, y, f, pos, r1, r2, s, aufrunden, abrunden, w6, z, z2, zd, zufall, px,
					pxMitte, gerade, einer, zehner, xWrap, xWrapNeg, gleich_falsch, gleich_richtig,
					n, dd, s1, s2, s3, falle, ok, ueberlauf, gross);
		}

		/** Sicheres Einlesen aus einem Textfeld (fängt Tippfehler ab). #PARSE */
		static double leseDouble(JTextField tf, double standard) {
			try {
				return Double.parseDouble(tf.getText().trim().replace(',', '.'));
			} catch (NumberFormatException e) {
				return standard;
			}
		}

		/** Begrenzen (clamp) auf [min, max] – z.B. Schläger, BMI-Index.  #CLAMP */
		static int begrenzen(int wert, int min, int max) {
			if (wert < min) {
				return min;
			}
			if (wert > max) {
				return max;
			}
			return wert;
			// Kurzform: return Math.max(min, Math.min(max, wert));
		}

		private static double getHoehe() {
			return 600;
		}
	}

	// =================================================================================
	// [K02] FORMELN PROGRAMMIEREN   #FORMEL
	// =================================================================================
	// Vorgehen: Formel auf Papier -> Klammern bewusst setzen -> double verwenden
	// -> Hilfsvariablen für Teilergebnisse (lesbar & debugbar!) -> mit Testwert prüfen.
	//
	// Math-Spickzettel:  #MATH
	//   Math.pow(b, e)  b^e          Math.sqrt(x)   Wurzel      Math.cbrt(x)  3. Wurzel
	//   Math.exp(x)     e^x          Math.log(x)    ln(x)       Math.log10(x) log10(x)
	//   Math.sin/cos/tan (RADIANT)   Math.asin/acos/atan -> Radiant
	//   Math.atan2(dy, dx)  Winkel eines Vektors (alle 4 Quadranten!)
	//   Math.hypot(dx, dy)  sqrt(dx²+dy²)   Math.abs(x)   Math.signum(x)  -1/0/1
	//   Math.toRadians(g)  Math.toDegrees(rad)   Math.PI   Math.E
	//   Math.max(a,b)  Math.min(a,b)  Math.round  Math.floor  Math.ceil
	//   log_b(x) = Math.log(x) / Math.log(b)
	// =================================================================================
	static class K02_Formeln {

		// --- Elektrotechnik ------------------------------------------------- #RNETZ
		static double seriell(double r1, double r2) {
			return r1 + r2;
		}

		static double parallel(double r1, double r2) {
			return (r1 * r2) / (r1 + r2);          // Produkt durch Summe
		}

		static double parallel(double[] r) {       // beliebig viele: 1/R = Σ 1/Ri
			double summe = 0;
			for (int i = 0; i < r.length; i++) {
				summe += 1.0 / r[i];                // 1.0 !! nicht 1
			}
			return 1.0 / summe;
		}

		/**
		 * U4 R-Netzwerk (Muster): R0, R1, R2 in Serie, dazu R3 || R4. Gesucht: U über R2.
		 * I = U / Rtot ;  U2 = I * R2 ; gerundet auf 1 Stelle.
		 */
		static double spannungUeberR2(double r0, double r1, double r2, double r3, double r4, double u) {
			double rTot = r0 + r1 + r2 + parallel(r3, r4);
			double strom = u / rTot;
			double u2 = strom * r2;
			return Math.round(u2 * 10) / 10.0;
		}

		/** Spannungsteiler: Uaus = Uein * R2 / (R1 + R2) */
		static double spannungsteiler(double uEin, double r1, double r2) {
			return uEin * r2 / (r1 + r2);
		}

		/** RC-Glied laden: u(t) = U0 * (1 - e^(-t/τ)),  τ = R*C   #EFUNKTION */
		static double rcLaden(double u0, double t, double r, double c) {
			double tau = r * c;
			return u0 * (1 - Math.exp(-t / tau));
		}

		/** RC-Glied entladen: u(t) = U0 * e^(-t/τ) */
		static double rcEntladen(double u0, double t, double r, double c) {
			return u0 * Math.exp(-t / (r * c));
		}

		/** Leistung P = U² / R */
		static double leistung(double u, double r) {
			return u * u / r;
		}

		// --- BMI (U6) -------------------------------------------------------- #BMI
		/** BMI = Gewicht / Grösse²  (Grösse in METER: cm / 100.0 !) */
		static double bmi(double groesseCm, double gewichtKg) {
			double groesseM = groesseCm / 100.0;
			return Math.round(gewichtKg / Math.pow(groesseM, 2) * 10.0) / 10.0;
		}

		/** Linear abbilden + begrenzen: index = round(5/16 * (bmi - 17)), 0..5 */
		static int bmiBildIndex(double bmi) {
			int index = (int) Math.round(5.0 / 16.0 * (bmi - 17.0));  // 5/16 wäre 0 !!
			return K01_Rechnen.begrenzen(index, 0, 5);
		}

		/**
		 * Allgemein: Wert linear von Bereich [inMin,inMax] auf [outMin,outMax] abbilden.  #MAP
		 * Das ist DIE Formel für Skalierung, Pixel-Umrechnung, Index-Berechnung, Farbe…
		 */
		static double map(double wert, double inMin, double inMax, double outMin, double outMax) {
			return outMin + (wert - inMin) * (outMax - outMin) / (inMax - inMin);
		}

		// --- Mathe ----------------------------------------------------------- #QUADGL
		/** Quadratische Gleichung a x² + b x + c = 0. Gibt 0, 1 oder 2 Lösungen zurück. */
		static double[] quadratischeGleichung(double a, double b, double c) {
			double diskriminante = b * b - 4 * a * c;
			if (diskriminante < 0) {
				return new double[0];                        // keine reelle Lösung
			} else if (diskriminante == 0) {
				return new double[] { -b / (2 * a) };       // (2*a) KLAMMERN!
			} else {
				double w = Math.sqrt(diskriminante);
				return new double[] { (-b + w) / (2 * a), (-b - w) / (2 * a) };
			}
		}

		/** Abstand zweier Punkte (Pythagoras) */
		static double abstand(double x1, double y1, double x2, double y2) {
			return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
			// oder: Math.hypot(x2 - x1, y2 - y1)
		}

		/** Winkel von Punkt 1 zu Punkt 2 in Grad (Bildschirm: y nach unten!) */
		static double winkelGrad(double x1, double y1, double x2, double y2) {
			return Math.toDegrees(Math.atan2(y2 - y1, x2 - x1));
		}

		static long fakultaet(int n) {             // long, weil schnell gross!
			long f = 1;
			for (int i = 2; i <= n; i++) {
				f *= i;
			}
			return f;
		}

		static long fakultaetRekursiv(int n) {      // Rekursion braucht Abbruch!
			if (n <= 1) {
				return 1;
			}
			return n * fakultaetRekursiv(n - 1);
		}

		static long binomial(int n, int k) {        // n über k (= Pascal-Dreieck)
			return fakultaet(n) / (fakultaet(k) * fakultaet(n - k));
		}

		static int ggT(int a, int b) {              // Euklid
			while (b != 0) {
				int rest = a % b;
				a = b;
				b = rest;
			}
			return a;
		}

		static boolean istPrim(int n) {
			if (n < 2) {
				return false;
			}
			for (int i = 2; i * i <= n; i++) {
				if (n % i == 0) {
					return false;
				}
			}
			return true;
		}

		/** Fibonacci: 1 1 2 3 5 8 … (n-tes Glied, n ab 1) */
		static int fibonacci(int n) {
			int a = 0, b = 1;
			for (int i = 1; i < n; i++) {
				int neu = a + b;
				a = b;
				b = neu;
			}
			return b;
		}

		static int quersumme(int zahl) {
			int summe = 0;
			while (zahl > 0) {
				summe += zahl % 10;    // letzte Ziffer
				zahl /= 10;            // letzte Ziffer weg
			}
			return summe;
		}

		/** Summe 1..n  =  n(n+1)/2   (Gauss) */
		static int gaussSumme(int n) {
			return n * (n + 1) / 2;
		}

		/** Mittelwert, Standardabweichung */
		static double mittelwert(double[] werte) {
			double summe = 0;
			for (double w : werte) {
				summe += w;
			}
			return summe / werte.length;
		}

		static double standardabweichung(double[] werte) {
			double m = mittelwert(werte);
			double summe = 0;
			for (double w : werte) {
				summe += (w - m) * (w - m);
			}
			return Math.sqrt(summe / werte.length);   // (n-1) für Stichprobe
		}

		/** Kuchenrechner-Prinzip: Menge = Referenzmenge * Ist / Referenz (Dreisatz) */
		static double dreisatz(double referenzMenge, double istGewicht, double referenzGewicht) {
			return referenzMenge * istGewicht / referenzGewicht;   // double -> keine int-Falle
		}

		// --- Physik ---------------------------------------------------------- #PHYSIK
		static final double G = 9.81;

		/** freier Fall: s = 1/2 g t² */
		static double fallweg(double t) {
			return 0.5 * G * t * t;            // 1/2 wäre 0 !!
		}

		/** schiefer Wurf: Position zur Zeit t (Welt-Koordinaten, y nach OBEN) */
		static double[] wurf(double v0, double winkelGrad, double t) {
			double w = Math.toRadians(winkelGrad);
			double x = v0 * Math.cos(w) * t;
			double y = v0 * Math.sin(w) * t - 0.5 * G * t * t;
			return new double[] { x, y };
		}

		/** Wurfweite auf gleicher Höhe: v0² sin(2α) / g */
		static double wurfweite(double v0, double winkelGrad) {
			return v0 * v0 * Math.sin(2 * Math.toRadians(winkelGrad)) / G;
		}

		static double celsiusZuFahrenheit(double c) {
			return c * 9.0 / 5.0 + 32;       // 9/5 wäre 1 !!
		}

		static void selbsttest() {
			System.out.println("===== [K02] Formeln Selbsttest =====");
			System.out.println("R-Netz U2 (10,10,10,20,20,10V) = " + spannungUeberR2(10, 10, 10, 20, 20, 10) + " V (erwartet 2.5)");
			System.out.println("BMI 170cm/80kg = " + bmi(170, 80) + "  Index " + bmiBildIndex(bmi(170, 80)));
			System.out.println("x^2-3x+2=0 -> " + Arrays.toString(quadratischeGleichung(1, -3, 2)));
			System.out.println("ggT(48,18)=" + ggT(48, 18) + "  6!=" + fakultaet(6) + "  fib(10)=" + fibonacci(10));
			System.out.println("RC laden nach 1 tau: " + rcLaden(10, 1e-3, 1000, 1e-6) + " V (63%)");
			System.out.println("map(5, 0,10, 100,200) = " + map(5, 0, 10, 100, 200));
		}
	}

	// =================================================================================
	// [K03] MATRIZEN & ARRAYS   #MATRIX #ARRAY
	// =================================================================================
	// Merke:
	//  - int[][] m = new int[ZEILEN][SPALTEN];   m[zeile][spalte]
	//  - m.length = Anzahl Zeilen,  m[0].length = Anzahl Spalten
	//  - Initialisierung direkt:  int[][] a = { {1,2,3}, {4,5,6} };   (2x3)
	//  - Neue Arrays sind mit 0 / 0.0 / false / null gefüllt.
	//  - Array-Variablen sind REFERENZEN:  int[][] b = a;  -> b und a sind DIESELBE Matrix!
	//    Methoden, die ein Array bekommen, verändern das Original (fillarray(tabelle)).
	//  - Schleifengrenze: i < m.length  (NICHT <=)  sonst ArrayIndexOutOfBoundsException
	//  - Bei nicht-quadratischen Matrizen innere Schleife: j < m[i].length !
	// =================================================================================
	static class K03_Matrizen {

		/** A + B (gleiche Grösse) */
		static int[][] addieren(int[][] a, int[][] b) {
			int zeilen = a.length;
			int spalten = a[0].length;
			int[][] c = new int[zeilen][spalten];
			for (int i = 0; i < zeilen; i++) {
				for (int j = 0; j < spalten; j++) {
					c[i][j] = a[i][j] + b[i][j];
				}
			}
			return c;
		}

		/** Skalar * A */
		static double[][] skalar(double s, double[][] a) {
			double[][] c = new double[a.length][a[0].length];
			for (int i = 0; i < a.length; i++) {
				for (int j = 0; j < a[0].length; j++) {
					c[i][j] = s * a[i][j];
				}
			}
			return c;
		}

		/**
		 * A (n x m) * B (m x p) = C (n x p).          #MULTIPLIKATION
		 *  C[i][j] = Summe über k von A[i][k] * B[k][j]
		 *  i: Zeilen von A,  j: Spalten von B,  k: Spalten von A == Zeilen von B
		 * ACHTUNG: A*B != B*A !  (Reihenfolge so wie in der Aufgabe!)
		 */
		static int[][] multiplizieren(int[][] a, int[][] b) {
			int n = a.length;          // Zeilen A
			int m = a[0].length;       // Spalten A == Zeilen B
			int p = b[0].length;       // Spalten B
			if (b.length != m) {
				throw new IllegalArgumentException("Spalten A != Zeilen B");
			}
			int[][] c = new int[n][p];
			for (int i = 0; i < n; i++) {
				for (int j = 0; j < p; j++) {
					int summe = 0;                 // pro Element neu bei 0 starten!
					for (int k = 0; k < m; k++) {
						summe += a[i][k] * b[k][j];
					}
					c[i][j] = summe;
				}
			}
			return c;
		}

		/** Matrix * Vektor  (z.B. Rotation eines Punktes, LGS-Probe) */
		static double[] malVektor(double[][] a, double[] v) {
			double[] r = new double[a.length];
			for (int i = 0; i < a.length; i++) {
				for (int k = 0; k < v.length; k++) {
					r[i] += a[i][k] * v[k];
				}
			}
			return r;
		}

		/** Transponierte: Zeilen <-> Spalten  (n x m  ->  m x n) */
		static int[][] transponieren(int[][] a) {
			int[][] t = new int[a[0].length][a.length];     // Dimensionen tauschen!
			for (int i = 0; i < a.length; i++) {
				for (int j = 0; j < a[0].length; j++) {
					t[j][i] = a[i][j];
				}
			}
			return t;
		}

		/** Einheitsmatrix n x n */
		static int[][] einheitsmatrix(int n) {
			int[][] e = new int[n][n];
			for (int i = 0; i < n; i++) {
				e[i][i] = 1;
			}
			return e;
		}

		/** Determinante 2x2:  ad - bc */
		static double det2(double[][] m) {
			return m[0][0] * m[1][1] - m[0][1] * m[1][0];
		}

		/** Determinante 3x3 (Sarrus) */
		static double det3(double[][] m) {
			return m[0][0] * m[1][1] * m[2][2]
					+ m[0][1] * m[1][2] * m[2][0]
					+ m[0][2] * m[1][0] * m[2][1]
					- m[0][2] * m[1][1] * m[2][0]
					- m[0][0] * m[1][2] * m[2][1]
					- m[0][1] * m[1][0] * m[2][2];
		}

		/** Determinante beliebiger Grösse (Laplace-Entwicklung nach Zeile 0, rekursiv) */
		static double det(double[][] m) {
			int n = m.length;
			if (n == 1) {
				return m[0][0];
			}
			if (n == 2) {
				return det2(m);
			}
			double summe = 0;
			for (int spalte = 0; spalte < n; spalte++) {
				double vorzeichen = (spalte % 2 == 0) ? 1 : -1;
				summe += vorzeichen * m[0][spalte] * det(untermatrix(m, 0, spalte));
			}
			return summe;
		}

		/** Matrix ohne Zeile z und Spalte s */
		static double[][] untermatrix(double[][] m, int z, int s) {
			int n = m.length;
			double[][] u = new double[n - 1][n - 1];
			int ui = 0;
			for (int i = 0; i < n; i++) {
				if (i == z) {
					continue;
				}
				int uj = 0;
				for (int j = 0; j < n; j++) {
					if (j == s) {
						continue;
					}
					u[ui][uj] = m[i][j];
					uj++;
				}
				ui++;
			}
			return u;
		}

		/** Inverse 2x2:  1/det * [[d, -b], [-c, a]] */
		static double[][] inverse2(double[][] m) {
			double d = det2(m);
			if (Math.abs(d) < 1e-12) {
				throw new ArithmeticException("Matrix nicht invertierbar (det = 0)");
			}
			return new double[][] { { m[1][1] / d, -m[0][1] / d }, { -m[1][0] / d, m[0][0] / d } };
		}

		/** LGS 2x2 mit Cramer:  a11 x + a12 y = b1 ; a21 x + a22 y = b2 */
		static double[] cramer2(double[][] a, double[] b) {
			double d = det2(a);
			double dx = b[0] * a[1][1] - a[0][1] * b[1];
			double dy = a[0][0] * b[1] - b[0] * a[1][0];
			return new double[] { dx / d, dy / d };
		}

		/** LGS A x = b mit Gauss-Elimination (mit Pivotsuche). Beliebige Grösse n x n. */
		static double[] gauss(double[][] aOriginal, double[] bOriginal) {
			int n = bOriginal.length;
			double[][] a = kopie(aOriginal);          // Original nicht zerstören!
			double[] b = bOriginal.clone();
			for (int s = 0; s < n; s++) {
				// 1. Pivot: Zeile mit betragsgrösstem Element in Spalte s
				int max = s;
				for (int i = s + 1; i < n; i++) {
					if (Math.abs(a[i][s]) > Math.abs(a[max][s])) {
						max = i;
					}
				}
				// 2. Zeilen tauschen
				double[] tmp = a[s];
				a[s] = a[max];
				a[max] = tmp;
				double tb = b[s];
				b[s] = b[max];
				b[max] = tb;
				// 3. unter dem Pivot eliminieren
				for (int i = s + 1; i < n; i++) {
					double faktor = a[i][s] / a[s][s];
					for (int j = s; j < n; j++) {
						a[i][j] -= faktor * a[s][j];
					}
					b[i] -= faktor * b[s];
				}
			}
			// 4. Rückwärts einsetzen (von unten nach oben)
			double[] x = new double[n];
			for (int i = n - 1; i >= 0; i--) {
				double summe = b[i];
				for (int j = i + 1; j < n; j++) {
					summe -= a[i][j] * x[j];
				}
				x[i] = summe / a[i][i];
			}
			return x;
		}

		/** TIEFE Kopie (b = a.clone() kopiert bei 2D nur die Zeilen-Referenzen!) */
		static double[][] kopie(double[][] a) {
			double[][] k = new double[a.length][];
			for (int i = 0; i < a.length; i++) {
				k[i] = a[i].clone();
			}
			return k;
		}

		/** Zufällige Werte 0..9 (U8) */
		static void zufallFuellen(int[][] m) {
			for (int i = 0; i < m.length; i++) {
				for (int j = 0; j < m[i].length; j++) {
					m[i][j] = (int) (Math.random() * 10);
				}
			}
		}

		/** Fortlaufend füllen: 1 2 3 / 4 5 6 / 7 8 9  -> i * spalten + j + 1 */
		static void fortlaufendFuellen(int[][] m) {
			for (int i = 0; i < m.length; i++) {
				for (int j = 0; j < m[i].length; j++) {
					m[i][j] = i * m[i].length + j + 1;
				}
			}
		}

		/** Schöne Ausgabe: %3d = 3 Stellen breit, rechtsbündig (für JTextArea / Konsole) */
		static String alsText(int[][] m) {
			String s = "";
			for (int i = 0; i < m.length; i++) {
				for (int j = 0; j < m[i].length; j++) {
					s += String.format("%4d", m[i][j]);
				}
				s += "\n";
			}
			return s;
			// Kurz zum Debuggen: System.out.println(Arrays.deepToString(m));
		}

		static String alsText(double[][] m) {
			String s = "";
			for (double[] zeile : m) {
				for (double w : zeile) {
					s += String.format("%8.2f", w);
				}
				s += "\n";
			}
			return s;
		}

		/** Matrix in JTextArea schreiben (U8 showResult) */
		static void anzeigen(JTextArea ta, String titel, int[][] m) {
			ta.append(titel + "\n");
			ta.append(alsText(m));
			ta.append("\n");
			// ta.setText("") löscht den Inhalt
		}

		/**
		 * Pascal-Dreieck: "jagged" Array (jede Zeile andere Länge).   #PASCAL
		 *  zeile[0] und zeile[letzte] = 1, sonst Summe der zwei darüber.
		 */
		static int[][] pascal(int zeilen) {
			int[][] dreieck = new int[zeilen][];          // nur Zeilen anlegen!
			for (int row = 0; row < zeilen; row++) {
				dreieck[row] = new int[row + 1];          // Zeile row hat row+1 Elemente
				for (int col = 0; col <= row; col++) {    // <= !
					if (col == 0 || col == row) {
						dreieck[row][col] = 1;
					} else {
						dreieck[row][col] = dreieck[row - 1][col - 1] + dreieck[row - 1][col];
					}
				}
			}
			return dreieck;
		}

		static String pascalText(int[][] dreieck) {
			String s = "";
			int n = dreieck.length;
			for (int row = 0; row < n; row++) {
				s += " ".repeat(2 * (n - 1 - row));       // zentrieren
				for (int col = 0; col < dreieck[row].length; col++) {
					s += String.format("%4d", dreieck[row][col]);
				}
				s += "\n";
			}
			return s;
		}

		// --- Arrays 1D: Standard-Algorithmen --------------------------------- #ARRAY
		static int summe(int[] a) {
			int s = 0;
			for (int i = 0; i < a.length; i++) {
				s += a[i];
			}
			return s;
		}

		static int maximum(int[] a) {
			int max = a[0];                  // NICHT mit 0 starten (negative Werte!)
			for (int i = 1; i < a.length; i++) {
				if (a[i] > max) {
					max = a[i];
				}
			}
			return max;
		}

		static int indexVonMaximum(int[] a) {
			int idx = 0;
			for (int i = 1; i < a.length; i++) {
				if (a[i] > a[idx]) {
					idx = i;
				}
			}
			return idx;
		}

		static void umdrehen(int[] a) {
			for (int i = 0; i < a.length / 2; i++) {
				int tmp = a[i];
				a[i] = a[a.length - 1 - i];
				a[a.length - 1 - i] = tmp;
			}
		}

		static void bubbleSort(int[] a) {     // oder einfach: Arrays.sort(a);
			for (int i = 0; i < a.length - 1; i++) {
				for (int j = 0; j < a.length - 1 - i; j++) {
					if (a[j] > a[j + 1]) {
						int tmp = a[j];
						a[j] = a[j + 1];
						a[j + 1] = tmp;
					}
				}
			}
		}

		/** Summe pro Zeile / pro Spalte einer Matrix */
		static int[] zeilenSummen(int[][] m) {
			int[] s = new int[m.length];
			for (int i = 0; i < m.length; i++) {
				for (int j = 0; j < m[i].length; j++) {
					s[i] += m[i][j];
				}
			}
			return s;
		}

		static int[] spaltenSummen(int[][] m) {
			int[] s = new int[m[0].length];
			for (int i = 0; i < m.length; i++) {
				for (int j = 0; j < m[0].length; j++) {
					s[j] += m[i][j];
				}
			}
			return s;
		}

		static int spur(int[][] m) {          // Summe der Diagonale
			int s = 0;
			for (int i = 0; i < m.length; i++) {
				s += m[i][i];
			}
			return s;
		}

		static void selbsttest() {
			System.out.println("===== [K03] Matrizen Selbsttest =====");
			int[][] a = new int[3][3];
			fortlaufendFuellen(a);
			int[][] b = einheitsmatrix(3);
			System.out.println("A =\n" + alsText(a));
			System.out.println("A + E =\n" + alsText(addieren(a, b)));
			System.out.println("A * A =\n" + alsText(multiplizieren(a, a)) + "(erwartet 30 36 42 / 66 81 96 / 102 126 150)");
			int[][] r23 = { { 1, 2, 3 }, { 4, 5, 6 } };
			int[][] r32 = { { 7, 8 }, { 9, 10 }, { 11, 12 } };
			System.out.println("(2x3)*(3x2) =\n" + alsText(multiplizieren(r23, r32)) + "(erwartet 58 64 / 139 154)");
			System.out.println("Transponiert (2x3) =\n" + alsText(transponieren(r23)));
			double[][] m3 = { { 2, -1, 0 }, { 1, 3, 2 }, { 0, 1, 4 } };
			System.out.println("det3 = " + det3(m3) + "   det (Laplace) = " + det(m3) + " (erwartet 24)");
			double[] x = gauss(new double[][] { { 1, 2, 1 }, { -2, -3, 1 }, { 3, 1, -2 } }, new double[] { 3, 2, -1 });
			System.out.println("Gauss x = " + Arrays.toString(x) + " (erwartet [2, -1, 3])");
			System.out.println("Cramer 2x+y=5, x-y=1 -> " + Arrays.toString(cramer2(new double[][] { { 2, 1 }, { 1, -1 } }, new double[] { 5, 1 })) + " (erwartet [2, 1])");
			System.out.println("Pascal:\n" + pascalText(pascal(7)));
		}
	}

	// =================================================================================
	// [K04] WELT-KOORDINATEN -> PIXEL   #KOORDINATEN #SKALIERUNG
	// =================================================================================
	//  Bildschirm:  (0,0) = OBEN LINKS,  x nach rechts,  y NACH UNTEN.
	//  Mathe:       (0,0) = Ursprung,    x nach rechts,  y NACH OBEN.
	//
	//  Darum: Kurve immer in "Welt" (Mathe) rechnen und erst zum Zeichnen umrechnen:
	//     px = x0Pixel + xWelt * skalaX
	//     py = y0Pixel - yWelt * skalaY        <-- MINUS, weil y nach unten zeigt
	//  (x0Pixel, y0Pixel) = wo der Ursprung auf dem Panel liegt.
	//  Fourier-PlotPanel macht genau das:  y = 200 - 100 * signal[k]
	//     (Nulllinie bei 200 Pixel, 1.0 Signal = 100 Pixel)
	//
	//  Bereich [xMin,xMax] x [yMin,yMax] auf ganzes Panel abbilden:
	//     px = (x - xMin) / (xMax - xMin) * breite
	//     py = hoehe - (y - yMin) / (yMax - yMin) * hoehe
	//
	//  Referenzpunkt beachten:
	//   drawImage(bild, x, y, null)  -> x,y = OBEN LINKS des Bildes
	//   fillOval(x, y, d, d)         -> x,y = OBEN LINKS des umschliessenden Quadrats
	//   drawString(text, x, y)       -> y = GRUNDLINIE des Textes (Text steht darüber)
	//   Mittelpunkt als Referenz: drawImage(bild, x - breite/2, y - hoehe/2, null)
	// =================================================================================
	static class K04_Koordinaten {

		/** Abbildung Weltbereich <-> Pixel. Einmal anlegen, dann toPx/toPy nutzen. */
		static class Skala {
			double xMin, xMax, yMin, yMax;
			int breite, hoehe, rand;

			Skala(double xMin, double xMax, double yMin, double yMax, int breite, int hoehe, int rand) {
				this.xMin = xMin;
				this.xMax = xMax;
				this.yMin = yMin;
				this.yMax = yMax;
				this.breite = breite;
				this.hoehe = hoehe;
				this.rand = rand;
			}

			int toPx(double x) {
				return rand + (int) ((x - xMin) / (xMax - xMin) * (breite - 2 * rand));
			}

			int toPy(double y) {
				return hoehe - rand - (int) ((y - yMin) / (yMax - yMin) * (hoehe - 2 * rand));
			}

			/** Umkehrung: Pixel -> Welt (z.B. Mausklick in Weltkoordinate umrechnen) */
			double toWeltX(int px) {
				return xMin + (double) (px - rand) / (breite - 2 * rand) * (xMax - xMin);
			}

			double toWeltY(int py) {
				return yMin + (double) (hoehe - rand - py) / (hoehe - 2 * rand) * (yMax - yMin);
			}

			/** Achsen zeichnen (dort wo x=0 bzw. y=0 liegt, falls sichtbar) */
			void achsen(Graphics g) {
				g.setColor(Color.GRAY);
				int y0 = toPy(Math.max(yMin, Math.min(yMax, 0)));
				int x0 = toPx(Math.max(xMin, Math.min(xMax, 0)));
				g.drawLine(rand, y0, breite - rand, y0);       // x-Achse
				g.drawLine(x0, rand, x0, hoehe - rand);        // y-Achse
			}
		}

		/** Objekt mit Mittelpunkt (mx,my) zeichnen */
		static void kreisMitte(Graphics g, int mx, int my, int radius) {
			g.fillOval(mx - radius, my - radius, 2 * radius, 2 * radius);
		}

		static void bildMitte(Graphics g, Image bild, int mx, int my) {
			g.drawImage(bild, mx - bild.getWidth(null) / 2, my - bild.getHeight(null) / 2, null);
		}

		/** Text zentriert (horizontal) */
		static void textZentriert(Graphics g, String text, int mitteX, int y) {
			int w = g.getFontMetrics().stringWidth(text);
			g.drawString(text, mitteX - w / 2, y);
		}
	}

	// =================================================================================
	// [K05] KURVEN   #KURVE #PARABEL #EFUNKTION #SINUS #KREIS #SPIRALE
	// =================================================================================
	//  Prinzip "Objekt bewegt sich entlang einer Kurve":
	//   - Parameter (meist x oder Zeit t) wird im Timer erhöht.
	//   - y (bzw. x,y) wird aus der Formel BERECHNET – nicht addiert.
	//   - repaint();  paintComponent zeichnet Objekt bei (x, y).
	//
	//  Pixel-Formeln direkt (y nach unten!):
	//   Gerade:            y = y0 - m * (x - x0)                (m>0 steigt nach oben)
	//   Parabel ∩ (Wurf):  y = ys + a * (x - xs)²   mit a > 0   Scheitel (xs,ys) OBEN
	//   Parabel ∪ (Tal):   y = ys - a * (x - xs)²   mit a > 0   Scheitel (xs,ys) UNTEN
	//      a bestimmen: Kurve soll durch Punkt (x1,y1):  a = (y1 - ys) / (x1 - xs)²
	//   Parabel durch 3 Punkte: LGS lösen -> K03_Matrizen.gauss (siehe parabelDurch3Punkte)
	//   e-Wachstum:        y = y0 - A * e^( k * (x - x0))        steigt immer schneller
	//   e-Abfall:          y = y0 - A * e^(-k * (x - x0))        fällt Richtung y0
	//   Sättigung (RC):    y = y0 - A * (1 - e^(-(x - x0)/tau))
	//   Sinus:             y = y0 - A * sin(2π f t + phi)
	//   gedämpft:          y = y0 - A * e^(-d t) * sin(ω t)
	//   Kreis:             x = cx + r cos(ω t),  y = cy + r sin(ω t)   (läuft im Uhrzeigersinn)
	//   Ellipse:           x = cx + a cos(ω t),  y = cy + b sin(ω t)
	//   Spirale:           wie Kreis, aber r = r0 + c * t
	//   Lissajous:         x = cx + A sin(a t + δ),  y = cy + B sin(b t)
	// =================================================================================
	static class K05_Kurven {

		static double gerade(double x, double x0, double y0, double steigung) {
			return y0 - steigung * (x - x0);
		}

		/** Parabel in Pixel. a>0: Scheitel oben (∩ Wurfbahn), a<0: Scheitel unten (∪). */
		static double parabel(double x, double xs, double ys, double a) {
			return ys + a * (x - xs) * (x - xs);       // (x-xs)² schneller als Math.pow
		}

		/** a so bestimmen, dass Parabel mit Scheitel (xs,ys) durch (x1,y1) geht */
		static double parabelFaktor(double xs, double ys, double x1, double y1) {
			return (y1 - ys) / ((x1 - xs) * (x1 - xs));
		}

		/**
		 * Parabel y = a x² + b x + c durch 3 Punkte -> {a, b, c}.
		 * LGS:  [x1² x1 1][a]   [y1]
		 *       [x2² x2 1][b] = [y2]
		 *       [x3² x3 1][c]   [y3]
		 */
		static double[] parabelDurch3Punkte(double x1, double y1, double x2, double y2, double x3, double y3) {
			double[][] a = { { x1 * x1, x1, 1 }, { x2 * x2, x2, 1 }, { x3 * x3, x3, 1 } };
			return K03_Matrizen.gauss(a, new double[] { y1, y2, y3 });
		}

		static double parabelABC(double x, double[] abc) {
			return abc[0] * x * x + abc[1] * x + abc[2];
		}

		/** e-Funktion steigend: Start bei (x0, y0 - A), wird immer steiler nach oben */
		static double eWachstum(double x, double x0, double y0, double a, double k) {
			return y0 - a * Math.exp(k * (x - x0));
		}

		/** e-Funktion fallend: startet bei y0 - A, nähert sich y0 (z.B. Boden) */
		static double eAbfall(double x, double x0, double y0, double a, double k) {
			return y0 - a * Math.exp(-k * (x - x0));
		}

		/** Sättigungskurve (Kondensator laden): startet bei y0, nähert sich y0 - A */
		static double eSaettigung(double x, double x0, double y0, double a, double tau) {
			return y0 - a * (1 - Math.exp(-(x - x0) / tau));
		}

		/** Sinus: f in Schwingungen pro Einheit von t */
		static double sinus(double t, double y0, double amp, double f, double phase) {
			return y0 - amp * Math.sin(2 * Math.PI * f * t + phase);
		}

		/** Gedämpfte Schwingung */
		static double gedaempft(double t, double y0, double amp, double daempfung, double omega) {
			return y0 - amp * Math.exp(-daempfung * t) * Math.sin(omega * t);
		}

		/** Kreisbahn: liefert {x, y} */
		static double[] kreis(double t, double cx, double cy, double r, double omega) {
			return new double[] { cx + r * Math.cos(omega * t), cy + r * Math.sin(omega * t) };
		}

		static double[] spirale(double t, double cx, double cy, double r0, double wachstum, double omega) {
			double r = r0 + wachstum * t;
			return new double[] { cx + r * Math.cos(omega * t), cy + r * Math.sin(omega * t) };
		}

		static double[] lissajous(double t, double cx, double cy, double ax, double ay, double fa, double fb) {
			return new double[] { cx + ax * Math.sin(fa * t + Math.PI / 2), cy + ay * Math.sin(fb * t) };
		}

		/** Punkt auf Strecke A->B bei Anteil s (0..1): lineare Interpolation  #LERP */
		static double[] lerp(double ax, double ay, double bx, double by, double s) {
			return new double[] { ax + (bx - ax) * s, ay + (by - ay) * s };
		}

		/** Steigung (Ableitung) numerisch – z.B. um ein Objekt in Bahnrichtung zu drehen */
		static double ableitung(java.util.function.DoubleUnaryOperator f, double x) {
			double h = 1e-5;
			return (f.applyAsDouble(x + h) - f.applyAsDouble(x - h)) / (2 * h);
		}

		/** Kurve als Punktearray für drawPolyline (Pixel). Siehe [K08]. */
		static int[][] kurvenPunkte(java.util.function.DoubleUnaryOperator f, int xVon, int xBis) {
			int n = xBis - xVon + 1;
			int[] xs = new int[n];
			int[] ys = new int[n];
			for (int i = 0; i < n; i++) {
				xs[i] = xVon + i;
				ys[i] = (int) f.applyAsDouble(xs[i]);
			}
			return new int[][] { xs, ys };
		}
	}

	// =================================================================================
	// [K06] BEWEGUNG AUF DEM UI   #BEWEGUNG #TIMER #ANIMATION
	// =================================================================================
	//  DAS MUSTER (immer gleich):
	//
	//   class MeinPanel extends JPanel implements SimpleTimerListener {
	//       private double x = 50, y = 300;    // Position als DOUBLE!
	//       private double vx = 3, vy = -2;    // Pixel pro Timer-Tick
	//       private SimpleTimer timer;
	//
	//       public MeinPanel() {                 // oder init()
	//           timer = new SimpleTimer(20, this);   // alle 20 ms
	//           timer.start();                        // start(), NICHT run()!
	//       }
	//       public void timerAction() {          // 1. Zustand ändern
	//           x += vx;
	//           y += vy;
	//           repaint();                        // 2. neu zeichnen lassen
	//       }
	//       public void paintComponent(Graphics g) {
	//           super.paintComponent(g);          // 3. Hintergrund löschen
	//           g.fillOval((int) x - 10, (int) y - 10, 20, 20);   // 4. NUR zeichnen
	//       }
	//   }
	//
	//  Kniffe:
	//   - Geschwindigkeit ändern: timer.setPeriode(ms) ODER vx grösser machen.
	//   - Timer neu starten (Level wechseln): alten Listener entfernen, sonst laufen
	//     zwei Timer -> doppelt so schnell:
	//         if (timer != null) { timer.removeTimerListener(this); timer.stopTimer(); }
	//         timer = new SimpleTimer(time, this);  timer.start();
	//     Ein Thread kann nur EINMAL gestartet werden (IllegalThreadStateException).
	//   - Pause: boolean pause; in timerAction: if (pause) return;
	//   - Anonymer Listener (Landscape/Lokomotive):
	//         new SimpleTimer(10, new SimpleTimerListener() {
	//             public void timerAction() { x++; repaint(); }
	//         }).start();
	//   - Alternative ohne SimpleTimer: javax.swing.Timer
	//         javax.swing.Timer t = new javax.swing.Timer(20, e -> { x += 2; repaint(); });
	//         t.start();   t.stop();
	//   - Ruckeln unter Linux: Toolkit.getDefaultToolkit().sync(); nach repaint().
	//   - Zeit in s:  t += periodeMs / 1000.0;
	// =================================================================================
	static class K06_Bewegung {

		double x, y, vx, vy;

		// --- 1. gleichförmig + Wrap-around (Wolke) ----------------------------- #WRAP
		void wolke(int panelBreite, int bildBreite) {
			x += 1;
			if (x > panelBreite) {
				x = -bildBreite;          // links ausserhalb wieder rein (nicht 0 -> kein Springen)
			}
			// Muster-Variante: x = x % getWidth();
		}

		// --- 2. Hin und her (Pendeln zwischen Grenzen) ------------------------- #PENDELN
		void hinUndHer(int links, int rechts) {
			x += vx;
			if (x > rechts || x < links) {
				vx = -vx;                  // Richtung umkehren
			}
		}

		// --- 3. Schwerkraft / Wurf: v ändert sich, Bahn wird automatisch PARABEL #WURF
		static final double GRAVITATION = 0.3;   // Pixel / Tick²

		void wurfSchritt(int boden) {
			vy += GRAVITATION;             // nach unten beschleunigen (y wächst nach unten)
			x += vx;
			y += vy;
			if (y > boden) {               // Aufprall
				y = boden;                 // zurück auf Boden setzen (sonst "klebt" er)
				vy = -vy * 0.8;            // abprallen mit Energieverlust
			}
		}

		// Start eines Wurfs mit Winkel (Grad) und Geschwindigkeit:
		void wurfStarten(double startX, double startY, double v0, double winkelGrad) {
			x = startX;
			y = startY;
			vx = v0 * Math.cos(Math.toRadians(winkelGrad));
			vy = -v0 * Math.sin(Math.toRadians(winkelGrad));   // MINUS: nach oben
		}

		// --- 4. Auf ein Ziel zu (z.B. Maus) mit konstanter Geschwindigkeit ---- #ZIEL
		boolean zumZiel(double zielX, double zielY, double geschwindigkeit) {
			double dx = zielX - x;
			double dy = zielY - y;
			double distanz = Math.hypot(dx, dy);
			if (distanz <= geschwindigkeit) {      // angekommen (nicht == prüfen!)
				x = zielX;
				y = zielY;
				return true;
			}
			x += geschwindigkeit * dx / distanz;   // Einheitsvektor * v
			y += geschwindigkeit * dy / distanz;
			return false;
		}

		// "Weich" folgen (Easing): jedes Mal 10% des Reststücks
		void weichFolgen(double zielX, double zielY) {
			x += (zielX - x) * 0.1;
			y += (zielY - y) * 0.1;
		}

		// --- 5. Bewegung entlang Kurve: Parameter t hochzählen, Position BERECHNEN
		double t = 0;

		void entlangParabel() {
			t += 1;
			x = 50 + 3 * t;                                       // x läuft gleichmässig
			y = K05_Kurven.parabel(x, 400, 80, 0.002);            // y aus Formel
			if (x > 800) {
				t = 0;                                            // von vorne
			}
		}

		void entlangEFunktion() {
			t += 1;
			x = 50 + 2 * t;
			y = K05_Kurven.eWachstum(x, 50, 550, 5, 0.008);
			if (y < 0) {
				t = 0;
			}
		}

		// --- 6. Bewegung in Richtung (Winkel) ---------------------------------- #WINKEL
		void inRichtung(double winkelGrad, double v) {
			x += v * Math.cos(Math.toRadians(winkelGrad));
			y -= v * Math.sin(Math.toRadians(winkelGrad));       // -= wegen y nach unten
		}

		// --- 7. Rotation von Punkten um Zentrum (Rotationsmatrix) ------------- #ROTATION
		//  [x']   [cos φ  -sin φ] [x - cx]   [cx]
		//  [y'] = [sin φ   cos φ] [y - cy] + [cy]
		static Polygon rotieren(int[] px, int[] py, double cx, double cy, double winkelGrad) {
			double w = Math.toRadians(winkelGrad);
			double cos = Math.cos(w), sin = Math.sin(w);
			Polygon p = new Polygon();
			for (int i = 0; i < px.length; i++) {
				double dx = px[i] - cx;
				double dy = py[i] - cy;
				p.addPoint((int) Math.round(cx + dx * cos - dy * sin),
						(int) Math.round(cy + dx * sin + dy * cos));
			}
			return p;   // g.fillPolygon(p);
		}

		// Alternative mit Graphics2D (dreht ALLES, was danach gezeichnet wird):
		static void gedrehtZeichnen(Graphics g, int cx, int cy, double winkelGrad) {
			Graphics2D g2 = (Graphics2D) g.create();       // Kopie, damit Rest nicht gedreht ist
			g2.rotate(Math.toRadians(winkelGrad), cx, cy);
			g2.fillRect(cx - 30, cy - 10, 60, 20);
			g2.dispose();
		}

		// --- 8. Uhrzeiger: Endpunkt aus Winkel ----------------------------------- #UHR
		static void zeiger(Graphics g, int cx, int cy, int laenge, double anteil) {
			// anteil 0..1 (z.B. sekunde/60.0). 0 = oben (12 Uhr), im Uhrzeigersinn
			double w = 2 * Math.PI * anteil - Math.PI / 2;
			int ex = cx + (int) (laenge * Math.cos(w));
			int ey = cy + (int) (laenge * Math.sin(w));
			g.drawLine(cx, cy, ex, ey);
		}

		static int[] aktuelleZeit() {
			GregorianCalendar c = new GregorianCalendar();
			// HOUR_OF_DAY = 0..23 ;  HOUR = 0..11 (!)
			return new int[] { c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), c.get(Calendar.SECOND) };
		}
	}

	// =================================================================================
	// [K07] KOLLISION & ABPRALLEN   #KOLLISION #ABPRALLEN #TREFFER
	// =================================================================================
	static class K07_Kollision {

		/** Treffer Rechteck (Referenz = MITTE, Grösse b x h) – Shooter, Pong */
		static boolean trefferMitte(int mausX, int mausY, double objX, double objY, int b, int h) {
			return Math.abs(mausX - objX) < b / 2.0 && Math.abs(mausY - objY) < h / 2.0;
		}

		/** Treffer Rechteck (Referenz = OBEN LINKS) */
		static boolean trefferObenLinks(int mausX, int mausY, double objX, double objY, int b, int h) {
			return mausX >= objX && mausX <= objX + b && mausY >= objY && mausY <= objY + h;
			// oder: new Rectangle((int)objX, (int)objY, b, h).contains(mausX, mausY)
		}

		/** Treffer Kreis (Mitte, Radius) */
		static boolean trefferKreis(int px, int py, double cx, double cy, double radius) {
			return Math.hypot(px - cx, py - cy) < radius;
		}

		/** Zwei Kreise berühren sich (Ballone, Bälle) */
		static boolean kreiseBeruehren(double x1, double y1, double r1, double x2, double y2, double r2) {
			return Math.hypot(x2 - x1, y2 - y1) < r1 + r2;
		}

		/** Zwei Rechtecke (Mitte, Breite, Höhe) überlappen – Pong Schläger/Ball */
		static boolean rechteckeUeberlappen(double x1, double y1, int b1, int h1, double x2, double y2, int b2, int h2) {
			return Math.abs(x1 - x2) < (b1 + b2) / 2.0 && Math.abs(y1 - y2) < (h1 + h2) / 2.0;
			// oder: new Rectangle(...).intersects(new Rectangle(...))
		}

		/**
		 * Ball (Mitte x,y, Radius r, Geschwindigkeit v[0], v[1]) an Rand abprallen.
		 * Kniff: Position AUF den Rand zurücksetzen, sonst bleibt der Ball "kleben"
		 * (er ist noch draussen -> nächster Tick dreht v wieder um -> zittert).
		 */
		static void abprallenAmRand(double[] pos, double[] v, double r, Rectangle feld) {
			if (pos[0] - r < feld.x) {
				pos[0] = feld.x + r;
				v[0] = -v[0];
			}
			if (pos[0] + r > feld.x + feld.width) {
				pos[0] = feld.x + feld.width - r;
				v[0] = -v[0];
			}
			if (pos[1] - r < feld.y) {
				pos[1] = feld.y + r;
				v[1] = -v[1];
			}
			if (pos[1] + r > feld.y + feld.height) {
				pos[1] = feld.y + feld.height - r;
				v[1] = -v[1];
			}
			// v[0] *= -1;   ist dasselbe wie v[0] = -v[0];
		}

		/** Abprallen von schräger Wand (Normale n, Länge 1):  v' = v - 2 (v·n) n */
		static double[] reflektieren(double vx, double vy, double nx, double ny) {
			double skalar = vx * nx + vy * ny;
			return new double[] { vx - 2 * skalar * nx, vy - 2 * skalar * ny };
		}
	}

	// =================================================================================
	// [K08] FUNKTIONEN PLOTTEN   #PLOT #POLYLINE #ACHSEN
	// =================================================================================
	//  drawPolyline(int[] x, int[] y, anzahl) verbindet Punkte mit Linien.
	//  Arrays müssen int sein und gleich lang. Für fillPolygon gleich.
	//  Strichdicke: ((Graphics2D) g).setStroke(new BasicStroke(3));
	//  Kantenglättung:
	//   ((Graphics2D) g).setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
	// =================================================================================
	static class K08_Plotten {

		/** Signal (double-Array, Werte ca. -1..1) zeichnen wie U9 PlotPanel */
		static void plotSignal(Graphics g, double[] signal, int nullLinieY, double pixelProEinheit) {
			int[] x = new int[signal.length];
			int[] y = new int[signal.length];
			for (int k = 0; k < signal.length; k++) {
				x[k] = k;
				y[k] = (int) (nullLinieY - pixelProEinheit * signal[k]);   // MINUS!
			}
			g.setColor(Color.BLACK);
			((Graphics2D) g).setStroke(new BasicStroke(1));
			g.drawLine(0, nullLinieY, signal.length, nullLinieY);  // x-Achse
			g.drawLine(0, 0, 0, 2 * nullLinieY);                   // y-Achse
			g.setColor(Color.BLUE);
			((Graphics2D) g).setStroke(new BasicStroke(3));
			g.drawPolyline(x, y, signal.length);
		}

		/** Automatisch skalieren: min/max suchen, dann ganzes Panel nutzen */
		static void plotAutoSkaliert(Graphics g, double[] werte, int breite, int hoehe) {
			double min = werte[0], max = werte[0];
			for (double w : werte) {
				min = Math.min(min, w);
				max = Math.max(max, w);
			}
			if (max == min) {
				max = min + 1;                // Division durch 0 verhindern
			}
			int[] x = new int[werte.length];
			int[] y = new int[werte.length];
			for (int i = 0; i < werte.length; i++) {
				x[i] = (int) ((double) i / (werte.length - 1) * breite);
				y[i] = (int) (hoehe - (werte[i] - min) / (max - min) * hoehe);
			}
			g.drawPolyline(x, y, werte.length);
		}

		/** Mathematische Funktion mit Skala [K04] zeichnen */
		static void plotFunktion(Graphics g, K04_Koordinaten.Skala s, java.util.function.DoubleUnaryOperator f, int n) {
			int[] px = new int[n];
			int[] py = new int[n];
			for (int i = 0; i < n; i++) {
				double x = s.xMin + (s.xMax - s.xMin) * i / (n - 1);
				px[i] = s.toPx(x);
				py[i] = s.toPy(f.applyAsDouble(x));
			}
			g.drawPolyline(px, py, n);
		}

		/** Balkendiagramm aus Array */
		static void balken(Graphics g, int[] werte, int x0, int bodenY, int balkenBreite, double skala) {
			for (int i = 0; i < werte.length; i++) {
				int h = (int) (werte[i] * skala);
				g.fillRect(x0 + i * (balkenBreite + 5), bodenY - h, balkenBreite, h);  // y = boden - h
			}
		}
	}

	// =================================================================================
	// [K09] FOURIER-REIHEN (U9)   #FOURIER
	// =================================================================================
	//  t = n / (N - 1)  läuft von 0..1   ((double) casten!)
	//  Rechteck:  y = 4A/π  · Σ_{k=1..H}  sin(2π f (2k-1) t) / (2k-1)
	//  Dreieck:   y = 8A/π² · Σ_{k=1..H}  (-1)^(k+1) sin(2π f (2k-1) t) / (2k-1)²
	//             (Muster im Kurs verwendet 4A/π – dann ist die Amplitude nicht genau A)
	//  Sägezahn:  y = 2A/π  · Σ_{k=1..H}  (-1)^(k+1) sin(2π f k t) / k
	//  (-1)^(k+1) ohne Math.pow:  (k % 2 == 1) ? 1 : -1
	// =================================================================================
	static class K09_Fourier {

		static double[] rechteck(double amp, double freq, int nHarm, int N) {
			double[] y = new double[N];
			for (int n = 0; n < N; n++) {
				double t = (double) n / (N - 1);
				double summe = 0;
				for (int k = 1; k <= nHarm; k++) {          // k ab 1, bis <= nHarm
					int ungerade = 2 * k - 1;
					summe += Math.sin(2 * Math.PI * freq * ungerade * t) / ungerade;
				}
				y[n] = 4 * amp / Math.PI * summe;
			}
			return y;
		}

		static double[] dreieck(double amp, double freq, int nHarm, int N) {
			double[] y = new double[N];
			for (int n = 0; n < N; n++) {
				double t = (double) n / (N - 1);
				double summe = 0;
				for (int k = 1; k <= nHarm; k++) {
					int ungerade = 2 * k - 1;
					int vorzeichen = (k % 2 == 1) ? 1 : -1;
					summe += vorzeichen * Math.sin(2 * Math.PI * freq * ungerade * t) / (ungerade * ungerade);
				}
				y[n] = 8 * amp / (Math.PI * Math.PI) * summe;
			}
			return y;
		}

		static double[] saegezahn(double amp, double freq, int nHarm, int N) {
			double[] y = new double[N];
			for (int n = 0; n < N; n++) {
				double t = (double) n / (N - 1);
				double summe = 0;
				for (int k = 1; k <= nHarm; k++) {
					int vorzeichen = (k % 2 == 1) ? 1 : -1;
					summe += vorzeichen * Math.sin(2 * Math.PI * freq * k * t) / k;
				}
				y[n] = 2 * amp / Math.PI * summe;
			}
			return y;
		}
	}

	// =================================================================================
	// [K10] OOP: VERERBUNG, KONSTRUKTOREN, POLYMORPHIE   #OOP #VERERBUNG #SUPER
	// =================================================================================
	//  - super(...) muss ERSTE Zeile im Konstruktor sein.
	//  - Hat die Elternklasse KEINEN parameterlosen Konstruktor, MUSS die Kindklasse
	//    super(x, y, …) aufrufen, sonst: "Implicit super constructor … is undefined".
	//  - this(...) ruft anderen Konstruktor derselben Klasse auf (auch erste Zeile).
	//  - this.x = x;  unterscheidet Attribut (this.x) von Parameter (x).
	//  - protected: sichtbar in Kindklassen (und im selben Package).
	//  - @Override über überschriebene Methoden -> Compiler meldet Tippfehler.
	//  - super.anzeigen(g) ruft die Version der Elternklasse auf (erweitern statt ersetzen).
	//  - static-Attribut gehört der KLASSE (gemeinsamer Zähler aller Objekte).
	//  - Polymorphie: GrafikObjekt[] arr kann Ball, Schlaeger, … enthalten;
	//    arr[i].anzeigen(g) ruft automatisch die richtige (überschriebene) Methode.
	//  - Objekte vergleichen: a.equals(b), NICHT a == b (== vergleicht Referenzen).
	//  - Interface-Methoden sind public -> beim Implementieren "public" schreiben.
	// =================================================================================
	static class K10_OOP {

		/** Basis (wie U11 BildObjekt / U10 GrafikObjekt) – hier ohne Bild, mit Kreis */
		static class GrafikObjekt {
			protected double x, y;        // MITTELPUNKT
			protected int breite, hoehe;

			public GrafikObjekt(double x, double y, int breite, int hoehe) {
				this.x = x;
				this.y = y;
				this.breite = breite;
				this.hoehe = hoehe;
			}

			public void anzeigen(Graphics g) {
				g.fillOval((int) x - breite / 2, (int) y - hoehe / 2, breite, hoehe);
			}

			public Rectangle getRechteck() {   // für intersects()
				return new Rectangle((int) x - breite / 2, (int) y - hoehe / 2, breite, hoehe);
			}
		}

		/** wie U11 BewegtesObjekt */
		static class BewegtesObjekt extends GrafikObjekt {
			protected double vx, vy;

			public BewegtesObjekt(double x, double y, int breite, int hoehe, double vx, double vy) {
				super(x, y, breite, hoehe);     // ZUERST super
				this.vx = vx;
				this.vy = vy;
			}

			public void update() {
				x += vx;
				y += vy;
			}
		}

		/** wie U11 Ball: erweitert update() um Abprallen */
		static class Ball extends BewegtesObjekt {
			private static int anzahl = 0;    // static: zählt ALLE Bälle
			private Rectangle feld;

			public Ball(double x, double y, double vx, double vy, Rectangle feld) {
				super(x, y, 30, 30, vx, vy);
				this.feld = feld;
				anzahl++;
			}

			public Ball(Rectangle feld) {     // Konstruktor-Verkettung
				this(feld.getCenterX(), feld.getCenterY(), zufall(-6, -3), zufall(-4, 4), feld);
				// KEIN anzahl++ hier, das macht der aufgerufene Konstruktor schon!
			}

			@Override
			public void update() {
				super.update();                // Bewegung aus Elternklasse
				double[] pos = { x, y };
				double[] v = { vx, vy };
				K07_Kollision.abprallenAmRand(pos, v, breite / 2.0, feld);
				x = pos[0];
				y = pos[1];
				vx = v[0];
				vy = v[1];
			}

			@Override
			public void anzeigen(Graphics g) {
				g.setColor(Color.ORANGE);
				super.anzeigen(g);
			}

			public static int getAnzahl() {
				return anzahl;
			}

			private static int zufall(int von, int bis) {
				return von + (int) ((bis - von + 1) * Math.random());
			}
		}

		/** Schläger mit Kollision wie U11 */
		static class Schlaeger extends GrafikObjekt {
			public Schlaeger(double x, double y) {
				super(x, y, 20, 100);
			}

			public boolean kollisionTesten(BewegtesObjekt b) {
				if (Math.abs(x - b.x) < (breite + b.breite) / 2.0 && Math.abs(y - b.y) < (hoehe + b.hoehe) / 2.0) {
					b.vx = -b.vx;
					b.x = x - (breite + b.breite) / 2.0;    // Ball vor den Schläger setzen
					return true;
				}
				return false;
			}

			@Override
			public void anzeigen(Graphics g) {
				g.setColor(Color.DARK_GRAY);
				g.fillRect((int) x - breite / 2, (int) y - hoehe / 2, breite, hoehe);
			}
		}

		/** Abstrakte Klasse: erzwingt anzeigen() in jeder Kindklasse */
		static abstract class Figur {
			abstract double flaeche();

			public String toString() {         // wird bei println(objekt) benutzt
				return getClass().getSimpleName() + " Fläche=" + String.format("%.2f", flaeche());
			}
		}

		static class Kreis extends Figur {
			double r;

			Kreis(double r) {
				this.r = r;
			}

			double flaeche() {
				return Math.PI * r * r;
			}
		}

		static class Rechteck extends Figur {
			double a, b;

			Rechteck(double a, double b) {
				this.a = a;
				this.b = b;
			}

			double flaeche() {
				return a * b;
			}
		}

		static void polymorphie() {
			Figur[] figuren = { new Kreis(1), new Rechteck(2, 3) };
			for (Figur f : figuren) {
				System.out.println(f);              // ruft passende flaeche() auf
				if (f instanceof Kreis) {           // Typ prüfen, dann casten
					Kreis k = (Kreis) f;
					System.out.println("Radius " + k.r);
				}
			}
		}

		// Referenzen (Conditions/Master.java):
		//   Auto a = new Auto();  Auto b = a;   -> b zeigt auf DASSELBE Objekt.
		//   b.fahreKm(50) ändert auch a.  Nur "new" erzeugt ein neues Objekt.
	}

	// =================================================================================
	// [K11] EVENTS   #EVENT #LISTENER #MAUS #TASTATUR #COMBOBOX
	// =================================================================================
	//  Button:      btn.addActionListener(this);  -> actionPerformed(ActionEvent e)
	//               mehrere Buttons: if (e.getSource() == btStart) …
	//  Textfeld:    tf.addActionListener(this);  feuert bei ENTER (R-Netzwerk)
	//  Maus-Klick:  addMouseListener(this);  -> mousePressed/Released/Clicked/Entered/Exited
	//               ALLE 5 müssen implementiert werden (oder MouseAdapter verwenden).
	//  Maus-Bewegung: addMouseMotionListener(…)  -> mouseMoved / mouseDragged
	//               (ist ein ANDERER Listener als MouseListener!)
	//  Maustaste:   e.getButton() == MouseEvent.BUTTON1 (links) / BUTTON3 (rechts)
	//  Tastatur:    addKeyListener(this); keyPressed: e.getKeyCode() == KeyEvent.VK_UP
	//               Panel braucht Fokus: setFocusable(true); requestFocusInWindow();
	//               (Pong: KeyListener am Button registriert, weil der Button Fokus hat)
	//  ComboBox:    cb.addItemListener(this); itemStateChanged feuert ZWEIMAL
	//               (DESELECTED alt + SELECTED neu) -> if (e.getStateChange() == ItemEvent.SELECTED)
	//               cb.getSelectedIndex() (int)  /  (String) cb.getSelectedItem()
	//               addItem() bei leerer Box wählt das Item aus und FEUERT schon ein Event,
	//               falls der Listener schon registriert ist -> Listener NACH addItem registrieren.
	//  String-Vergleich: text.equals("Stop"), NIE text == "Stop".
	// =================================================================================
	static class K11_Events extends JPanel implements ActionListener, ItemListener {
		private static final long serialVersionUID = 1L;
		private JButton btStartStop = new JButton("Stop");
		private JComboBox<String> cbLevel = new JComboBox<String>();
		private JTextField tfEingabe = new JTextField("1.0");
		private int periode = 1000;
		private boolean stop = false;
		private int mausX, mausY;

		public K11_Events() {
			setLayout(null);                              // Null-Layout -> setBounds nötig
			add(btStartStop).setBounds(10, 10, 100, 25);  // add gibt Component zurück
			add(cbLevel).setBounds(120, 10, 80, 25);
			add(tfEingabe).setBounds(210, 10, 80, 25);

			cbLevel.addItem("1");
			cbLevel.addItem("2");
			cbLevel.addItem("3");

			btStartStop.addActionListener(this);
			cbLevel.addItemListener(this);                // erst NACH addItem
			tfEingabe.addActionListener(this);

			// Anonyme Klasse / Adapter: nur benötigte Methoden überschreiben
			addMouseListener(new MouseAdapter() {
				@Override
				public void mousePressed(MouseEvent e) {
					mausX = e.getX();
					mausY = e.getY();
					repaint();
				}
			});
			addMouseMotionListener(new MouseAdapter() {
				@Override
				public void mouseDragged(MouseEvent e) {  // Objekt mit Maus ziehen
					mausX = e.getX();
					mausY = e.getY();
					repaint();
				}
			});
			setFocusable(true);
			addKeyListener(new KeyAdapter() {
				@Override
				public void keyPressed(KeyEvent e) {
					if (e.getKeyCode() == KeyEvent.VK_UP) {
						mausY -= 10;                       // nach OBEN = y kleiner
					} else if (e.getKeyCode() == KeyEvent.VK_DOWN) {
						mausY += 10;
					}
					mausY = K01_Rechnen.begrenzen(mausY, 0, getHeight());
					repaint();
				}
			});
		}

		@Override
		public void actionPerformed(ActionEvent e) {
			if (e.getSource() == btStartStop) {
				if (btStartStop.getText().equals("Stop")) {   // Toggle über Button-Text
					btStartStop.setText("Start");
					stop = true;
				} else {
					btStartStop.setText("Stop");
					stop = false;
				}
			} else if (e.getSource() == tfEingabe) {
				double wert = K01_Rechnen.leseDouble(tfEingabe, 1.0);
				System.out.println("Eingabe: " + wert);
			}
			requestFocusInWindow();          // Fokus zurück, damit Tasten wieder gehen
		}

		@Override
		public void itemStateChanged(ItemEvent e) {
			if (e.getStateChange() != ItemEvent.SELECTED) {
				return;                       // DESELECTED ignorieren
			}
			switch (cbLevel.getSelectedIndex()) {
			case 0:
				periode = 1000;
				break;                        // break nicht vergessen -> sonst "fall-through"
			case 1:
				periode = 800;
				break;
			default:
				periode = 500;
			}
		}

		@Override
		public void paintComponent(Graphics g) {
			super.paintComponent(g);
			g.fillOval(mausX - 5, mausY - 5, 10, 10);
			g.drawString("Periode " + periode + (stop ? " (gestoppt)" : ""), 10, 60);
		}
	}

	// =================================================================================
	// [K11b] MAUS & TASTATUR KOMPLETT (implements-Variante wie in den Kursvorlagen)
	//        #MAUS #TASTATUR #MOUSELISTENER #KEYLISTENER #ZIEHEN #DRAG #FOKUS #HOVER
	// =================================================================================
	//  DEMO: in der Kurven-Demo oben rechts auf "Maus & Tastatur" klicken.
	//
	//  REGISTRIEREN (im Konstruktor oder init des Panels):
	//     addMouseListener(this);          // Klicks:     pressed, released, clicked, entered, exited
	//     addMouseMotionListener(this);    // Bewegung:   moved, dragged
	//     addMouseWheelListener(e -> …);   // Mausrad:    e.getWheelRotation()  (-1 hoch / +1 runter)
	//     addKeyListener(this);            // Tastatur:   pressed, released, typed
	//     setFocusable(true);              // !! sonst bekommt das Panel KEINE Tasten
	//  Bei "implements XyListener" müssen ALLE Methoden des Interfaces da sein
	//  (leere Methoden sind ok). Alternative: XyAdapter (siehe [K11]) – dann nur die nötigen.
	//
	//  WELCHE MAUS-METHODE WANN?
	//   mousePressed   sofort beim Drücken            -> Spiele, Treffer, Ziehen starten
	//   mouseReleased  beim Loslassen                 -> Ziehen beenden
	//   mouseClicked   nach Drücken+Loslassen OHNE Bewegung dazwischen
	//                  (bewegt man die Maus minimal, kommt KEIN clicked!) -> für Spiele pressed nehmen
	//                  e.getClickCount() == 2  -> Doppelklick
	//   mouseEntered / mouseExited   Maus kommt ins / verlässt das Panel (Hover, U7 Person)
	//   mouseMoved     Bewegung OHNE gedrückte Taste
	//   mouseDragged   Bewegung MIT gedrückter Taste (dann kommt KEIN mouseMoved!)
	//  Infos aus dem Event:
	//   e.getX(), e.getY()             Position relativ zum Panel (nicht zum Bildschirm)
	//   e.getButton() == MouseEvent.BUTTON1 / BUTTON2 / BUTTON3   links / Mitte / rechts
	//   SwingUtilities.isRightMouseButton(e)  (funktioniert auch in mouseDragged)
	//   e.isShiftDown(), e.isControlDown()    Zusatztasten
	//
	//  TASTATUR:
	//   keyPressed   Taste runter (wiederholt sich beim Gedrückthalten nach kurzer Pause!)
	//   keyReleased  Taste losgelassen
	//   keyTyped     nur für ZEICHEN (Buchstaben/Ziffern), getKeyCode() ist dort immer 0!
	//   e.getKeyCode() == KeyEvent.VK_LEFT / VK_RIGHT / VK_UP / VK_DOWN / VK_SPACE /
	//                     VK_ENTER / VK_ESCAPE / VK_A … VK_Z / VK_0 … VK_9
	//   e.getKeyChar() == 'a'   (in keyTyped; unterscheidet a/A)
	//
	//  KNIFF 1 – FLÜSSIGE BEWEGUNG: In keyPressed NICHT direkt bewegen (ruckelt: 1 Schritt,
	//   Pause, dann Wiederholung). Stattdessen boolean-Merker setzen (pressed = true,
	//   released = false) und im TIMER bewegen, solange der Merker true ist.
	//  KNIFF 2 – FOKUS: Nach Klick auf Button/Textfeld hat DIESER den Fokus -> Panel bekommt
	//   keine Tasten mehr. Lösung: in mousePressed / actionPerformed requestFocusInWindow();
	//   oder (Pong) den KeyListener zusätzlich am Button registrieren:
	//   btStart.addKeyListener(spielPanel);
	//  KNIFF 3 – ZIEHEN OHNE SPRINGEN: beim Drücken Abstand Maus<->Objekt merken
	//   (griffDx = e.getX() - objX) und beim Ziehen objX = e.getX() - griffDx.
	//  KNIFF 4 – SCHRÄG: Bei zwei Tasten gleichzeitig (rechts+hoch) ist man √2 schneller.
	//   Wenn wichtig: Richtung normieren (dx, dy durch Länge teilen).
	// =================================================================================
	static class K11b_MausTastatur extends JPanel
			implements MouseListener, MouseMotionListener, KeyListener, SimpleTimerListener {
		private static final long serialVersionUID = 1L;

		// Spieler (Tastatur) – Position double, Richtungs-Merker
		private double spielerX = 150, spielerY = 300;
		private boolean links, rechts, hoch, runter, schnell;
		private static final int SPIELER_GROESSE = 40;

		// Kiste (Maus ziehen) – Referenz OBEN LINKS
		private int kisteX = 450, kisteY = 250, kisteGroesse = 80;
		private boolean ziehen = false;
		private int griffDx, griffDy;
		private boolean ueberKiste = false;    // Hover
		private Color kisteFarbe = Color.ORANGE;

		// Anzeige
		private int mausX = -1, mausY = -1;
		private boolean mausImPanel = false;
		private int klicks = 0;
		private String letzteAktion = "-";
		private String getippt = "";

		private SimpleTimer timer;

		public K11b_MausTastatur() {
			setBackground(Color.WHITE);
			setFocusable(true);                    // für Tastatur nötig

			addMouseListener(this);
			addMouseMotionListener(this);
			addKeyListener(this);
			// Mausrad: Kiste grösser/kleiner (Lambda, weil nur 1 Methode)
			addMouseWheelListener(e -> {
				kisteGroesse = K01_Rechnen.begrenzen(kisteGroesse - 5 * e.getWheelRotation(), 20, 200);
				repaint();
			});

			timer = new SimpleTimer(15, this);      // Objekte oben sind schon erzeugt -> sicher
			timer.start();
		}

		// ------------------------------------------------------------ TIMER: Bewegung
		@Override
		public void timerAction() {
			// Timer läuft schon, bevor das Fenster sichtbar ist -> getWidth() == 0.
			// Ohne diese Abfrage drückt die Rand-Begrenzung den Spieler in die Ecke!
			if (getWidth() == 0) {
				return;
			}
			double v = schnell ? 7 : 3;            // Shift = schneller
			double dx = 0, dy = 0;
			if (links) {
				dx -= v;
			}
			if (rechts) {
				dx += v;
			}
			if (hoch) {
				dy -= v;                            // hoch = y KLEINER
			}
			if (runter) {
				dy += v;
			}
			spielerX += dx;
			spielerY += dy;
			// am Rand begrenzen (Referenz = Mitte)
			int r = SPIELER_GROESSE / 2;
			spielerX = Math.max(r, Math.min(getWidth() - r, spielerX));
			spielerY = Math.max(r, Math.min(getHeight() - r, spielerY));
			repaint();
		}

		// ------------------------------------------------------------ TASTATUR
		@Override
		public void keyPressed(KeyEvent e) {
			switch (e.getKeyCode()) {
			case KeyEvent.VK_LEFT:
			case KeyEvent.VK_A:                     // mehrere case -> gleicher Code
				links = true;
				break;
			case KeyEvent.VK_RIGHT:
			case KeyEvent.VK_D:
				rechts = true;
				break;
			case KeyEvent.VK_UP:
			case KeyEvent.VK_W:
				hoch = true;
				break;
			case KeyEvent.VK_DOWN:
			case KeyEvent.VK_S:
				runter = true;
				break;
			case KeyEvent.VK_SHIFT:
				schnell = true;
				break;
			case KeyEvent.VK_SPACE:                 // einmalige Aktion
				spielerX = getWidth() / 2.0;
				spielerY = getHeight() / 2.0;
				break;
			case KeyEvent.VK_ESCAPE:
				getippt = "";
				break;
			default:
				break;
			}
			letzteAktion = "keyPressed: " + KeyEvent.getKeyText(e.getKeyCode());
		}

		@Override
		public void keyReleased(KeyEvent e) {
			switch (e.getKeyCode()) {
			case KeyEvent.VK_LEFT:
			case KeyEvent.VK_A:
				links = false;
				break;
			case KeyEvent.VK_RIGHT:
			case KeyEvent.VK_D:
				rechts = false;
				break;
			case KeyEvent.VK_UP:
			case KeyEvent.VK_W:
				hoch = false;
				break;
			case KeyEvent.VK_DOWN:
			case KeyEvent.VK_S:
				runter = false;
				break;
			case KeyEvent.VK_SHIFT:
				schnell = false;
				break;
			default:
				break;
			}
		}

		@Override
		public void keyTyped(KeyEvent e) {
			char c = e.getKeyChar();                // hier getKeyChar, NICHT getKeyCode
			if (Character.isLetterOrDigit(c) && getippt.length() < 30) {
				getippt += c;
			}
		}

		// ------------------------------------------------------------ MAUS (MouseListener)
		@Override
		public void mousePressed(MouseEvent e) {
			requestFocusInWindow();                 // Fokus holen -> Tasten gehen wieder
			if (K07_Kollision.trefferObenLinks(e.getX(), e.getY(), kisteX, kisteY, kisteGroesse, kisteGroesse)) {
				if (e.getButton() == MouseEvent.BUTTON1) {        // links: ziehen
					ziehen = true;
					griffDx = e.getX() - kisteX;    // Griffpunkt merken
					griffDy = e.getY() - kisteY;
				} else if (e.getButton() == MouseEvent.BUTTON3) { // rechts: Farbe
					kisteFarbe = (kisteFarbe == Color.ORANGE) ? Color.MAGENTA : Color.ORANGE;
				}
			}
			letzteAktion = "mousePressed Taste " + e.getButton() + " bei " + e.getX() + "/" + e.getY();
			repaint();
		}

		@Override
		public void mouseReleased(MouseEvent e) {
			ziehen = false;
			letzteAktion = "mouseReleased";
		}

		@Override
		public void mouseClicked(MouseEvent e) {
			klicks++;
			if (e.getClickCount() == 2) {           // Doppelklick: Spieler hierher
				spielerX = e.getX();
				spielerY = e.getY();
				letzteAktion = "Doppelklick!";
			}
		}

		@Override
		public void mouseEntered(MouseEvent e) {
			mausImPanel = true;
		}

		@Override
		public void mouseExited(MouseEvent e) {
			mausImPanel = false;
			ueberKiste = false;
			repaint();
		}

		// ------------------------------------------------------------ MAUS (MouseMotionListener)
		@Override
		public void mouseMoved(MouseEvent e) {
			mausX = e.getX();
			mausY = e.getY();
			ueberKiste = K07_Kollision.trefferObenLinks(mausX, mausY, kisteX, kisteY, kisteGroesse, kisteGroesse);
			setCursor(java.awt.Cursor.getPredefinedCursor(
					ueberKiste ? java.awt.Cursor.HAND_CURSOR : java.awt.Cursor.DEFAULT_CURSOR));
		}

		@Override
		public void mouseDragged(MouseEvent e) {
			mausX = e.getX();
			mausY = e.getY();
			if (ziehen) {
				kisteX = e.getX() - griffDx;        // ohne griffDx springt die Ecke zur Maus
				kisteY = e.getY() - griffDy;
				// im Panel halten:
				kisteX = K01_Rechnen.begrenzen(kisteX, 0, getWidth() - kisteGroesse);
				kisteY = K01_Rechnen.begrenzen(kisteY, 0, getHeight() - kisteGroesse);
			}
		}

		// ------------------------------------------------------------ ZEICHNEN
		@Override
		public void paintComponent(Graphics g) {
			super.paintComponent(g);
			// Kiste
			g.setColor(kisteFarbe);
			g.fillRect(kisteX, kisteY, kisteGroesse, kisteGroesse);
			if (ueberKiste || ziehen) {
				g.setColor(Color.BLACK);
				((Graphics2D) g).setStroke(new BasicStroke(3));
				g.drawRect(kisteX, kisteY, kisteGroesse, kisteGroesse);
				((Graphics2D) g).setStroke(new BasicStroke(1));
			}
			// Spieler (Referenz Mitte)
			g.setColor(Color.BLUE);
			K04_Koordinaten.kreisMitte(g, (int) spielerX, (int) spielerY, SPIELER_GROESSE / 2);
			// Fadenkreuz an Mausposition
			if (mausImPanel) {
				g.setColor(Color.GRAY);
				g.drawLine(mausX - 10, mausY, mausX + 10, mausY);
				g.drawLine(mausX, mausY - 10, mausX, mausY + 10);
			}
			// Info
			g.setColor(Color.BLACK);
			int y = 20;
			g.drawString("Pfeile/WASD bewegen (Shift = schnell), Leertaste = Mitte, Doppelklick = hierher", 10, y);
			g.drawString("Kiste: links ziehen, rechts Farbe, Mausrad Grösse", 10, y += 18);
			g.drawString("Maus " + mausX + "/" + mausY + (mausImPanel ? " (im Panel)" : " (draussen)")
					+ "   Klicks: " + klicks, 10, y += 18);
			g.drawString("Letzte Aktion: " + letzteAktion, 10, y += 18);
			g.drawString("Getippt (keyTyped, ESC löscht): " + getippt, 10, y += 18);
			if (!hasFocus()) {
				g.setColor(Color.RED);
				g.drawString("Kein Fokus -> Tasten gehen nicht. Ins Panel klicken!", 10, y += 18);
			}
		}

		/** Eigenes Fenster öffnen (vom Demo-Button aufgerufen). */
		static void zeigen() {
			JFrame f = new JFrame("[K11b] Maus & Tastatur");
			K11b_MausTastatur p = new K11b_MausTastatur();
			p.setPreferredSize(new Dimension(800, 550));
			f.add(p);
			f.pack();
			f.setLocationRelativeTo(null);
			f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);   // nur dieses Fenster schliessen
			f.addWindowListener(new java.awt.event.WindowAdapter() {
				@Override
				public void windowClosed(java.awt.event.WindowEvent e) {
					p.timer.stopTimer();            // Timer-Thread beenden
				}
			});
			f.setVisible(true);
			p.requestFocusInWindow();               // erst NACH setVisible wirksam
		}
	}

	// =================================================================================
	// [K11c] TOGGLE / UMSCHALTEN   #TOGGLE #UMSCHALTEN #BOOLEAN #STARTSTOP #TERNAER
	// =================================================================================
	//  boolean umdrehen:      pause = !pause;          <- DAS ist Toggle in Java
	//     NICHT  pause ~= pause;   (~= gibt es nicht; ~ ist bitweises NICHT nur für int)
	//     NICHT  pause != pause;   (ist ein VERGLEICH, ergibt immer false, ändert nichts)
	//     NICHT  !pause;           (allein: Compilerfehler "not a statement" – Zuweisung fehlt)
	//     auch gültig:  pause ^= true;   (XOR mit true)
	//  Attribut eines anderen Objekts:   playPanel.pause = !playPanel.pause;
	//     (oder mit Setter:  playPanel.setPause(!playPanel.isPause());)
	//
	//  Ternärer Operator (Kurz-if) für "je nach Zustand A oder B":
	//     bedingung ? wennWahr : wennFalsch
	//     btStart.setText(pause ? "Start" : "Stop");
	//     g.setColor(an ? Color.RED : Color.BLACK);      (7-Segment ein/aus)
	//
	//  Andere "Toggles":
	//     Richtung umkehren:     vx = -vx;   oder  vx *= -1;
	//     Vorzeichen abwechseln: vz = -vz;   ((-1)^k ohne Math.pow, Fourier)
	//     0 <-> 1:               wert = 1 - wert;
	//     Durch n Zustände:      index = (index + 1) % n;     (Level 0,1,2,0,1,2 …)
	//     Rückwärts:             index = (index - 1 + n) % n;
	//     Zwei Bilder/Farben:    bild = (bild == bildA) ? bildB : bildA;
	//     Button-Text als Zustand (Pong-Muster): if (bt.getText().equals("Stop")) …
	//        -> funktioniert, aber ein boolean-Attribut ist robuster (Text kann sich ändern).
	//     JToggleButton / JCheckBox haben den Zustand schon eingebaut: isSelected()
	//
	//  Timer pausieren per Toggle: in timerAction()  if (pause) return;   (Timer läuft weiter,
	//  tut aber nichts). Nicht stopTimer() – ein gestoppter SimpleTimer kann nicht neu starten.
	// =================================================================================
	static class K11c_Toggle implements ActionListener {
		private JButton btStartStop = new JButton("Start");
		private boolean pause = true;
		private double vx = 4;
		private int level = 0;
		private static final String[] LEVEL_NAMEN = { "leicht", "mittel", "schwer" };
		private Color farbe = Color.RED;

		K11c_Toggle() {
			btStartStop.addActionListener(this);
		}

		/** Start/Stop-Button: Zustand umschalten und Text anpassen */
		@Override
		public void actionPerformed(ActionEvent e) {
			pause = !pause;                                        // Toggle
			btStartStop.setText(pause ? "Start" : "Stop");         // Ternär
		}

		void richtungUmkehren() {
			vx = -vx;
		}

		void naechstesLevel() {
			level = (level + 1) % LEVEL_NAMEN.length;             // 0 -> 1 -> 2 -> 0
		}

		void farbeWechseln() {
			farbe = (farbe == Color.RED) ? Color.BLUE : Color.RED; // Konstanten: == ok
		}

		private static int fehler = 0;

		private static void pruefe(String was, Object ist, Object soll) {
			boolean ok = String.valueOf(ist).equals(String.valueOf(soll));
			if (!ok) {
				fehler++;
			}
			System.out.println((ok ? "OK   " : "FAIL ") + was + " = " + ist + (ok ? "" : "  (soll " + soll + ")"));
		}

		static void selbsttest() {
			System.out.println("===== [K11c] Toggle Selbsttest =====");
			K11c_Toggle t = new K11c_Toggle();
			t.btStartStop.doClick();
			pruefe("1. Klick: pause / Text", t.pause + " / " + t.btStartStop.getText(), "false / Stop");
			t.btStartStop.doClick();
			pruefe("2. Klick: pause / Text", t.pause + " / " + t.btStartStop.getText(), "true / Start");
			t.richtungUmkehren();
			pruefe("vx = -vx", t.vx, -4.0);
			t.naechstesLevel();
			t.naechstesLevel();
			t.naechstesLevel();
			pruefe("3x naechstesLevel (Modulo)", LEVEL_NAMEN[t.level], "leicht");
			t.farbeWechseln();
			pruefe("farbeWechseln", t.farbe.equals(Color.BLUE), true);
			boolean b = true;
			b ^= true;
			pruefe("b ^= true", b, false);
			System.out.println(fehler == 0 ? "Alle Toggle-Tests OK" : fehler + " Toggle-Tests FEHLGESCHLAGEN");
		}
	}

	// =================================================================================
	// [K12] GUI-GRUNDGERÜST & ZEICHNEN   #GUI #FRAME #PANEL #ZEICHNEN
	// =================================================================================
	//  ---- KOMPONENTEN AUF EIN PANEL SETZEN (add-Muster) ----   #ADD #SETBOUNDS #NULLLAYOUT
	//  Code: K12_Zeichnen.AddMusterPanel (weiter unten)
	//
	//  REGEL: setBounds() sagt nur WO.  Erst add() legt die Komponente aufs Panel.
	//         Ohne add -> unsichtbar, egal wie korrekt setBounds ist!
	//
	//    setLayout(null);                              // 1. Null-Layout (sonst ignoriert setBounds)
	//    add(btStart).setBounds(250, 550, 100, 30);    // 2. add + Position in EINER Zeile
	//                                                  //    (geht, weil add() die Komponente zurückgibt)
	//    // gleichwertig in zwei Zeilen:
	//    btStart.setBounds(250, 550, 100, 30);
	//    add(btStart);
	//
	//  CHECKLISTE pro Komponente (Button, Label, Textfeld, ComboBox, Unter-Panel):
	//    [ ] Attribut erzeugt (new …)            [ ] add(…)
	//    [ ] setBounds(x, y, breite, hoehe)      [ ] Listener registriert (falls Events)
	//
	//  Kniffe:
	//   - Label, das nie mehr verändert wird: direkt  add(new JLabel("Level")).setBounds(…);
	//     Label, dessen Text sich ändert (Punkte): als ATTRIBUT, damit setText() möglich ist.
	//   - Unter-Panel (PlayPanel im HeaderPanel) ist auch eine Komponente: add + setBounds.
	//     Seine Grösse kommt von setBounds (nicht setPreferredSize) -> getWidth() stimmt erst
	//     danach.
	//   - ComboBox füllen VOR addItemListener (sonst feuert schon das erste addItem):
	//        for (int i = 0; i < items.length; i++) { cbLevel.addItem(items[i]); }
	//     oder bei der Deklaration: new JComboBox<String>(items)  – ABER nur, wenn items
	//     im Code OBERHALB von cbLevel deklariert ist. Attribute werden von oben nach unten
	//     initialisiert; steht items darunter, ist es dort noch null -> NullPointerException.
	//   - Gleiches gilt für Attribute, die andere Attribute brauchen:
	//        private JLabel jlPoints = new JLabel("Points");
	//        private PlayPanel playPanel = new PlayPanel(jlPoints);   // jlPoints muss DARÜBER stehen
	//   - Komponente erst NACH setVisible(true) hinzugefügt (z.B. im actionPerformed):
	//        add(neu).setBounds(…);  revalidate();  repaint();   // sonst erscheint sie nicht sofort
	//   - Entfernen: remove(komponente); repaint();
	//   - Überlappung: Was zuerst geadded wird, liegt OBEN (Z-Reihenfolge).
	//   - Komponente liegt ausserhalb der Panelgrösse (y = 550 bei Höhe 500) -> abgeschnitten.
	//     Panelgrösse (setPreferredSize im Frame) prüfen!
	//   - Hilfsvariable für Zeilen (BMI/R-Netzwerk): int y = 20; … y += 30; spart Rechnerei.
	//
	//  Frame-Reihenfolge:
	//    view.setPreferredSize(new Dimension(800, 600));
	//    add(view);
	//    pack();                       // erst JETZT hat das Panel eine Grösse
	//    view.init();                  // init NACH pack, falls getWidth()/getHeight() gebraucht
	//    setLocationRelativeTo(null);  // Bildschirmmitte
	//    setVisible(true);
	//    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	//  -> Im Konstruktor des Panels ist getWidth() noch 0 !  (Lokomotive: yStart = getHeight()*0.75)
	//
	//  paintComponent:
	//    - IMMER super.paintComponent(g); als erste Zeile (löscht alten Inhalt).
	//    - nie selbst aufrufen -> repaint();
	//    - wird oft aufgerufen (Resize, Überdecken) -> keine Zufallszahlen / Zustandsänderung
	//      darin, sonst ändert sich das Bild bei jedem Neuzeichnen (Forest: Bäume springen).
	//      Lösung: Zufallswerte einmal in init() in Arrays speichern, in paint nur zeichnen.
	//    - setBackground() gehört in init()/Konstruktor, nicht in paintComponent.
	//
	//  Zeichenbefehle (x,y = oben links):
	//    g.setColor(Color.RED);   new Color(r, g, b);  Color.decode("#8b3700");
	//    g.drawLine(x1, y1, x2, y2);
	//    g.drawRect / fillRect(x, y, b, h);    drawRoundRect(x, y, b, h, bogenB, bogenH)
	//    g.drawOval / fillOval(x, y, b, h);    Kreis: b == h
	//    g.drawArc / fillArc(x, y, b, h, startWinkel, winkelBreite)  (Grad, 0 = 3 Uhr, Gegenuhrzeiger)
	//    g.drawPolygon / fillPolygon(int[] xs, int[] ys, n);
	//    g.drawString("Text", x, yGrundlinie);  g.setFont(new Font("Arial", Font.BOLD, 20));
	//    g.drawImage(bild, x, y, null);  /  g.drawImage(bild, x, y, breite, hoehe, null);
	//  Bilder: Utility.loadResourceImage("name.png") -> Datei in src/bilder/
	//          Utility.loadResourceImage("name.png", 100, -1)  (-1 = Seitenverhältnis behalten)
	//          bild.getWidth(null), bild.getHeight(null)
	//  Sound:  Clip c = Utility.loadAudioClip("x.wav"); c.setFramePosition(0); c.start();
	// =================================================================================
	static class K12_Zeichnen {

		/**
		 * add-Muster komplett (wie HeaderPanel aus P2_1Ea_HS25): Steuerleiste unten,
		 * Spielfeld-Panel oben, ComboBox aus Array, Punkte-Label als Attribut.  #ADD
		 */
		static class AddMusterPanel extends JPanel implements ActionListener, ItemListener {
			private static final long serialVersionUID = 1L;
			// Reihenfolge der Attribute ist wichtig (von oben nach unten initialisiert)!
			private String[] items = { "1", "2", "3" };                    // VOR cbLevel
			private JButton btStartStop = new JButton("Start/Stop");
			private JLabel jlPoints = new JLabel("Points: 0");             // Attribut: wird geändert
			private JComboBox<String> cbLevel = new JComboBox<String>(items); // items existiert schon
			private JPanel spielfeld = new JPanel();                       // steht für PlayPanel
			private int punkte = 0;

			public AddMusterPanel() {
				setLayout(null);

				spielfeld.setBackground(Color.DARK_GRAY);
				add(spielfeld).setBounds(0, 0, 900, 500);                // Unter-Panel: auch add!
				add(btStartStop).setBounds(250, 550, 100, 30);
				add(new JLabel("Level")).setBounds(400, 520, 100, 30);    // nie mehr geändert
				add(cbLevel).setBounds(400, 550, 100, 30);
				add(jlPoints).setBounds(550, 550, 100, 30);

				// Variante, falls die ComboBox leer erzeugt wurde:
				// for (int i = 0; i < items.length; i++) { cbLevel.addItem(items[i]); }

				btStartStop.addActionListener(this);                      // Listener zuletzt
				cbLevel.addItemListener(this);
			}

			@Override
			public void actionPerformed(ActionEvent e) {
				punkte++;
				jlPoints.setText("Points: " + punkte);                    // darum Attribut
			}

			@Override
			public void itemStateChanged(ItemEvent e) {
				if (e.getStateChange() == ItemEvent.SELECTED) {
					System.out.println("Level " + cbLevel.getSelectedItem());
				}
			}
		}

		/** Muster: Objekt relativ zu einem Referenzpunkt zeichnen (Baum, Widerstand, Haus) */
		static void baum(Graphics g, int x, int y) {        // x,y = unten Mitte Stamm
			g.setColor(new Color(139, 55, 0));
			g.fillRect(x - 10, y - 50, 20, 50);
			g.setColor(new Color(12, 80, 0));
			g.fillOval(x - 20, y - 50 + 15 - 170, 40, 170);
		}

		/** Viele Objekte in Reihe/Raster: Position aus Index berechnen */
		static void raster(Graphics g, int zeilen, int spalten, int abstand) {
			for (int i = 0; i < zeilen; i++) {
				for (int j = 0; j < spalten; j++) {
					g.drawRect(20 + j * abstand, 20 + i * abstand, abstand - 5, abstand - 5);
				}
			}
		}

		/** Regelmässiges n-Eck (Stern, Sechseck) mit Polygon */
		static Polygon nEck(int cx, int cy, int r, int n) {
			Polygon p = new Polygon();
			for (int i = 0; i < n; i++) {
				double w = 2 * Math.PI * i / n - Math.PI / 2;    // Start oben
				p.addPoint(cx + (int) (r * Math.cos(w)), cy + (int) (r * Math.sin(w)));
			}
			return p;
		}

		/** Stern mit abwechselnd äusserem/innerem Radius */
		static Polygon stern(int cx, int cy, int rAussen, int rInnen, int zacken) {
			Polygon p = new Polygon();
			for (int i = 0; i < 2 * zacken; i++) {
				int r = (i % 2 == 0) ? rAussen : rInnen;
				double w = Math.PI * i / zacken - Math.PI / 2;
				p.addPoint(cx + (int) (r * Math.cos(w)), cy + (int) (r * Math.sin(w)));
			}
			return p;
		}

		/** Farbverlauf: Farbe aus Wert berechnen (0..1 -> blau..rot) */
		static Color farbeAusWert(double w) {
			w = Math.max(0, Math.min(1, w));
			return new Color((int) (255 * w), 0, (int) (255 * (1 - w)));   // Werte 0..255!
		}

		/** 7-Segment-Muster als Tabelle statt riesigem switch (U10) */
		static final boolean[][] SIEBEN_SEGMENT = {
				// a     b     c     d     e     f     g
				{ true, true, true, true, true, true, false },     // 0
				{ false, true, true, false, false, false, false }, // 1
				{ true, true, false, true, true, false, true },    // 2
				{ true, true, true, true, false, false, true },    // 3
				{ false, true, true, false, false, true, true },   // 4
				{ true, false, true, true, false, true, true },    // 5
				{ true, false, true, true, true, true, true },     // 6
				{ true, true, true, false, false, false, false },  // 7
				{ true, true, true, true, true, true, true },      // 8
				{ true, true, true, true, false, true, true }      // 9
		};
		// Verwendung: for (int i = 0; i < 7; i++) segment[i].setzeZustand(SIEBEN_SEGMENT[zahl][i]);
	}

	// =================================================================================
	// [K13] STOLPERFALLEN AUS DEN EIGENEN PROJEKTEN   #BUG
	// =================================================================================
	//  1. LokomotiveFrame (Prüfung!): do { x--; y--; } while (x > 200);  in paintComponent
	//     -> die ganze Schleife läuft in EINEM Zeichnen-Durchgang: Lok springt sofort ans
	//        Ziel, keine Animation.  RICHTIG: im timerAction pro Tick EINEN Schritt:
	//          public void timerAction() { if (x > 200) { x--; y--; } repaint(); }
	//     Ausserdem: Kummerland-Zweig startet keinen Timer -> es passiert nichts.
	//
	//  2. Ballon.flaeche(): Math.pow(this.d / 2, 2) mit int d  -> d/2 abgeschnitten.
	//     RICHTIG: Math.pow(d / 2.0, 2)
	//
	//  3. Ballon(): this(250, 80, 50, "img"); counter++;  -> der aufgerufene Konstruktor
	//     zählt schon -> counter wird DOPPELT erhöht.
	//
	//  4. Uhr.setzeZeit(): calendar.get(Calendar.HOUR) -> 0..11.  Für 24h: HOUR_OF_DAY.
	//
	//  5. U8 multiplyMatrix: Schleifengrenzen  j < m1[i].length,  k < m2[j].length
	//     funktioniert nur zufällig bei 3x3. RICHTIG: j < m2[0].length, k < m1[0].length.
	//     Und Reihenfolge: Aufgabe sagt A*B -> multiplyMatrix(matrixA, matrixB) (nicht B, A).
	//     Init-Schleife: j < matrixA.length sollte j < matrixA[i].length sein.
	//
	//  6. Shooter: Bild mit OBEN LINKS gezeichnet (drawImage(bild, x, y)), aber Treffer mit
	//     Math.abs(x - mausX) < GROESSE geprüft -> Trefferzone falsch (zu gross, verschoben).
	//     Zeichnen-Referenz und Treffer-Referenz müssen gleich sein (beide Mitte -> GROESSE/2).
	//     Und: & statt && (funktioniert, wertet aber immer beide Seiten aus) -> && verwenden.
	//
	//  7. ForestFrame: Math.random() in paintComponent -> Wald ändert sich bei jedem
	//     Resize/Neuzeichnen. Zufallspositionen in init() einmal in Arrays speichern.
	//
	//  8. UhrPanel: setBackground(Color.BLACK) in paintComponent -> gehört in Konstruktor.
	//
	//  9. Person (U7): Konstruktor mit 2 Parametern registriert keinen MouseListener und
	//     lädt kein Bild -> Bild == null (darum if (Bild != null)). Alle Konstruktoren
	//     prüfen bzw. mit this(...) verketten.
	//
	// 10. Frame: setVisible(true) VOR setLocationRelativeTo(null) -> Fenster springt.
	//     Besser: pack(); setLocationRelativeTo(null); setVisible(true);
	//
	// 11. Kuchenrechner: (float)((int)(faktor * eier))  -> Eier abgeschnitten (1.9 -> 1).
	//     Wenn runden gewünscht: Math.round(faktor * eier).
	//
	// 12. Fourier: Double.parseDouble("1,5") -> NumberFormatException. Komma ersetzen
	//     oder try/catch (siehe K01_Rechnen.leseDouble).
	//
	// 13. Lokales Attribut verdeckt Feld (Shadowing):
	//        private int x;   public void init() { int x = 50; }   -> Feld x bleibt 0!
	//     RICHTIG: x = 50;  (ohne Typ davor)
	//
	// 14. Semikolon nach if / for:   if (x > 5);  { … }   -> Block läuft IMMER.
	//                                for (int i=0; i<10; i++);  { … } -> läuft 1x.
	//
	// 15. switch ohne break -> fällt in den nächsten case durch.
	//     return in switch (MyCondition) beendet die ganze Methode.
	//
	// 16. Exception in timerAction() (z.B. NullPointerException) BEENDET den SimpleTimer-
	//     Thread still -> Animation bleibt stehen, Konsole zeigt "Exception in thread Thread-0".
	//     Objekte, die im Timer benutzt werden, VOR timer.start() erzeugen bzw. auf null prüfen.
	//     (Gefunden beim Testen der Demo [K99]: Wechsel auf "Pong".)
	//
	// 17. Timer im Konstruktor gestartet + Rand-Begrenzung mit getWidth()/getHeight():
	//     Solange das Fenster noch nicht sichtbar ist, sind beide 0 -> Objekt wird an den
	//     Rand/in die Ecke gedrückt. In timerAction: if (getWidth() == 0) return;
	//     (Gefunden beim Testen von [K11b].)
	//
	// 18. P2_1Ea_HS25 HeaderPanel: nur setBounds() für alle Komponenten, aber kein add()
	//     -> Fenster bleibt leer. Dazu war die ComboBox leer (Array items nie verwendet).
	//     RICHTIG: add(x).setBounds(…) für jede Komponente, Items vor dem Listener. [K12] #ADD
	// =================================================================================

	// =================================================================================
	// [K14] FEHLERMELDUNGEN -> URSACHE   #FEHLER #EXCEPTION
	// =================================================================================
	//  NullPointerException            Objekt nie mit new erzeugt (Array-Elemente sind null!),
	//                                  Bild nicht gefunden (falscher Name / nicht in src/bilder),
	//                                  timer.stopTimer() bevor timer erzeugt wurde.
	//  ArrayIndexOutOfBoundsException  i <= length statt i < length; Index -1; Zeile/Spalte vertauscht.
	//  NumberFormatException           parseInt("") / parseInt("1.5") / parseDouble("1,5").
	//  ArithmeticException / by zero   nur bei int-Division durch 0 (double gibt Infinity/NaN).
	//  IllegalThreadStateException     timer.start() zweimal auf demselben SimpleTimer.
	//  ClassCastException              falscher Cast, vorher mit instanceof prüfen.
	//  StackOverflowError              Rekursion ohne Abbruchbedingung.
	//  ---- Compiler ----
	//  "Type mismatch: cannot convert from double to int"   -> (int) casten, ganze Klammer.
	//  "Cannot make a static reference to the non-static …" -> in main (static) zuerst Objekt erzeugen.
	//  "Implicit super constructor X() is undefined"        -> super(…) mit Parametern aufrufen.
	//  "Constructor call must be the first statement"       -> super()/this() an erste Stelle.
	//  "The type X must implement the inherited abstract method …" -> alle Interface-Methoden
	//                                                          implementieren (MouseListener: 5!).
	//  "Cannot reduce the visibility of the inherited method" -> public vergessen (timerAction).
	//  "This method must return a result of type int"       -> return in jedem Zweig.
	//  "The local variable x may not have been initialized" -> lokale Variablen haben keinen
	//                                                          Standardwert, initialisieren.
	//  "Local variable x defined in an enclosing scope must be final or effectively final"
	//                                                       -> in anonymer Klasse/Lambda nur
	//                                                          Attribute ändern, keine lokalen Variablen.
	//  "Unreachable code"                                   -> Code nach return/break.
	//  "Duplicate local variable"                           -> Variable zweimal deklariert.
	// =================================================================================

	// =================================================================================
	// [K15] STRINGS VERGLEICHEN & ZERLEGEN   #STRING #EQUALS #VERGLEICH #TEILSTRING
	//        #SUBSTRING #STARTSWITH #CONTAINS #INDEXOF #CHARAT #SPLIT #COMPARETO
	// =================================================================================
	//  GANZE STRINGS VERGLEICHEN
	//   s.equals("Stop")              inhaltlich gleich?   <- IMMER so
	//   s == "Stop"                   FALSCH: vergleicht Referenzen (gleiches Objekt?)
	//     Tückisch: "Laplace" == "Laplace" ist zufällig true (Literale werden geteilt),
	//     aber new String("Laplace") == "Laplace", Text aus getText(), substring(),
	//     Eingabe usw. sind false -> Programm geht mal, mal nicht.
	//   "Stop".equals(s)              null-sicher (s darf null sein, kein NPE)
	//   s.equalsIgnoreCase("stop")    Gross/klein egal
	//   s.trim().equals("f")          Leerzeichen vorne/hinten aus Textfeld entfernen!
	//   s.isEmpty()                   ""  (Länge 0)      s.isBlank()  nur Leerzeichen
	//   s.compareTo(t)                <0: s vor t (alphabetisch), 0: gleich, >0: s nach t
	//                                 (zum Sortieren; Grossbuchstaben kommen VOR Kleinen!)
	//   s.compareToIgnoreCase(t)
	//   switch (s) { case "Laplace": … }   benutzt intern equals -> ok (Java 7+)
	//
	//  TEILE VERGLEICHEN                        Beispiel s = "Hallo Welt"
	//   s.startsWith("Hal")           true      beginnt mit
	//   s.endsWith("Welt")            true      endet mit
	//   s.startsWith("Welt", 6)       true      beginnt AB Index 6 mit "Welt"
	//   s.contains("lo W")            true      kommt irgendwo vor
	//   s.indexOf("l")                2         erste Position (-1 = nicht gefunden!)
	//   s.indexOf("l", 4)             8         suchen ab Index 4
	//   s.lastIndexOf("l")            8         letzte Position
	//   s.substring(6)                "Welt"    ab Index 6 bis Ende
	//   s.substring(0, 5)             "Hallo"   von 0 bis 5 EXKLUSIVE (Länge = 5 - 0)
	//   s.substring(a, b).equals(t)   Teilstück vergleichen
	//   s.regionMatches(true, 6, "WELT", 0, 4)   Teil vergleichen, Gross/klein egal
	//   s.charAt(0) == 'H'            EINZELNES Zeichen: char mit == und ' ' (einfache Anf.!)
	//   s.length()                    10        (Klammern! Bei Arrays: arr.length ohne)
	//   Fehler: substring/charAt mit Index > length -> StringIndexOutOfBoundsException
	//
	//  UMWANDELN / ZERLEGEN
	//   s.toLowerCase() / toUpperCase()   s.trim()   s.strip()
	//   s.replace("a", "b")               ALLE Vorkommen ersetzen
	//   String[] teile = "12;7;3".split(";")   -> {"12","7","3"}   (Punkt: split("\\.") !)
	//   String.join(", ", teile)          Teile wieder zusammensetzen
	//   s.toCharArray()                   char[] zum Durchlaufen
	//   Strings sind UNVERÄNDERLICH: s.toUpperCase(); allein bewirkt NICHTS
	//                                -> s = s.toUpperCase();
	//
	//  CHAR-TRICKS
	//   char c = s.charAt(i);
	//   Character.isDigit(c)  isLetter(c)  isUpperCase(c)  isWhitespace(c)
	//   int ziffer = c - '0';          '7' -> 7
	//   char naechster = (char) (c + 1);  'a' -> 'b'
	//   c >= 'a' && c <= 'z'           Kleinbuchstabe?
	//   String aus char: "" + c  oder  String.valueOf(c)
	// =================================================================================
	static class K15_Strings {

		// Typische Prüfungs-Methoden für Teil-Vergleiche:

		/** Beginnt der Text mit dem Präfix, Gross/klein egal?  ("FHNW-EIT", "fhnw") */
		static boolean beginntMitIgnoreCase(String text, String praefix) {
			return text.toLowerCase().startsWith(praefix.toLowerCase());
			// oder: text.regionMatches(true, 0, praefix, 0, praefix.length())
		}

		/** Endung prüfen, z.B. Bilddatei: "foto.PNG" */
		static boolean istBild(String dateiname) {
			String klein = dateiname.toLowerCase();
			return klein.endsWith(".png") || klein.endsWith(".jpg") || klein.endsWith(".jpeg");
		}

		/** Wie oft kommt teil im Text vor?  ("abcabcab", "ab") -> 3 */
		static int anzahlVorkommen(String text, String teil) {
			int anzahl = 0;
			int pos = text.indexOf(teil);
			while (pos != -1) {                    // -1 = nicht (mehr) gefunden
				anzahl++;
				pos = text.indexOf(teil, pos + teil.length());   // hinter dem Fund weitersuchen
			}
			return anzahl;
		}

		/** Wie oft kommt ein Zeichen vor? */
		static int anzahlZeichen(String text, char zeichen) {
			int anzahl = 0;
			for (int i = 0; i < text.length(); i++) {
				if (text.charAt(i) == zeichen) {   // char -> == ist hier RICHTIG
					anzahl++;
				}
			}
			return anzahl;
		}

		/** Teil zwischen zwei Markierungen holen: ("Name=[Kevin];", "[", "]") -> "Kevin" */
		static String zwischen(String text, String start, String ende) {
			int a = text.indexOf(start);
			if (a == -1) {
				return "";
			}
			a += start.length();                   // HINTER die Startmarke
			int b = text.indexOf(ende, a);
			if (b == -1) {
				return "";
			}
			return text.substring(a, b);
		}

		/** Text vor / nach dem ersten Trennzeichen: "U = 10 V" -> "U ", " 10 V" */
		static String vor(String text, String trenner) {
			int i = text.indexOf(trenner);
			return (i == -1) ? text : text.substring(0, i);
		}

		static String nach(String text, String trenner) {
			int i = text.indexOf(trenner);
			return (i == -1) ? "" : text.substring(i + trenner.length());
		}

		/** Gleiche Anfangsbuchstaben: Länge des gemeinsamen Präfix ("Haus", "Hase") -> 2 */
		static int gemeinsamerAnfang(String a, String b) {
			int n = Math.min(a.length(), b.length());   // sonst IndexOutOfBounds
			int i = 0;
			while (i < n && a.charAt(i) == b.charAt(i)) {
				i++;
			}
			return i;
		}

		/** Die letzten n Zeichen: ("Matrikel 12345", 3) -> "345" */
		static String letzte(String text, int n) {
			if (n >= text.length()) {
				return text;
			}
			return text.substring(text.length() - n);
		}

		/** Umdrehen */
		static String umdrehen(String text) {
			String r = "";
			for (int i = text.length() - 1; i >= 0; i--) {
				r += text.charAt(i);
			}
			return r;
			// kürzer: new StringBuilder(text).reverse().toString()
		}

		/** Palindrom (Gross/klein und Leerzeichen egal): "Ein Esel lese nie" */
		static boolean istPalindrom(String text) {
			String s = text.toLowerCase().replace(" ", "");
			for (int i = 0; i < s.length() / 2; i++) {
				if (s.charAt(i) != s.charAt(s.length() - 1 - i)) {
					return false;
				}
			}
			return true;
		}

		/** Nur Ziffern?  ("2026" true, "20a6" false, "" false) – vor parseInt prüfen */
		static boolean nurZiffern(String s) {
			if (s.isEmpty()) {
				return false;
			}
			for (int i = 0; i < s.length(); i++) {
				if (!Character.isDigit(s.charAt(i))) {
					return false;
				}
			}
			return true;
			// Regex-Variante: s.matches("\\d+")
		}

		/** Quersumme aus Text: "472" -> 13   (char - '0' = Ziffernwert) */
		static int quersummeText(String s) {
			int summe = 0;
			for (char c : s.toCharArray()) {
				summe += c - '0';
			}
			return summe;
		}

		/** Ersten Buchstaben gross: "kevin" -> "Kevin" */
		static String ersterGross(String s) {
			if (s.isEmpty()) {
				return s;
			}
			return s.substring(0, 1).toUpperCase() + s.substring(1);
		}

		/** Zahlen aus "12;7;3" summieren (split + parseInt) */
		static int summeAusText(String s, String trenner) {
			int summe = 0;
			for (String teil : s.split(trenner)) {
				summe += Integer.parseInt(teil.trim());
			}
			return summe;
		}

		/** Alphabetisch sortieren (Bubble Sort mit compareTo) */
		static void sortieren(String[] namen) {
			for (int i = 0; i < namen.length - 1; i++) {
				for (int j = 0; j < namen.length - 1 - i; j++) {
					if (namen[j].compareToIgnoreCase(namen[j + 1]) > 0) {   // > 0: falsche Reihenfolge
						String tmp = namen[j];
						namen[j] = namen[j + 1];
						namen[j + 1] = tmp;
					}
				}
			}
			// oder: Arrays.sort(namen);  (case-sensitiv: "Zebra" vor "affe")
		}

		/** Caesar-Verschlüsselung (char-Arithmetik + Modulo) */
		static String caesar(String text, int verschiebung) {
			String r = "";
			for (char c : text.toCharArray()) {
				if (c >= 'a' && c <= 'z') {
					r += (char) ('a' + (c - 'a' + verschiebung + 26) % 26);
				} else if (c >= 'A' && c <= 'Z') {
					r += (char) ('A' + (c - 'A' + verschiebung + 26) % 26);
				} else {
					r += c;
				}
			}
			return r;
		}

		/** Beispiel aus den Projekten: Eingabe aus Textfeld robust prüfen (BMI "f"/"d") */
		static String nahrungBild(JTextField tfNahrung, int index) {
			String n = tfNahrung.getText().trim().toLowerCase();   // " F " -> "f"
			if (n.startsWith("f")) {                               // auch "food", "Fleisch"
				return "food_" + index + ".jpg";
			} else if (n.startsWith("d")) {
				return "drink_" + index + ".jpg";
			}
			return "anonym.jpg";
		}

		private static int fehler = 0;

		private static void pruefe(String was, Object ist, Object soll) {
			boolean ok = String.valueOf(ist).equals(String.valueOf(soll));
			if (!ok) {
				fehler++;
			}
			System.out.println((ok ? "OK   " : "FAIL ") + was + " = " + ist + (ok ? "" : "  (soll " + soll + ")"));
		}

		static void selbsttest() {
			System.out.println("===== [K15] Strings Selbsttest =====");
			String s = "Hallo Welt";
			String eingabe = new String("Laplace");            // wie getText()
			pruefe("\"Laplace\" == new String(\"Laplace\")", "Laplace" == eingabe, false);
			pruefe("\"Laplace\".equals(new String(...))", "Laplace".equals(eingabe), true);
			pruefe("s.substring(6) == \"Welt\"", s.substring(6) == "Welt", false);
			pruefe("s.substring(6).equals(\"Welt\")", s.substring(6).equals("Welt"), true);
			pruefe("s.substring(0, 5)", s.substring(0, 5), "Hallo");
			pruefe("s.startsWith(\"Welt\", 6)", s.startsWith("Welt", 6), true);
			pruefe("s.indexOf(\"l\", 4)", s.indexOf("l", 4), 8);
			pruefe("s.indexOf(\"xyz\")", s.indexOf("xyz"), -1);
			pruefe("s.regionMatches(true, 6, \"WELT\", 0, 4)", s.regionMatches(true, 6, "WELT", 0, 4), true);
			pruefe("\"apfel\".compareTo(\"birne\") < 0", "apfel".compareTo("birne") < 0, true);
			pruefe("\"Zebra\".compareTo(\"affe\") < 0 (Gross vor klein!)", "Zebra".compareTo("affe") < 0, true);
			pruefe("beginntMitIgnoreCase(\"FHNW-EIT\", \"fhnw\")", beginntMitIgnoreCase("FHNW-EIT", "fhnw"), true);
			pruefe("istBild(\"foto.PNG\")", istBild("foto.PNG"), true);
			pruefe("anzahlVorkommen(\"abcabcab\", \"ab\")", anzahlVorkommen("abcabcab", "ab"), 3);
			pruefe("anzahlZeichen(\"Matrix\", 'r')", anzahlZeichen("Matrix", 'r'), 1);
			pruefe("zwischen(\"Name=[Kevin];\", \"[\", \"]\")", zwischen("Name=[Kevin];", "[", "]"), "Kevin");
			pruefe("nach(\"U = 10 V\", \"=\").trim()", nach("U = 10 V", "=").trim(), "10 V");
			pruefe("gemeinsamerAnfang(\"Haus\", \"Hase\")", gemeinsamerAnfang("Haus", "Hase"), 2);
			pruefe("letzte(\"Matrikel 12345\", 3)", letzte("Matrikel 12345", 3), "345");
			pruefe("umdrehen(\"Java\")", umdrehen("Java"), "avaJ");
			pruefe("istPalindrom(\"Ein Esel lese nie\")", istPalindrom("Ein Esel lese nie"), true);
			pruefe("nurZiffern(\"20a6\")", nurZiffern("20a6"), false);
			pruefe("quersummeText(\"472\")", quersummeText("472"), 13);
			pruefe("ersterGross(\"kevin\")", ersterGross("kevin"), "Kevin");
			pruefe("summeAusText(\"12; 7;3\", \";\")", summeAusText("12; 7;3", ";"), 22);
			pruefe("caesar(\"Hallo, xyz\", 3)", caesar("Hallo, xyz", 3), "Kdoor, abc");
			String[] namen = { "Fourier", "laplace", "Euler", "bode" };
			sortieren(namen);
			pruefe("sortieren", Arrays.toString(namen), "[bode, Euler, Fourier, laplace]");
			String t = "abc";
			t.toUpperCase();                                        // bewirkt nichts!
			pruefe("t.toUpperCase(); ohne Zuweisung", t, "abc");
			pruefe("\"Summe \" + 1 + 2", "Summe " + 1 + 2, "Summe 12");
			pruefe("'7' - '0'", '7' - '0', 7);
			System.out.println(fehler == 0 ? "Alle String-Tests OK" : fehler + " String-Tests FEHLGESCHLAGEN");
		}
	}

	// =================================================================================
	// [K16] UMWANDLUNGEN: STRING <-> INT / DOUBLE / CHAR   #PARSE #PARSEINT #STRINGTOINT
	//        #UMWANDELN #KONVERTIEREN #TOSTRING #VALUEOF
	// =================================================================================
	//  VON STRING NACH …
	//   int     Integer.parseInt("42")            -> 42
	//           Integer.parseInt(tf.getText().trim())   (Textfeld: trim() gegen Leerzeichen!)
	//           Integer.valueOf("42")             -> Integer-Objekt (wird automatisch zu int)
	//           Integer.parseInt("ff", 16)        -> 255  (Hex)   ("1010", 2) -> 10 (Binär)
	//   double  Double.parseDouble("4.5")         -> 4.5  (PUNKT, nicht Komma!)
	//   long    Long.parseLong("9999999999")
	//   boolean Boolean.parseBoolean("true")      -> true (alles andere -> false, KEINE Exception)
	//   char    "Hallo".charAt(0)                 -> 'H'
	//
	//  NACH STRING
	//   "" + 42                 Integer.toString(42)     String.valueOf(42)
	//   String.format("%.2f", 3.14159)  -> "3.14"        String.format("%03d", 7) -> "007"
	//   String.valueOf('c')  oder  "" + 'c'
	//
	//  ZAHLEN UNTEREINANDER
	//   int -> double     double d = 42;                     (automatisch)
	//   double -> int     int i = (int) 4.9;   -> 4          (abschneiden!)
	//                     int r = (int) Math.round(4.5); -> 5 (runden)
	//   double-String -> int:  (int) Double.parseDouble("4.7")  -> 4
	//                     Integer.parseInt("4.7") -> NumberFormatException!
	//
	//  CHAR <-> INT
	//   '7' - '0'          -> 7     Ziffer-Zeichen in Zahlenwert
	//   (int) '7'          -> 55    ZEICHENCODE (Unicode), NICHT die Zahl 7 !
	//   (char) ('0' + 7)   -> '7'   Zahl 0..9 in Ziffer-Zeichen
	//   (char) ('A' + 2)   -> 'C'   Buchstaben rechnen
	//   Character.getNumericValue('7') -> 7
	//
	//  AUS GUI-KOMPONENTEN
	//   JTextField:  Integer.parseInt(tf.getText().trim())
	//   JComboBox:   Integer.parseInt((String) cb.getSelectedItem())   (Cast nötig: Object!)
	//                oder  cb.getSelectedIndex() + 1   wenn Einträge "1","2","3"
	//   JLabel/JButton:  Integer.parseInt(label.getText().replace("Points: ", ""))
	//   Zurück ins GUI:  tf.setText("" + zahl);   (setText(zahl) -> Compilerfehler, braucht String)
	//
	//  FEHLER: NumberFormatException bei "" / " 42" (ohne trim) / "4.5" / "4,5" / "abc" / null
	//          -> try/catch (siehe leseInt) oder vorher K15_Strings.nurZiffern(s) prüfen.
	//  FALLE:  "5" + 3 = "53" (String!),   Integer.parseInt("5") + 3 = 8
	// =================================================================================
	static class K16_Umwandlungen {

		/** String -> int, robust: trim, Fehler -> Standardwert. Für Textfelder. */
		static int leseInt(String text, int standard) {
			if (text == null) {
				return standard;
			}
			try {
				return Integer.parseInt(text.trim());
			} catch (NumberFormatException e) {
				return standard;
			}
		}

		/** Direkt aus einem Textfeld */
		static int leseInt(JTextField tf, int standard) {
			return leseInt(tf.getText(), standard);
		}

		/** String -> double, akzeptiert auch Komma ("4,5") */
		static double leseDouble(String text, double standard) {
			try {
				return Double.parseDouble(text.trim().replace(',', '.'));
			} catch (NumberFormatException | NullPointerException e) {
				return standard;
			}
		}

		/** Eingabe mit Grenzen: ausserhalb -> begrenzen (z.B. Level 1..3) */
		static int leseIntBegrenzt(JTextField tf, int min, int max) {
			int wert = leseInt(tf, min);
			return K01_Rechnen.begrenzen(wert, min, max);
		}

		/** Zahl aus gemischtem Text holen: "Points: 42" -> 42,  "abc12x3" -> 123 */
		static int nurZiffernAlsInt(String text) {
			String ziffern = "";
			for (char c : text.toCharArray()) {
				if (Character.isDigit(c)) {
					ziffern += c;
				}
			}
			return ziffern.isEmpty() ? 0 : Integer.parseInt(ziffern);
		}

		/** "3;7;12" -> int[] {3, 7, 12} */
		static int[] textZuIntArray(String text, String trenner) {
			String[] teile = text.split(trenner);
			int[] zahlen = new int[teile.length];
			for (int i = 0; i < teile.length; i++) {
				zahlen[i] = Integer.parseInt(teile[i].trim());
			}
			return zahlen;
		}

		/** Zahl selbst zerlegen ohne parseInt: "472" -> 472  (Horner: wert*10 + ziffer) */
		static int eigenesParseInt(String s) {
			int wert = 0;
			for (int i = 0; i < s.length(); i++) {
				wert = wert * 10 + (s.charAt(i) - '0');
			}
			return wert;
		}

		private static int fehler = 0;

		private static void pruefe(String was, Object ist, Object soll) {
			boolean ok = String.valueOf(ist).equals(String.valueOf(soll));
			if (!ok) {
				fehler++;
			}
			System.out.println((ok ? "OK   " : "FAIL ") + was + " = " + ist + (ok ? "" : "  (soll " + soll + ")"));
		}

		private static String wirftFehler(String s) {
			try {
				Integer.parseInt(s);
				return "kein Fehler";
			} catch (NumberFormatException e) {
				return "NumberFormatException";
			}
		}

		static void selbsttest() {
			System.out.println("===== [K16] Umwandlungen Selbsttest =====");
			pruefe("Integer.parseInt(\"42\")", Integer.parseInt("42"), 42);
			pruefe("Integer.parseInt(\" 42\")", wirftFehler(" 42"), "NumberFormatException");
			pruefe("Integer.parseInt(\"4.5\")", wirftFehler("4.5"), "NumberFormatException");
			pruefe("Integer.parseInt(\"\")", wirftFehler(""), "NumberFormatException");
			pruefe("Integer.parseInt(\"-17\")", Integer.parseInt("-17"), -17);
			pruefe("Integer.parseInt(\"ff\", 16)", Integer.parseInt("ff", 16), 255);
			pruefe("Integer.parseInt(\"1010\", 2)", Integer.parseInt("1010", 2), 10);
			pruefe("Double.parseDouble(\"4.5\")", Double.parseDouble("4.5"), 4.5);
			pruefe("(int) Double.parseDouble(\"4.7\")", (int) Double.parseDouble("4.7"), 4);
			pruefe("Boolean.parseBoolean(\"ja\")", Boolean.parseBoolean("ja"), false);
			pruefe("leseInt(\" 42 \", 0)", leseInt(" 42 ", 0), 42);
			pruefe("leseInt(\"abc\", -1)", leseInt("abc", -1), -1);
			pruefe("leseDouble(\"4,5\", 0)", leseDouble("4,5", 0), 4.5);
			pruefe("nurZiffernAlsInt(\"Points: 42\")", nurZiffernAlsInt("Points: 42"), 42);
			pruefe("textZuIntArray(\"3; 7;12\")", Arrays.toString(textZuIntArray("3; 7;12", ";")), "[3, 7, 12]");
			pruefe("eigenesParseInt(\"472\")", eigenesParseInt("472"), 472);
			pruefe("'7' - '0'", '7' - '0', 7);
			pruefe("(int) '7'", (int) '7', 55);
			pruefe("(char) ('0' + 7)", (char) ('0' + 7), '7');
			pruefe("\"5\" + 3", "5" + 3, "53");
			pruefe("Integer.parseInt(\"5\") + 3", Integer.parseInt("5") + 3, 8);
			pruefe("String.format(\"%03d\", 7)", String.format("%03d", 7), "007");
			JComboBox<String> cb = new JComboBox<String>(new String[] { "1", "2", "3" });
			cb.setSelectedIndex(2);
			pruefe("Integer.parseInt((String) cb.getSelectedItem())", Integer.parseInt((String) cb.getSelectedItem()), 3);
			System.out.println(fehler == 0 ? "Alle Umwandlungs-Tests OK" : fehler + " Umwandlungs-Tests FEHLGESCHLAGEN");
		}
	}

	/** Verhindert "unused"-Warnungen in den Beispiel-Methoden. */
	static void unbenutzt(Object... o) {
	}
}

// =====================================================================================
// SimpleTimer (Kopie aus dem Kurs, damit diese Datei allein kompiliert)  #SIMPLETIMER
// =====================================================================================
interface SimpleTimerListener {
	public void timerAction();
}

class SimpleTimer extends Thread {
	private volatile int periode;
	private volatile boolean keepRunning = true;
	private Vector<SimpleTimerListener> listenerVector = new Vector<SimpleTimerListener>();

	public SimpleTimer(int periode) {
		this.periode = periode;
	}

	public SimpleTimer(int periode, SimpleTimerListener listener) {
		this.periode = periode;
		addTimerListener(listener);
	}

	public void addTimerListener(SimpleTimerListener listener) {
		listenerVector.add(listener);
	}

	public void removeTimerListener(SimpleTimerListener listener) {
		listenerVector.remove(listener);
	}

	public void setPeriode(int periode) {
		this.periode = periode;
	}

	public int getPeriode() {
		return periode;
	}

	public void run() {
		while (keepRunning) {
			try {
				Thread.sleep(periode);
			} catch (InterruptedException e) {
				System.err.println("sleep exception");
			}
			for (int i = 0; i < listenerVector.size(); i++) {
				listenerVector.elementAt(i).timerAction();
			}
		}
	}

	public void stopTimer() {
		keepRunning = false;
	}
}

// =====================================================================================
// [K99] DEMO: Ball folgt verschiedenen Kurven   #DEMO
//   Auswahl in der ComboBox, Start/Stop-Button. Die rote Spur zeigt die Bahn.
//   Jede Kurve ist ein "case" in berechnePosition() -> zum Abschreiben gedacht.
// =====================================================================================
class KurvenDemoPanel extends JPanel implements SimpleTimerListener, ActionListener, ItemListener {
	private static final long serialVersionUID = 1L;

	private static final String[] KURVEN = { "Gerade", "Parabel ∩ (Wurfbahn)", "Parabel ∪ (Tal)",
			"Parabel durch 3 Punkte", "e-Funktion steigend", "e-Funktion fallend", "Sättigung (RC laden)",
			"Sinus", "Gedämpfte Schwingung", "Kreis", "Spirale", "Lissajous", "Wurf (Physik, v+=g)",
			"Abprallen in Box", "Zum Ziel (Mausklick)", "Pong (OOP)" };

	private JComboBox<String> cbKurve = new JComboBox<String>(KURVEN);
	private JButton btStartStop = new JButton("Stop");
	private JLabel lbFormel = new JLabel();
	private SimpleTimer timer;
	private boolean stop = false;

	// Zustand (double!)
	private double t = 0;
	private double x, y, vx, vy;
	private double zielX = 450, zielY = 300;
	private double[] abc;   // für "Parabel durch 3 Punkte"

	// Spur
	private int[] spurX = new int[3000];
	private int[] spurY = new int[3000];
	private int spurAnzahl = 0;

	// Pong
	private Kniffligkeiten.K10_OOP.Ball ball;
	private Kniffligkeiten.K10_OOP.Schlaeger schlaeger;

	private static final RenderingHints GLATT = new RenderingHints(RenderingHints.KEY_ANTIALIASING,
			RenderingHints.VALUE_ANTIALIAS_ON);

	public KurvenDemoPanel() {
		setLayout(null);
		setBackground(Color.WHITE);
		add(cbKurve).setBounds(10, 10, 220, 25);
		add(btStartStop).setBounds(240, 10, 90, 25);
		add(lbFormel).setBounds(340, 10, 405, 25);
		lbFormel.setFont(new Font("Monospaced", Font.BOLD, 11));
		JButton btMausTastatur = new JButton("Maus & Tastatur");
		add(btMausTastatur).setBounds(750, 10, 140, 25);
		btMausTastatur.addActionListener(e -> Kniffligkeiten.K11b_MausTastatur.zeigen());

		cbKurve.addItemListener(this);
		btStartStop.addActionListener(this);

		addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				zielX = e.getX();
				zielY = e.getY();
			}
		});
		addMouseMotionListener(new MouseAdapter() {
			@Override
			public void mouseMoved(MouseEvent e) {
				if (schlaeger != null) {
					schlaeger.y = e.getY();     // Schläger folgt der Maus
				}
			}
		});

		reset();
		timer = new SimpleTimer(15, this);
		timer.start();
	}

	/** Startwerte je nach Kurve */
	private void reset() {
		t = 0;
		spurAnzahl = 0;
		int k = cbKurve.getSelectedIndex();
		if (k == 12) {             // Wurf: Startgeschwindigkeit aus Winkel
			x = 60;
			y = 550;
			vx = 12 * Math.cos(Math.toRadians(60));
			vy = -12 * Math.sin(Math.toRadians(60));
		} else if (k == 13) {      // Box
			x = 200;
			y = 200;
			vx = 4.3;
			vy = 2.7;
		} else if (k == 14) {
			x = 100;
			y = 500;
		} else if (k == 15) {
			Rectangle feld = new Rectangle(10, 50, 880, 540);
			ball = new Kniffligkeiten.K10_OOP.Ball(feld);
			schlaeger = new Kniffligkeiten.K10_OOP.Schlaeger(850, 300);
		}
		if (k != 15) {
			ball = null;
			schlaeger = null;
		}
		// Parabel durch (100,500), (450,120), (800,500)
		abc = Kniffligkeiten.K05_Kurven.parabelDurch3Punkte(100, 500, 450, 120, 800, 500);
		berechnePosition();
	}

	/** HIER steht die Mathematik jeder Kurve. Pixel-Koordinaten, y nach unten. */
	private void berechnePosition() {
		int k = cbKurve.getSelectedIndex();
		double mx = 450, my = 320;   // Mittelpunkt
		switch (k) {
		case 0: // Gerade: steigt mit Steigung 0.5
			x = 50 + 3 * t;
			y = Kniffligkeiten.K05_Kurven.gerade(x, 50, 550, 0.5);
			lbFormel.setText("y = 550 - 0.5·(x - 50)");
			break;
		case 1: // Parabel Scheitel oben bei (450, 80)
			x = 50 + 3 * t;
			y = Kniffligkeiten.K05_Kurven.parabel(x, 450, 80, 0.003);
			lbFormel.setText("y = 80 + 0.003·(x - 450)²");
			break;
		case 2: // Parabel Scheitel unten bei (450, 550)
			x = 50 + 3 * t;
			y = Kniffligkeiten.K05_Kurven.parabel(x, 450, 550, -0.003);
			lbFormel.setText("y = 550 - 0.003·(x - 450)²");
			break;
		case 3:
			x = 100 + 3 * t;
			y = Kniffligkeiten.K05_Kurven.parabelABC(x, abc);
			lbFormel.setText(String.format("y = %.5f x² + %.3f x + %.1f", abc[0], abc[1], abc[2]));
			break;
		case 4: // e^x: wird immer steiler
			x = 50 + 2 * t;
			y = Kniffligkeiten.K05_Kurven.eWachstum(x, 50, 560, 5, 0.0085);
			lbFormel.setText("y = 560 - 5·e^(0.0085·(x - 50))");
			break;
		case 5: // e^-x: fällt auf Boden 560
			x = 50 + 3 * t;
			y = Kniffligkeiten.K05_Kurven.eAbfall(x, 50, 560, 480, 0.008);
			lbFormel.setText("y = 560 - 480·e^(-0.008·(x - 50))");
			break;
		case 6: // 1 - e^-x
			x = 50 + 3 * t;
			y = Kniffligkeiten.K05_Kurven.eSaettigung(x, 50, 560, 480, 120);
			lbFormel.setText("y = 560 - 480·(1 - e^(-(x - 50)/120))");
			break;
		case 7: // Sinus
			x = 50 + 3 * t;
			y = Kniffligkeiten.K05_Kurven.sinus(x - 50, my, 150, 1.0 / 300, 0);
			lbFormel.setText("y = 320 - 150·sin(2π·(x - 50)/300)");
			break;
		case 8:
			x = 50 + 3 * t;
			y = Kniffligkeiten.K05_Kurven.gedaempft(t, my, 220, 0.012, 0.15);
			lbFormel.setText("y = 320 - 220·e^(-0.012 t)·sin(0.15 t)");
			break;
		case 9: {
			double[] p = Kniffligkeiten.K05_Kurven.kreis(t, mx, my, 200, 0.03);
			x = p[0];
			y = p[1];
			lbFormel.setText("x = 450 + 200 cos(0.03 t),  y = 320 + 200 sin(0.03 t)");
			break;
		}
		case 10: {
			double[] p = Kniffligkeiten.K05_Kurven.spirale(t, mx, my, 5, 0.5, 0.05);
			x = p[0];
			y = p[1];
			lbFormel.setText("r = 5+0.5t; x = cx+r·cos(0.05t), y = cy+r·sin(0.05t)");
			break;
		}
		case 11: {
			double[] p = Kniffligkeiten.K05_Kurven.lissajous(t, mx, my, 300, 220, 0.03, 0.04);
			x = p[0];
			y = p[1];
			lbFormel.setText("x = cx + 300 sin(0.03t + π/2),  y = cy + 220 sin(0.04t)");
			break;
		}
		default:
			// 12–15 werden in timerAction() schrittweise bewegt (v += a, x += v)
			break;
		}
	}

	@Override
	public void timerAction() {
		if (stop) {
			return;
		}
		int k = cbKurve.getSelectedIndex();
		t += 1;
		if (k <= 11) {
			berechnePosition();
			// Neustart, wenn Kurve das Panel verlässt oder fertig ist
			if (x > getWidth() + 20 || y < -50 || y > getHeight() + 50 || t > 1200) {
				reset();
			}
		} else if (k == 12) {
			vy += 0.25;                    // Schwerkraft
			x += vx;
			y += vy;
			if (y > 560) {                 // Boden
				y = 560;
				vy = -vy * 0.75;           // Energieverlust
			}
			if (x > getWidth()) {
				reset();
			}
			lbFormel.setText("vy += g;  x += vx;  y += vy;  Boden: vy = -0.75·vy");
		} else if (k == 13) {
			double[] pos = { x, y };
			double[] v = { vx, vy };
			Kniffligkeiten.K07_Kollision.abprallenAmRand(pos, v, 15, new Rectangle(10, 50, getWidth() - 20, getHeight() - 60));
			x = pos[0] + v[0];
			y = pos[1] + v[1];
			vx = v[0];
			vy = v[1];
			lbFormel.setText("x += vx; Rand getroffen -> Position zurück, vx = -vx");
		} else if (k == 14) {
			Kniffligkeiten.K06_Bewegung b = new Kniffligkeiten.K06_Bewegung();
			b.x = x;
			b.y = y;
			b.zumZiel(zielX, zielY, 5);
			x = b.x;
			y = b.y;
			lbFormel.setText("Klick! x += v·dx/dist,  y += v·dy/dist");
		} else if (k == 15) {
			// Timer läuft in eigenem Thread: ComboBox-Wechsel kann hier ankommen, BEVOR
			// reset() den Ball erzeugt hat -> null prüfen, sonst NPE und Timer-Thread stirbt.
			if (ball == null || schlaeger == null) {
				return;
			}
			ball.update();
			schlaeger.kollisionTesten(ball);
			if (ball.x + 15 >= getWidth() - 10) {   // hinter dem Schläger -> neuer Ball
				reset();
			}
			x = ball.x;
			y = ball.y;
			lbFormel.setText("Maus bewegt Schläger. Bälle erzeugt: " + Kniffligkeiten.K10_OOP.Ball.getAnzahl());
		}

		if (spurAnzahl < spurX.length) {
			spurX[spurAnzahl] = (int) x;
			spurY[spurAnzahl] = (int) y;
			spurAnzahl++;
		}
		repaint();
		Toolkit.getDefaultToolkit().sync();
	}

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		((Graphics2D) g).setRenderingHints(GLATT);

		// Raster alle 50 px mit Beschriftung -> Pixelwerte ablesen
		g.setColor(new Color(235, 235, 235));
		for (int i = 0; i < getWidth(); i += 50) {
			g.drawLine(i, 45, i, getHeight());
		}
		for (int j = 50; j < getHeight(); j += 50) {
			g.drawLine(0, j, getWidth(), j);
		}
		g.setColor(Color.GRAY);
		for (int i = 0; i < getWidth(); i += 100) {
			g.drawString("" + i, i + 2, getHeight() - 4);
		}
		for (int j = 100; j < getHeight(); j += 100) {
			g.drawString("" + j, 2, j - 2);
		}

		// Spur
		g.setColor(Color.RED);
		((Graphics2D) g).setStroke(new BasicStroke(2));
		g.drawPolyline(spurX, spurY, spurAnzahl);

		// Objekt
		if (ball != null) {
			ball.anzeigen(g);
			schlaeger.anzeigen(g);
		} else {
			g.setColor(Color.BLUE);
			Kniffligkeiten.K04_Koordinaten.kreisMitte(g, (int) x, (int) y, 12);
		}
		if (cbKurve.getSelectedIndex() == 14) {
			g.setColor(Color.GREEN.darker());
			g.drawLine((int) zielX - 8, (int) zielY, (int) zielX + 8, (int) zielY);
			g.drawLine((int) zielX, (int) zielY - 8, (int) zielX, (int) zielY + 8);
		}
		g.setColor(Color.BLACK);
		g.drawString(String.format("t=%.0f  x=%.1f  y=%.1f", t, x, y), 10, 62);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (btStartStop.getText().equals("Stop")) {
			btStartStop.setText("Start");
			stop = true;
		} else {
			btStartStop.setText("Stop");
			stop = false;
		}
	}

	@Override
	public void itemStateChanged(ItemEvent e) {
		if (e.getStateChange() == ItemEvent.SELECTED) {
			reset();
			repaint();
		}
	}
}

class KurvenDemoFrame extends JFrame {
	private static final long serialVersionUID = 1L;
	private KurvenDemoPanel view = new KurvenDemoPanel();

	public KurvenDemoFrame() {
		setTitle("|FHNW|OOP1| Kniffligkeiten – Kurven-Demo |");
		view.setPreferredSize(new Dimension(900, 620));
		add(view);
		pack();
		setResizable(false);
		setLocationRelativeTo(null);
		setVisible(true);
	}
}
