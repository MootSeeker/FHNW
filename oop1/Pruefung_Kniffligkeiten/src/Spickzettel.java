// SPICKZETTEL OOP1  –  Ctrl+F, dann so suchen, wie du denkst: "Array initialisieren", "Bild laden",
// "Timer starten", "String zu int", "Ball abprallen", "Kollision prüfen", "Button erstellen" …
// oder ein Wort aus der Aufgabe: "toggelt", "modulo", "filtPos", "Elternklasse", "Combobox" …
// Kein Treffer? -> nur EIN Wort / Wortanfang suchen ("initialis", "Zufall", "abprall").
// Ctrl+K = nächster Treffer.  Rezeptnummer mit Klammer suchen: "[R83]" springt direkt hin.
class Spickzettel {
}

/*
=====================================================================================
 REGISTER  (Wort suchen -> Rezeptnummer, dann nach z.B. "[R12]" suchen)
=====================================================================================
 Abprallen am Schläger .................. [R13]     Konsole / println ................ [R03]
 Abprallen an Wand / Rand / Grenze ...... [R12]     Konstante (static final) ......... [R03]
 Abstand zweier Objekte ................. [R20]     Konstruktor / super / this ....... [R60]
 add() / Komponente unsichtbar .......... [R40]     Kurve (Parabel, e, Sinus, Kreis) . [R19]
 alle 10 Timertics / modulo ............. [R31]     Label Text setzen (Punkte) ....... [R43]
 Array anlegen / initialisieren / füllen  [R83]
 Array von Objekten (for, sweets) ....... [R23]    Level aus ComboBox ............... [R41]
 Audio / Ton / Clip abspielen ........... [R44]     Linie / Trennlinie 1/3 ........... [R46]
 Ball verlässt Spielfeld -> neuer Ball .. [R14]     Matrix (add, multiply, Pascal) ... [R82]
 berühren / Kollision / fressen ......... [R20]     Maus folgen (gefiltert, filtPos) . [R16]
 bewegen (x += vx) ...................... [R10]     Maus: Klick, Bewegung ............ [R50]
 Bild laden / zeichnen / wechseln ....... [R44]     Mausklick trifft Objekt .......... [R21]
 Bildname mit Nummer (food_3.jpg) ....... [R44]     Methode schreiben / return ....... [R03]
 Datentypen int double boolean .......... [R03]     Pause / Start-Stop / toggeln ..... [R42]
 Dreisatz / Rezept umrechnen ............ [R03]     Polygon / Siebensegment / switch . [R48]
 Elternklasse aufrufen (super) .......... [R60]     Pseudocode-Sätze -> Java ......... [R01]
 equals / String vergleichen ............ [R70]     Referenzpunkt (Mitte, unten ...) . [R47]
 Fehlermeldungen / import ............... [R90]     Runden / int-Division / Cast ..... [R80]
 for / if / while / switch .............. [R03]     Schwerkraft / Wurf / springen .... [R18]
 Formeln / Math ......................... [R81]     Setter / Getter (setStop) ........ [R03]
 Fourier / Signal / Plot ................ [R84]     sign() / ±1 / Richtung zufällig .. [R15]
 Frame-Grundgerüst ...................... [R45]     static (Klassenattribut) ......... [R62]
 Gerade aus Grafik (2 Punkte) ........... [R81]     String -> int (parseInt) ......... [R71]
 Geschwindigkeit / setVelocity / Level .. [R15]     Tastatur / Fokus ................. [R51]
 grösser werden (grow) .................. [R44]     Timer / timerAction .............. [R11]
 Hintergrund / Himmel / Wiese ........... [R46]     Uhrzeit (Stunde, Minute) ......... [R32]
 import (rot unterstrichen) ............. [R90]     verschachtelte Schleife .......... [R47]
 Klassendiagramm lesen (+ - # static) ... [R02]     Wahrscheinlichkeit 20% ........... [R30]
 Komponenten platzieren (setBounds) ..... [R40]     Wald / viele Bäume / drawTree .... [R47]
                                                    Widerstand zeichnen / Ausrichtung  [R47]
                                                    Wrap-around / hin und her ........ [R17]
                                                    Zeichenmethode (eigene) .......... [R47]
                                                    Zeichnen (Farbe, Rechteck, Text) . [R46]
                                                    Ziehen mit der Maus .............. [R52]
                                                    Zufallszahl von .. bis / Bereich . [R30]

 WELCHE ÜBUNG -> WELCHE REZEPTE
 Kuchenrechner R03 R80 | Landscape R46 R44 R11 R17 | Forest R47 R30 | RNetzwerk R40 R47 R43 R81 R03
 Shooter R40 R41 R11 R30 R21 R43 | BMI R43 R81 R80 R44 R70 | Personen R44 R50 R40
 Array R82 R42 | Fourier R84 R40 R41 R71 | Uhr R48 R32 R60 R11 | Pong R12 R13 R14 R51 R42 R60
 Monster (P2) R01 R02 R15 R16 R20 R23 R40 R41 R42 R44
 HerosAndDevils (P2 HS23) R01 R02 R20 R23 R11 R31 R40 R41 R42 R43 R44 R50 R60 R80 R83
*/

/*
=====================================================================================
 [R01] PSEUDOCODE-SÄTZE -> JAVA        Suchwörter: Pseudocode, Beilage, bedeutet, übersetzen
 Phrasen: Pseudocode übersetzen | Pseudocode umsetzen | Satz verstehen | was bedeutet
=====================================================================================
 "setzt Attribute (der Klasse)"            this.x = x;  this.y = y;  …
 "setzt Attribute der Elternklasse"        super(x, y, image);            (erste Zeile im Konstruktor!)
 "Konstruktor der Superklasse aufrufen"    super(x, y, bild);
 "ruft Methode der Elternklasse auf"       super.show(g);                 (gleicher Methodenname)
 "erzeugt smiley mit x=100, y=400, image = "smiley.png""
                                           smiley = new Avatar(100, 400, "smiley.png");
 "registriert Listener gemäss Klassendiagramm"
                                           addMouseMotionListener(this);  btStartStop.addActionListener(this);
 "startet timer"                           timer.start();
 "Neuzeichnen auslösen"                    repaint();
 "Falls nicht pause"                       if (!pause) { … }
 "timerCounter incrementieren"             timerCounter++;
 "points um 5 erniedrigen"                 points -= 5;
 "toggelt Attribut pause von playPanel"    playPanel.pause = !playPanel.pause;
 "Flag auf wahr setzen / zurücksetzen (unwahr)"   levelChanged = true;  /  levelChanged = false;
 "Methode mit true verlassen"              return true;
 "über alle sweets iterieren (for…)"       for (int i = 0; i < sweets.length; i++) { … sweets[i] … }
 "generiert für jedes Element von sweets mittels generateSprite() ein Sweet"
                                           for (int i = 0; i < sweets.length; i++) { sweets[i] = generateSprite(); }
 "zeigt alle sweets mit entsprechender Methode"
                                           for (int i = 0; i < sweets.length; i++) { sweets[i].show(g); }
 "smiley und monster mit passender Methode updaten"   smiley.update();  monster.update();
 "lokale int Variable xpos mit zufälliger Zahl zwischen 50 und 850"
                                           int xpos = 50 + (int) (Math.random() * (850 - 50 + 1));
 "gibt Sprite Objekt an Stelle xpos, ypos zurück"
                                           return new Sprite(xpos, ypos, "sweet0.png");
 "Falls timerCounter modulo 10 null entspricht"   if (timerCounter % 10 == 0) { … }
 "Falls Zufallszahl [0 1) kleiner 0.2"     if (Math.random() < 0.2) { … }
 "… und es sich um ein Tasty handelt (Attribut isTasty)"   && sweets[i].isTasty
 "statisches Attribut points von Klasse Sprite ins jlPoints schreiben"
                                           jlPoints.setText("Points : " + Sprite.points);
 "setzt statisches Attribut level der Klasse Avatar mit dem Item der Combobox cbLevel"
                                           Avatar.level = Integer.parseInt((String) cbLevel.getSelectedItem());
 "setzt xSetValue und ySetValue mit den Mauskoordinaten"
                                           xSetValue = e.getX();  ySetValue = e.getY();
 "Bild des sweets auf poison.png setzen"   sweets[i].setImage("poison.png");
 "Falls sich hinter dem avatar ein SMILEY verbirgt"   avatar.species.equals(SMILEY)
 "Spiel beenden (pause wahr setzen)"       pause = true;
 "Nachricht auf der Konsole"               System.out.println("Leider verloren!");
 "gibt Zufallszahl zwischen von und bis zurück"
                                           return von + (int) ((bis - von + 1) * Math.random());
 "begrenzt Wert auf 0 bis 5"               if (index > 5) { index = 5; }  if (index < 0) { index = 0; }
 "hoehe und breite aus bild auslesen"      hoehe = bild.getHeight(null);  breite = bild.getWidth(null);
 "mit Bildmittelpunkt als Referenz zeichnen"
                                           g.drawImage(bild, x - breite / 2, y - hoehe / 2, null);
 "Setzt außer Kraft: show in Klasse Sprite"   = Methode wird überschrieben -> @Override davor
 "Angegeben von: actionPerformed in Schnittstelle ActionListener"
                                           = Klasse muss "implements ActionListener" haben
*/

/*
=====================================================================================
 [R02] KLASSENDIAGRAMM (UML) -> JAVA   Suchwörter: UML, Diagramm, plus, minus, Raute, unterstrichen
 Phrasen: Klassendiagramm umsetzen | UML lesen | UML umsetzen | Attribut anlegen | Klasse erstellen | Klasse anlegen
=====================================================================================
 +  public        -  private        #  protected        unterstrichen = static
 GROSS geschrieben + "= Wert" = Konstante:  + WIDTH : int = 900   ->  public static final int WIDTH = 900;

 # x : int                         protected int x;
 + isTasty : boolean = true        public boolean isTasty = true;
 + points : int   (unterstrichen)  public static int points;
 - items : String[] = {"1","2","3"}   private String[] items = { "1", "2", "3" };
 - sign() : int                    private int sign() { … }
 + mampf(avatar : Avatar) : boolean   public boolean mampf(Avatar avatar) { … }
 + PlayPanel(jlPoints : JLabel)    public PlayPanel(JLabel jlPoints) { … }    (Konstruktor: kein Rückgabetyp)

 Pfeil mit leerem Dreieck  Avatar ──▷ Sprite      class Avatar extends Sprite
 Kreis ("Lollipop") SimpleTimerListener           class PlayPanel extends JPanel implements SimpleTimerListener
 Pfeil "- smiley" zu Avatar                       private Avatar smiley;
 Pfeil "+ sweets [10]" zu Sprite                  public Sprite[] sweets = new Sprite[10];
*/

/*
=====================================================================================
 [R03] GRUNDLAGEN: VARIABLE, KONSTANTE, KONSOLE, IF, FOR, METHODE
                                       Suchwörter: Variable, Konstante, Datentyp, println, Konsole,
                                       if, for, while, switch, Methode, return, Parameter, Setter, Getter
 Phrasen: Variable deklarieren | Variable anlegen | Konstante definieren | Konstante anlegen | Text ausgeben | auf Konsole ausgeben | Methode erstellen | Methode schreiben | Methode aufrufen | Wert zurückgeben | Schleife | Bedingung | Setter schreiben | Getter schreiben | if else | if Abfrage | Verzweigung | for Schleife | while Schleife | und oder | Rückgabewert | Methode mit Rückgabe | switch mit String | break vergessen | Rekursion | Methode ruft sich selbst
=====================================================================================
 int anzahlPersonen = 12;              Ganzzahl                 double milch = 0.125;  Kommazahl (PUNKT!)
 boolean pause = true;                 wahr/falsch              String name = "Mozart";
 Konstante (in der Klasse, NICHT in einer Methode):
     private static final double REFERENZ_GEWICHT = 1000.0;      // NAME GROSS
 Ausgabe auf der Konsole:   System.out.println("Kuchengewicht: " + kuchenGewicht + " g");
 Dreisatz (Zutat pro kg -> für kuchenGewicht g):
     double butter = 250 * kuchenGewicht / REFERENZ_GEWICHT;
     int eier = (int) (4 * kuchenGewicht / REFERENZ_GEWICHT);   // (int) rundet AB
 Achtung: 250 / 1000 = 0 (int/int)!  -> mit double-Konstante oder 1000.0 rechnen.

 if (x > 10) { … } else if (x > 5) { … } else { … }
 Vergleiche:  ==  !=  <  <=  >  >=      und: &&    oder: ||    nicht: !
 for (int i = 0; i < 10; i++) { … }    // 10 Durchläufe, i = 0..9
 while (zahl > 0) { … }
 switch (auswahl) {
 case 0:  … ; break;
 case 1:  … ; break;
 default: … ;
 }
 switch geht auch mit String:  switch (name) { case "Laplace": … ; break; case "Fourier": … ; break; }
 FALLE: break vergessen -> läuft in den NÄCHSTEN case weiter.
        return im case -> verlässt die GANZE Methode, nicht nur den switch.
 Methode ruft sich selbst auf (Rekursion, Demo Methoden) - IMMER zuerst die Abbruchbedingung:
     public void decrement(int n) {
         if (n < -10) { return; }        // Abbruch, sonst StackOverflowError
         System.out.println(n);
         decrement(n - 1);
     }

 Eigene Methode schreiben (Parameter rein, Ergebnis mit return raus):
     private double calcU2(double r0, double r1, double r2, double r3, double r4, double u) {
         double rParallel = (r3 * r4) / (r3 + r4);
         return u / (r0 + r1 + r2 + rParallel) * r2;
     }
     Aufruf:  double uR2 = calcU2(r0, r1, r2, r3, r4, u);
 void = gibt nichts zurück.  Rückgabetyp double -> braucht return.  Array zurück: private double[] berechne(…)
 Setter / Getter:
     public void setStop(boolean stop) { this.stop = stop; }     // "Attribut setzen"
     public int getX() { return x; }
*/

/*
=====================================================================================
 [R10] OBJEKT BEWEGEN (update)        Suchwörter: bewegen, update, Geschwindigkeit, vx, vy, Position
 Phrasen: Objekt bewegen | Position ändern | Figur bewegen | Ball bewegen | bewegen lassen
=====================================================================================
 public void update() {
     x += vx;            // vx, vy = Pixel pro Timer-Tick
     y += vy;            // y wächst NACH UNTEN: nach oben = vy negativ
 }
 FALLE: x ist int, vx = 0.5 -> x += 0.5 bewegt NIE (wird abgeschnitten). vx mind. 1 oder x als double.
*/

/*
=====================================================================================
 [R11] TIMER / timerAction             Suchwörter: Timer, timerAction, Animation, Takt, repaint, SimpleTimer
 Phrasen: Timer starten | Timer erstellen | Timer neu starten | neu zeichnen | Animation starten | Animation programmieren | Timer stoppen | Timer anhalten | Intervall ändern | Periode ändern | Sekunden zählen | Countdown | Stoppuhr
=====================================================================================
 class PlayPanel extends JPanel implements SimpleTimerListener {
     private SimpleTimer timer = new SimpleTimer(80, this);   // alle 80 ms
     public boolean pause = true;
     private int timerCounter;

     public PlayPanel() {
         …  zuerst alle Objekte erzeugen  …
         timer.start();                  // start(), NICHT run()
     }

     @Override
     public void timerAction() {         // 1. Zustand ändern
         if (!pause) {
             timerCounter++;
             ball.update();
             repaint();                  // 2. neu zeichnen lassen
         }
     }

     public void paintComponent(Graphics g) {
         super.paintComponent(g);        // 3. NUR zeichnen, nichts berechnen
         ball.anzeigen(g);
     }
 }
 Anonym (Landscape/Lokomotive):
     timer = new SimpleTimer(10, new SimpleTimerListener() {
         public void timerAction() { x++; repaint(); }
     });
     timer.start();
 Neu starten mit anderer Periode:
     if (timer != null) { timer.removeTimerListener(this); }
     timer = new SimpleTimer(time, this);
     timer.start();
 Einfacher: Periode ändern ohne neuen Timer:   timer.setPeriode(500);
 Timer stoppen (endgültig, start() geht danach nicht mehr):   timer.stopTimer();
     -> zum Anhalten/Weiterlaufen lieber  pause = true / false  [R42]
 Sekunden zählen (Periode 80 ms):   double sekunden = timerCounter * 80 / 1000.0;
 Countdown 60 s:   int rest = 60 - (int) sekunden;   if (rest <= 0) { pause = true; }
 FALLEN: - Keine Schleife in paintComponent zum Animieren (Lok springt sofort ans Ziel).
         - new SimpleTimer(80) OHNE this -> läuft, aber timerAction wird NIE aufgerufen: new SimpleTimer(80, this)
         - Exception in timerAction (z.B. NullPointer) beendet den Timer still -> alles steht.
         - start() zweimal auf demselben Timer -> IllegalThreadStateException.
*/

/*
=====================================================================================
 [R12] ABPRALLEN AN DER WAND           Suchwörter: Wand, Rand, Grenze, Spielfeldgrenze, abprallen,
                                       umkehren, reflektieren, verlässt, oben, unten, links, rechts
 Phrasen: Ball abprallen | an Wand abprallen | Richtung umkehren | Rand prüfen | Spielfeld begrenzen | Ball bleibt im Feld | Ball am Rand
=====================================================================================
 Variante A: Pong U11 – Spielfeld als Rectangle rect, x/y = MITTE des Balls
     Rectangle hat: rect.x  rect.y  rect.width  rect.height     (import java.awt.Rectangle;)
     Im Ball-Konstruktor:  super(x, y, vx, vy, bild);  setRechteck(new Rectangle(5, 5, 980, 590));
     public void setRechteck(Rectangle rect) { this.rect = rect; }
     public void update() {
         super.update();                                 // "update der Super Klasse aufrufen"
         … die if-Blöcke unten …
     }
     if (x < rect.x + breite / 2) {                    // links raus
         vx *= -1;                                       // Richtung umkehren
         x = rect.x + breite / 2;                        // AUF den Rand zurücksetzen
     }
     if (x > rect.x + rect.width - breite / 2) {         // rechts raus
         vx *= -1;
         x = rect.x + rect.width - breite / 2;
     }
     if (y < rect.y + hoehe / 2) {                       // oben raus
         vy *= -1;
         y = rect.y + hoehe / 2;
     }
     if (y > rect.y + rect.height - hoehe / 2) {         // unten raus
         vy *= -1;
         y = rect.y + rect.height - hoehe / 2;
     }

 Variante B: Monster P2 – Panelgrösse als Konstanten, size = Durchmesser, x/y = MITTE
     if (x < size / 2)                       { vx *= -1;  x = size / 2; }
     if (x > PlayPanel.WIDTH - size / 2)     { vx *= -1;  x = PlayPanel.WIDTH - size / 2; }
     if (y < size / 2)                       { vy *= -1;  y = size / 2; }
     if (y > PlayPanel.HEIGHT - size / 2)    { vy *= -1;  y = PlayPanel.HEIGHT - size / 2; }

 Variante C: Referenz OBEN LINKS (fillOval(x, y, d, d)), Panelgrösse getWidth()/getHeight()
     if (x < 0 || x > getWidth() - d)  { vx = -vx; }
     if (y < 0 || y > getHeight() - d) { vy = -vy; }

 vx *= -1;  ist dasselbe wie  vx = -vx;
 FALLE: ohne Zurücksetzen auf den Rand "klebt" der Ball und zittert (dreht jedes Tick um).
*/

/*
=====================================================================================
 [R13] ABPRALLEN AM SCHLÄGER           Suchwörter: Schläger, Paddle, Kollision, kollisionTesten,
                                       zurückspielen, berührt, trifft, Pong
 Phrasen: Kollision prüfen | Schläger trifft Ball | Ball zurückschicken | Ball zurückspielen | Ball trifft Schläger | Schläger Kollision
=====================================================================================
 In Klasse Schlaeger (U11). x/y = MITTE von Schläger und Ball:
 public boolean kollisionTesten(BewegtesObjekt bewegtesObjekt) {
     if (Math.abs(x - bewegtesObjekt.x) < (breite + bewegtesObjekt.breite) / 2
             && Math.abs(y - bewegtesObjekt.y) < (hoehe + bewegtesObjekt.hoehe) / 2) {
         bewegtesObjekt.vx *= -1;                                       // zurückschicken
         bewegtesObjekt.x = x - (breite + bewegtesObjekt.breite) / 2;   // VOR den Schläger setzen
         return true;
     }
     return false;
 }
 Schläger LINKS (Ball kommt von rechts):  bewegtesObjekt.x = x + (breite + bewegtesObjekt.breite) / 2;
 Aufruf im Timer:   ball.update();  schlaeger.kollisionTesten(ball);  repaint();
 Idee: zwei Rechtecke überlappen, wenn der Mittelpunkt-Abstand in x UND y kleiner ist als
       die halben Breiten bzw. halben Höhen zusammen.
*/

/*
=====================================================================================
 [R14] BALL VERLÄSST SPIELFELD -> NEUER BALL   Suchwörter: Tor, verloren, ausserhalb, neuer Ball, reset
 Phrasen: neuen Ball erzeugen | Ball neu starten | Ball ist raus | Spielende | Game Over | Spiel zurücksetzen | Punkt verloren | Leben verlieren
=====================================================================================
 if (ball.x > ball.rect.x + ball.rect.width - ball.breite / 2) {    // rechts hinter dem Schläger
     ball = new Ball(150, 350, zufall(-10, -5), zufall(-5, -1),
                     Utility.loadResourceImage("ball.png", 50, 50));
 }
 Leben / Spielende:
     leben--;
     if (leben <= 0) { pause = true; jlPoints.setText("Game Over"); }
 Spiel zurücksetzen: alle Startwerte wie im Konstruktor neu setzen (Punkte = 0, leben = 3,
     ball = new Ball(…)), dann repaint();
*/

/*
=====================================================================================
 [R15] GESCHWINDIGKEIT / RICHTUNG ZUFÄLLIG / LEVEL   Suchwörter: sign, setVelocity, ±, plus minus,
                                       50%, Richtung, Level, schneller
 Phrasen: Geschwindigkeit setzen | zufällige Richtung | schneller machen | Ball schneller | Tempo erhöhen | Level erhöhen
=====================================================================================
 // gibt mit 50% Wahrscheinlichkeit 1 bzw. -1 zurück
 private int sign() {
     if (Math.random() < 0.5) {
         return 1;
     }
     return -1;
     // kurz:  return (Math.random() < 0.5) ? 1 : -1;
 }

 // vx und vy mit sign() auf ±(8 * level) setzen
 public void setVelocity() {
     vx = sign() * 8 * level;
     vy = sign() * 8 * level;
 }

 Level geändert -> im Timer neu setzen (Flag-Muster P2):
     if (levelChanged) {
         monster.setVelocity();
         levelChanged = false;           // Flag zurücksetzen
     }
 Zufällige Geschwindigkeit in Bereich (Pong):  vx = zufall(-10, -5);   (siehe [R30])
*/

/*
=====================================================================================
 [R16] MAUS FOLGEN / GEFILTERT (filtPos)   Suchwörter: filtPos, filtern, Filter, verzögert, alpha,
                                       setValue, folgt der Maus, mouseMoved, träge, weich
 Phrasen: Maus folgen | Position filtern | Objekt folgt Maus | Schläger mit Maus | Schläger bewegen mit Maus
=====================================================================================
 Formel Aufgabenblatt:   actValue = alpha * actValue + (1 - alpha) * SetValue

 public void filtPos(int xSetValue, int ySetValue, double alpha) {
     x = (int) Math.round(alpha * x + (1 - alpha) * xSetValue);   // runden, nicht nur casten
     y = (int) Math.round(alpha * y + (1 - alpha) * ySetValue);
 }
 alpha = 0.8 -> 80% alte Position, 20% Richtung Maus -> folgt träge.  alpha = 0 -> springt sofort.

 Im PlayPanel:
 @Override
 public void mouseMoved(MouseEvent e) {          // nur Ziel merken, NICHT bewegen
     xSetValue = e.getX();
     ySetValue = e.getY();
 }
 in timerAction:   smiley.filtPos(xSetValue, ySetValue, 0.8);
 Registrieren im Konstruktor:   addMouseMotionListener(this);
 FALLE: nur (int) ( … ) schneidet ab: 1 - 0.8 ist in Java 0.19999999999999996
        -> 0.8*100 + 0.2*600 ergibt 199.99999… -> (int) = 199 statt 200, und der Smiley
        bleibt ein paar Pixel vor der Maus stehen. Mit Math.round passiert das nicht.
*/

/*
=====================================================================================
 [R17] WRAP-AROUND / HIN UND HER      Suchwörter: Wolke, rechts raus links rein, wiederholen, pendeln
 Phrasen: wieder von links | endlos bewegen | Wolke bewegen
=====================================================================================
 Rechts raus -> links wieder rein:
     x++;
     if (x > getWidth()) { x = -bildBreite; }       // oder:  x = x % getWidth();
 Hin und her zwischen zwei Grenzen:
     x += vx;
     if (x > rechts || x < links) { vx = -vx; }
 "nach oben" = y verkleinern:  y--;      "nach links" = x--;
*/

/*
=====================================================================================
 [R18] SCHWERKRAFT / WURF / SPRINGEN   Suchwörter: Schwerkraft, fallen, Wurf, springen, Gravitation,
                                       Boden, aufprallen, Parabelbahn
 Phrasen: Ball fällt | Sprung programmieren | Wurfbahn | Beschleunigung | beschleunigen | abbremsen | Reibung | Ball springt
=====================================================================================
 double x, y, vx, vy;              // double, sonst ruckelt es
 in timerAction:
     vy += 0.3;                    // Erdanziehung (nach unten = +)
     x += vx;
     y += vy;
     if (y > boden) {              // Aufprall
         y = boden;
         vy = -vy * 0.8;           // abprallen mit Verlust (0.8)
     }
 Wurf starten mit Winkel (Grad) und Tempo v0:
     vx =  v0 * Math.cos(Math.toRadians(winkel));
     vy = -v0 * Math.sin(Math.toRadians(winkel));   // MINUS = nach oben
 Springen (Taste):  if (aufBoden) { vy = -10; }
 Beschleunigen:  vx *= 1.1;   (oder vx += 0.5)        Abbremsen / Reibung:  vx *= 0.98;
*/

/*
=====================================================================================
 [R19] BEWEGUNG ENTLANG KURVE          Suchwörter: Kurve, Parabel, e-Funktion, exp, Sinus, Kreis,
                                       Spirale, Bahn, Formel, Funktion
 Phrasen: Kurve bewegen | Parabel zeichnen | Kurve zeichnen | e-Funktion | Sinus Bewegung | Kreisbahn
=====================================================================================
 Prinzip: im Timer t++ (oder x++), dann y aus Formel BERECHNEN (nicht addieren), repaint().
 Pixel: y wächst nach unten -> Mathe-y immer MIT MINUS:  py = nullLinie - wert * skala

     t++;
     x = 50 + 3 * t;                                         // x läuft gleichmässig
 Gerade:       y = 550 - 0.5 * (x - 50);                    // steigt nach oben
 Parabel ∩:    y = 80 + 0.003 * (x - 450) * (x - 450);      // Scheitel OBEN bei (450, 80) (Wurfbahn)
 Parabel ∪:    y = 550 - 0.003 * (x - 450) * (x - 450);     // Scheitel UNTEN bei (450, 550)
     Faktor a so, dass Kurve durch Punkt (x1,y1):  a = (y1 - ys) / ((x1 - xs) * (x1 - xs))
 e steigend:   y = 560 - 5 * Math.exp(0.0085 * (x - 50));
 e fallend:    y = 560 - 480 * Math.exp(-0.008 * (x - 50)); // nähert sich Boden 560
 Sättigung:    y = 560 - 480 * (1 - Math.exp(-(x - 50) / 120.0));   // Kondensator laden
 Sinus:        y = 320 - 150 * Math.sin(2 * Math.PI * (x - 50) / 300);   // Periode 300 px
 gedämpft:     y = 320 - 220 * Math.exp(-0.012 * t) * Math.sin(0.15 * t);
 Kreis:        x = 450 + 200 * Math.cos(0.03 * t);   y = 320 + 200 * Math.sin(0.03 * t);
 Spirale:      r = 5 + 0.5 * t;  x = cx + r * Math.cos(0.05 * t);  y = cy + r * Math.sin(0.05 * t);
 Neustart:     if (x > getWidth()) { t = 0; }
 Math: Math.exp(x)=e^x  Math.log(x)=ln  Math.pow(b,e)  Math.sin(RADIANT)  Math.toRadians(grad)
 Lauffähige Demo aller Kurven: Kniffligkeiten.java starten (Auswahlliste oben).
*/

/*
=====================================================================================
 [R20] ABSTAND / BERÜHREN / FRESSEN    Suchwörter: Abstand, Distanz, berühren, Kollision, fressen,
                                       mampf, Pythagoras, Wurzel, Kreise, unterschiedliche Grösse
 Phrasen: Abstand berechnen | Kollision prüfen | Berührung prüfen | Kreise berühren | Monster frisst | Objekte berühren sich | Objekt kollidiert | zwei Objekte kollidieren | Kollision von zwei Objekten | strike | Wurf trifft
=====================================================================================
 Formel:  d = Wurzel((x1 - x2)² + (y1 - y2)²)
 Berühren (Kreise, x/y = MITTE, size = Durchmesser):  d < (size1 + size2) / 2

 Methode in Sprite: this = wird gefressen,  avatar = frisst  (Koordinaten: x/y und avatar.x/avatar.y)
 public boolean mampf(Avatar avatar) {
     double d = Math.sqrt(Math.pow(avatar.x - x, 2) + Math.pow(avatar.y - y, 2));
     if (d < (size + avatar.size) / 2.0) {                     // Sprites berühren sich
         if (isTasty && avatar.species.equals(SMILEY)) {
             points++;
         } else if (avatar.species.equals(SMILEY)) {
             points -= 5;
         }
         return true;
     }
     return false;
 }
 Aufrufe:  sweets[i].mampf(smiley)   sweets[i].mampf(monster)   smiley.mampf(monster)
 (Avatar extends Sprite -> ein Avatar hat mampf() auch und kann selbst gefressen werden)
 OBJEKTE MIT width UND height (Rechtecke, x/y = MITTE) -> gleiche Formel wie Schläger [R13].
 "Falls das throwingObject mit dem obj kollidiert" (P2 HS23 HerosAndDevils):
 public boolean strike(Candidate obj) {                      // this = throwingObject
     if (Math.abs(x - obj.x) < (width + obj.width) / 2
             && Math.abs(y - obj.y) < (height + obj.height) / 2) {
         if (obj.isVisible) {
             isStrike = true;
             x = obj.x;
             y = obj.y;
             if (strikeCounter < 1) { checkForPoints(obj.devil); }   // nur 1x Punkte pro Wurf
             return true;
         }
     }
     return false;
 }
 WELCHE FORMEL?  nur size / Durchmesser -> Kreis (mampf)      width + height -> Rechteck (strike)
                 x/y = OBEN LINKS:  x < o.x + o.width && x + width > o.x
                                    && y < o.y + o.height && y + height > o.y
 FALLE: Strings mit equals, nicht ==.   (size + avatar.size) / 2 mit .0 -> keine int-Division.
*/

/*
=====================================================================================
 [R21] MAUSKLICK TRIFFT OBJEKT          Suchwörter: Treffer, Klick, getroffen, Shooter, angeklickt
 Phrasen: Mausklick prüfen | Treffer prüfen | Bild angeklickt | Objekt angeklickt | Schiessen | Ziel treffen | Ziel abschiessen
=====================================================================================
 x/y = MITTE, Grösse GROESSE:
     if (Math.abs(x - e.getX()) < GROESSE / 2 && Math.abs(y - e.getY()) < GROESSE / 2) { treffer }
 x/y = OBEN LINKS:
     if (e.getX() >= x && e.getX() <= x + breite && e.getY() >= y && e.getY() <= y + hoehe) { … }
 Kreis:
     if (Math.sqrt(Math.pow(e.getX() - x, 2) + Math.pow(e.getY() - y, 2)) < radius) { … }
 FALLE: Treffer-Referenz muss zur Zeichen-Referenz passen (drawImage zeichnet ab OBEN LINKS!).
*/

/*
=====================================================================================
 [R23] ARRAY VON OBJEKTEN               Suchwörter: Array, for, alle, iterieren, sweets, ersetzen,
                                       checkMampfStatus, generateSprite, swapSweetWithPoison
 Phrasen: Array von Objekten | Objekte in Array | Objekt ersetzen | alle Objekte zeichnen | alle Objekte durchlaufen | Gift | Süssigkeit tauschen | alle Bilder ändern
=====================================================================================
 Anlegen + füllen (Konstruktor):
     public Sprite[] sweets = new Sprite[10];          // 10 x null!
     for (int i = 0; i < sweets.length; i++) {
         sweets[i] = generateSprite();
     }
 Zeichnen (paintComponent):
     for (int i = 0; i < sweets.length; i++) { sweets[i].show(g); }

 Zufälliges Objekt erzeugen:
 private Sprite generateSprite() {
     int xpos = 50 + (int) (Math.random() * (850 - 50 + 1));    // 50..850
     int ypos = 50 + (int) (Math.random() * (400 - 50 + 1));    // 50..400
     return new Sprite(xpos, ypos, "sweet" + (int) (Math.random() * 4) + ".png");  // sweet0..sweet3
 }

 Wer frisst was (P2):
 private void checkMampfStatus() {
     for (int i = 0; i < sweets.length; i++) {
         if (sweets[i].mampf(smiley)) {
             sweets[i] = generateSprite();                       // ersetzen
             jlPoints.setText("Points : " + Sprite.points);
             smiley.grow();
         }
         if (sweets[i].mampf(monster)) {
             sweets[i] = generateSprite();
             monster.grow();
         }
     }
     if (smiley.mampf(monster)) {
         pause = true;
     }
     if (Sprite.points < -5) {
         pause = true;
         System.out.println("Leider verloren – zu viele Minuspunkte!");
     }
 }

 Alle 10 Tics mit 20% austauschen:
 private void swapSweetWithPoison() {
     if (timerCounter % 10 == 0) {
         for (int i = 0; i < sweets.length; i++) {
             if (Math.random() < 0.2 && sweets[i].isTasty) {
                 sweets[i].setImage("poison.png");
                 sweets[i].isTasty = false;
             } else {
                 sweets[i].setImage("sweet" + (int) (Math.random() * 4) + ".png");
                 sweets[i].isTasty = true;
             }
         }
     }
 }
 FALLEN: i < length (nicht <=).  Element benutzen, bevor es erzeugt ist -> NullPointerException.
*/

/*
=====================================================================================
 [R30] ZUFALLSZAHLEN / WAHRSCHEINLICHKEIT   Suchwörter: Zufall, Zufallszahl, random, zwischen,
                                       Wahrscheinlichkeit, Prozent, würfeln, zufälliges Bild
 Phrasen: Zufallszahl erzeugen | Zufallszahl zwischen | zufällige Position | zufälliges Bild | zufällige Farbe | Würfel | zufälliger Wert | Zufallszahl negativ | Zufall minus bis plus
=====================================================================================
 Math.random() liefert [0, 1)  (0 möglich, 1 nie)
 Ganzzahl von..bis (inkl.):     int z = von + (int) ((bis - von + 1) * Math.random());
     Würfel 1..6:               int w = 1 + (int) (Math.random() * 6);
     -5..5 (11 Werte):          int z = -5 + (int) (11 * Math.random());
     FALSCH: (int) (11 * (Math.random() - 0.5))  -> auch -5..5, aber 0 kommt DOPPELT so oft
             und -5/5 nur halb so oft ((int) schneidet zur 0 hin ab). Gemessen: 0 = 18 %, -5 = 4 %.
     50..850:                   int xpos = 50 + (int) (Math.random() * 801);
 Methode (Pong):
     protected int zufall(int von, int bis) {
         return von + (int) ((bis - von + 1) * Math.random());
     }
 Wahrscheinlichkeit 20%:        if (Math.random() < 0.2) { … }
 50%:                           if (Math.random() < 0.5) { … }
 Zufälliges Bild 0..3:          "sweet" + (int) (Math.random() * 4) + ".png"
 Ganze Panelbreite:             int x = (int) (Math.random() * getWidth());
 Rechte 2/3 des Panels (Shooter):
     return (int) (getWidth() / 3 + Math.random() * (getWidth() - getWidth() / 3));
 Bildschirmmitte ±50 px (Forest):
     int y = (int) (getHeight() / 2.0 + (Math.random() - 0.5) * 100);   // (random-0.5) = -0.5..0.5
 Einer von 3 Zuständen:         int r = (int) (Math.random() * 3);   // 0, 1 oder 2  -> if/else
 Zufälliges Array-Element:      farben[(int) (Math.random() * farben.length)]
 Double im Bereich:             double d = min + Math.random() * (max - min);
 FALLE: (int) Math.random() * 6  ist IMMER 0  -> Klammer: (int) (Math.random() * 6)
*/

/*
=====================================================================================
 [R31] ALLE n TIMERTICS / MODULO        Suchwörter: modulo, %, alle 10, jede Sekunde, Zähler,
                                       timerCounter, gerade, ungerade, Rest
 Phrasen: jedes zehnte Mal | Zähler hochzählen | gerade Zahl | Rest berechnen | Rest der Division | Zahl gerade | ungerade | jede Sekunde | Zahl prüfen
=====================================================================================
 timerCounter++;                              // in timerAction
 if (timerCounter % 10 == 0) { … }            // jedes 10. Mal
 Bei Periode 80 ms: 1 Sekunde = 1000 / 80 ≈ 12 Tics
 gerade:  zahl % 2 == 0      Ziffern:  einer = zahl % 10;  zehner = zahl / 10;
*/

/*
=====================================================================================
 [R32] UHRZEIT                          Suchwörter: Uhr, Zeit, Stunde, Minute, Sekunde, Calendar
 Phrasen: Uhrzeit auslesen | aktuelle Zeit | Zeit anzeigen | Uhr anzeigen | Datum
=====================================================================================
 GregorianCalendar calendar = new GregorianCalendar();
 int stunde  = calendar.get(Calendar.HOUR_OF_DAY);   // 0..23   (HOUR wäre 0..11!)
 int minute  = calendar.get(Calendar.MINUTE);
 int sekunde = calendar.get(Calendar.SECOND);
 Zehner/Einer für 7-Segment:  sekunde / 10,  sekunde % 10
*/

/*
=====================================================================================
 [R40] KOMPONENTEN PLATZIEREN (add + setBounds)   Suchwörter: add, setBounds, Positionierungstabelle,
                                       GUI bauen, unsichtbar, Button, Label, nichts zu sehen
 Phrasen: Button erstellen | Button hinzufügen | Label erstellen | Label hinzufügen | Komponente hinzufügen | Listener registrieren | GUI aufbauen | Element platzieren | Textfeld erstellen | Panel hinzufügen | JPanel hinzufügen | null Layout | Layout auf null | Button deaktivieren | Button aktivieren | Checkbox
=====================================================================================
 public HeaderPanel() {
     setLayout(null);                                         // gegeben
     add(playPanel).setBounds(0, 0, 900, 500);               // Element, x, y, Breite, Höhe
     add(btStartStop).setBounds(250, 550, 100, 30);
     add(new JLabel("Level")).setBounds(400, 520, 100, 30);  // Label ohne Attribut
     add(cbLevel).setBounds(400, 550, 100, 30);
     add(jlPoints).setBounds(550, 550, 100, 30);

     for (int i = 0; i < items.length; i++) {               // ComboBox füllen
         cbLevel.addItem(items[i]);
     }
     btStartStop.addActionListener(this);                    // Listener ZULETZT
     cbLevel.addItemListener(this);
 }
 Button grau / wieder aktiv:   btStart.setEnabled(false);   btStart.setEnabled(true);
 Checkbox (falls verlangt):    JCheckBox cbTon = new JCheckBox("Ton");   add(cbTon).setBounds(…);
                               if (cbTon.isSelected()) { … }            Listener: addItemListener(this)
 FALLEN: - nur setBounds ohne add -> NICHTS sichtbar.
         - setLayout(null) vergessen -> setBounds wird ignoriert.
         - ComboBox erst füllen, dann Listener (sonst feuert schon addItem).
         - Komponente nach setVisible hinzugefügt -> danach revalidate(); repaint();
*/

/*
=====================================================================================
 [R41] LEVEL AUS COMBOBOX               Suchwörter: ComboBox, Auswahlliste, Item, Level, itemStateChanged,
                                       getSelectedItem, getSelectedIndex
 Phrasen: ComboBox füllen | Auswahl auslesen | Level auslesen | Auswahlliste füllen
=====================================================================================
 @Override
 public void itemStateChanged(ItemEvent e) {
     Avatar.level = Integer.parseInt((String) cbLevel.getSelectedItem());  // "2" -> 2
     playPanel.levelChanged = true;
 }
 Shooter-Muster (Item als Text vergleichen):
     cbLevel.addItem("1");  cbLevel.addItem("2");  cbLevel.addItem("3");     // in init()
     public void itemStateChanged(ItemEvent e) {
         pause = true;
         if (cbLevel.getSelectedItem().equals("1")) { time = 1000; }
         if (cbLevel.getSelectedItem().equals("2")) { time = 800; }
         if (cbLevel.getSelectedItem().equals("3")) { time = 500; }
     }
 Alternative über Index (0, 1, 2):
     switch (cbLevel.getSelectedIndex()) {
     case 0: time = 1000; break;
     case 1: time = 800;  break;
     default: time = 500;
     }
 FALLE: feuert 2x (alt abgewählt + neu gewählt). Nur einmal reagieren:
        if (e.getStateChange() == ItemEvent.SELECTED) { … }
*/

/*
=====================================================================================
 [R42] PAUSE / START-STOP / TOGGELN     Suchwörter: toggeln, toggelt, umschalten, Pause, Start, Stop,
                                       boolean umdrehen, actionPerformed, Button-Text
 Phrasen: Spiel pausieren | Spiel starten | Spiel stoppen | Button-Klick | Button gedrückt | Knopf gedrückt | anonymer Listener | anonyme Klasse | Listener für einen Button
=====================================================================================
 @Override
 public void actionPerformed(ActionEvent e) {
     playPanel.pause = !playPanel.pause;                       // toggeln = !
 }
 Mit Button-Text:
     btStartStop.setText(pause ? "Start" : "Stop");            // bedingung ? wahr : falsch
 Pong-Muster (Text als Zustand):
     if (btStartStop.getText().equals("Stop")) {
         btStartStop.setText("Start");
         spielPanel.setStop(true);
     } else {
         btStartStop.setText("Stop");
         spielPanel.setStop(false);
     }
 Mehrere Buttons, ein Listener:   if (e.getSource() == btStart) { … } else if (e.getSource() == btReset) { … }
 Eigener Listener nur für EINEN Button (anonym, Demo Events) - Klasse braucht dann kein implements:
     button.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent e) { System.out.println("Button pressed"); }
     });
 FALSCH: pause ~= pause;   pause != pause;   !pause;
*/

/*
=====================================================================================
 [R43] LABEL / TEXTFELD LESEN UND SCHREIBEN   Suchwörter: Label, Textfeld, Punkte anzeigen, setText,
                                       getText, Eingabe, Ausgabe, jlPoints
 Phrasen: Text anzeigen | Text setzen | Text auslesen | Zahl einlesen | Eingabe lesen | Textfeld auslesen | Punkte anzeigen | Textfeld leeren | String zusammensetzen | Text zusammensetzen | Strings verketten | Label setzen | Zahl im Label anzeigen | Punkte ins Label | neu berechnen | Neuberechnung | bei Eingabe berechnen | bei Enter berechnen
=====================================================================================
 Schreiben:   jlPoints.setText("Points : " + Sprite.points);      // setText braucht String
              jlPoints.setText(Integer.toString(Sprite.points));  // nur die Zahl
              tfBMI.setText("" + bmi);
 FALSCH:      jlPoints = Integer.toString(Sprite.points);         // "cannot convert from String to JLabel"
              jlPoints = "…"  ersetzt das Label-OBJEKT -> Text eines Labels NUR mit setText(…) ändern
 Lesen:       double groesse = Double.parseDouble(tfGroesse.getText());
              int anzahl = Integer.parseInt(tfAnzahl.getText().trim());
 Nicht editierbar:   tfBMI.setEditable(false);
 Leeren:             tfGroesse.setText("");
 Text zusammensetzen:  "BMI: " + bmi + " kg/m2"      Zahl als String:  "" + zahl  oder  String.valueOf(zahl)
 Label aus anderem Panel: als Parameter übergeben (P2):
     private PlayPanel playPanel = new PlayPanel(jlPoints);    // jlPoints muss OBERHALB deklariert sein
     public PlayPanel(JLabel jlPoints) { this.jlPoints = jlPoints; … }
 Textfeld reagiert auf ENTER:  tf.addActionListener(this);
     (NUR bei ENTER, nicht beim Tippen.  Kopf: class … extends JPanel implements ActionListener)

 BEI JEDER EINGABE NEU BERECHNEN (RNetzwerk): gleicher Code beim Start UND bei ENTER
     -> EINE eigene Methode, statt alles in init() und actionPerformed() doppelt zu schreiben:
 private void berechnen() {
     double r0 = Double.parseDouble(tfR0.getText());
     …                                                       // r1 … r4 gleich
     double u  = Double.parseDouble(tfU.getText());
     uR2 = calcU2(r0, r1, r2, r3, r4, u);                    // [R81]
     uR2 = Math.round(uR2 * 10) / 10.0;                      // Challenge: 1 Nachkommastelle
     lbResultat.setText("Spannung über R2:  " + uR2 + "Volt");
 }
 init():             … add(…) …;  berechnen();  tfR0.addActionListener(this);  … für JEDES Textfeld
 actionPerformed():  berechnen();
 FALLE: "12,5" -> NumberFormatException (Komma!), nur "12.5" geht. Abfangen: try/catch [R71]


/*
=====================================================================================
 [R44] BILD LADEN / ZEICHNEN / WECHSELN / WACHSEN   Suchwörter: Bild, Image, setImage, laden, show,
                                       anzeigen, drawImage, grow, grösser, Mitte, species, Dateiname
 Phrasen: Bild laden | Bild anzeigen | Bild zeichnen | Bild wechseln | Bild vergrössern | Ton abspielen | Sound abspielen | Bild skalieren | Bildgrösse ändern | Hintergrundbild | Bild austauschen | Bild wird nicht angezeigt | Bild schrumpfen | Grösse ändern
=====================================================================================
 Laden (Datei in src/bilder):
     private Image im;
     public void setImage(String image) {
         im = Utility.loadResourceImage(image, size, size);     // skaliert auf size x size
     }
     Utility.loadResourceImage("wolke.png", 100, -1)             // -1 = Seitenverhältnis behalten
 Zeichnen mit MITTE als Referenz:
     g.drawImage(im, x - size / 2, y - size / 2, size, size, null);
 Konstruktor mit Typ aus Dateiname (P2):
     public Sprite(int x, int y, String image) {
         this.x = x;
         this.y = y;
         setImage(image);
         if (image.startsWith(MONSTER)) {             // "monster.png" beginnt mit "monster"
             species = MONSTER;
         } else if (image.startsWith(SMILEY)) {
             species = SMILEY;
         } else {
             species = CANDY;
         }
     }
 Wachsen:   public void grow() { size = size + 5; }   (wird beim Zeichnen mit size skaliert)
 Schrumpfen (Ballon): Grösse kann NEGATIV werden -> Bild verschwindet. Begrenzen:
     public void groesseVeraendern(int v) { d += v;  if (d < 10) { d = 10; } }
 Breite/Höhe eines Bildes:   bild.getWidth(null), bild.getHeight(null)

 Laden in Originalgrösse:    bild = Utility.loadResourceImage("anonym.jpg");
 Dateiname mit Nummer zusammensetzen (BMI):  "food_" + index + ".jpg"  ->  "food_4.jpg"
     if (tfNahrung.getText().equals("f")) {
         bild = Utility.loadResourceImage("food_" + index + ".jpg");
     } else if (tfNahrung.getText().equals("d")) {
         bild = Utility.loadResourceImage("drink_" + index + ".jpg");
     } else {
         bild = Utility.loadResourceImage("anonym.jpg");
     }
     repaint();
 Zeichnen mit OBEN LINKS bei x:100 y:200:   g.drawImage(bild, 100, 200, null);
 Bild mit MITTE bei x,y, Grösse GROESSE:    g.drawImage(imBird, x - GROESSE / 2, y - GROESSE / 2, null);
 Hintergrundbild über das ganze Panel:     g.drawImage(hintergrund, 0, 0, getWidth(), getHeight(), null);
     -> als ERSTES nach super.paintComponent(g), sonst übermalt es die Figuren.
 Bild wird nicht angezeigt?  Dateiname exakt (Gross/klein, .png/.jpg), Datei im src-Ordner,
     drawImage in paintComponent, repaint() aufgerufen.

 TON / AUDIOCLIP (Personen-Panel):
     import javax.sound.sampled.Clip;
     private Clip audioClip;
     audioClip = Utility.loadAudioClip(audioDatei);      // im Konstruktor laden
     audioClip.setFramePosition(0);                      // an den Anfang spulen
     audioClip.start();                                  // abspielen (z.B. in mousePressed)
*/

/*
=====================================================================================
 [R45] FRAME-GRUNDGERÜST                Suchwörter: JFrame, Fenster, main, pack, setVisible, Application
 Phrasen: Fenster erstellen | Frame erstellen | Programm starten | main schreiben | Fenstergrösse | Fenster schliessen | Fenstertitel | Fenster zentrieren | JPanel erstellen | eigenes Panel
=====================================================================================
 public class Application extends JFrame {
     private HeaderPanel headerPanel = new HeaderPanel();
     public Application() {
         headerPanel.setPreferredSize(new Dimension(900, 600));
         add(headerPanel);
         pack();                          // erst jetzt hat das Panel eine Grösse
         setTitle("Monster-Fight");
         setResizable(false);
         setLocationRelativeTo(null);     // Bildschirmmitte
         setVisible(true);
     }
     public static void main(String[] args) {
         Application frame = new Application();
         frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
     }
 }
 Eigenes Panel erstellen:  public class PlayPanel extends JPanel { … paintComponent … }   [R11] [R46]
     im Frame/HeaderPanel:  private PlayPanel playPanel = new PlayPanel();  add(playPanel).setBounds(…);
 FALLE: im Panel-Konstruktor ist getWidth()/getHeight() noch 0 -> Werte erst in init() nach pack().
*/

/*
=====================================================================================
 [R46] ZEICHNEN                         Suchwörter: zeichnen, Farbe, Rechteck, Kreis, Oval, Linie, Text,
                                       Polygon, Schrift, Font, paintComponent
 Phrasen: Farbe setzen | Hintergrund setzen | Rechteck zeichnen | Kreis zeichnen | Oval zeichnen | Linie zeichnen | Text zeichnen | Strichdicke | Rahmen zeichnen | eigene Farbe | RGB Farbe | Farbe mischen | Schrift ändern | Schriftgrösse | Textfarbe | Dreieck zeichnen | Landschaft zeichnen | Sonne zeichnen | Haus zeichnen | Himmel zeichnen | Wiese zeichnen | Rahmen ums Panel
=====================================================================================
 public void paintComponent(Graphics g) {
     super.paintComponent(g);                    // IMMER zuerst
     g.setColor(Color.RED);                      // new Color(r, g, b)  Color.decode("#8b3700")
     g.fillRect(x, y, breite, hoehe);            // x, y = OBEN LINKS
     g.drawRect(x, y, breite, hoehe);
     g.drawRect(0, 0, getWidth() - 1, getHeight() - 1);   // Rahmen ums Panel: -1, sonst fehlt rechts/unten
     g.fillOval(x, y, d, d);                     // Kreis um Mitte (mx,my): fillOval(mx - r, my - r, 2*r, 2*r)
     g.drawLine(x1, y1, x2, y2);
     g.drawString("Text", x, y);                 // y = Grundlinie
     g.setFont(new Font("Arial", Font.BOLD, 20));   // Textfarbe = setColor VOR drawString
     g.fillPolygon(new int[] { 20, 70, 120 }, new int[] { 50, 10, 50 }, 3);   // Dreieck (3 Punkte)
     g.drawPolyline(xArray, yArray, anzahl);     // Kurve/Signal (int-Arrays)
     ((Graphics2D) g).setStroke(new BasicStroke(3));   // Strichdicke
 }
 Hintergrundfarbe:  setBackground(Color.CYAN);  im Konstruktor/init, NICHT in paintComponent.
 Himmel + Wiese (untere Hälfte) in paintComponent:
     g.setColor(Color.CYAN);    g.fillRect(0, 0, getWidth(), getHeight());
     g.setColor(GRASS_GREEN);   g.fillRect(0, getHeight() / 2, getWidth(), getHeight() / 2);
 Senkrechte Trennlinie bei 1/3 der Breite:
     g.drawLine(getWidth() / 3, 0, getWidth() / 3, getHeight());
 Sonne:  g.setColor(Color.YELLOW);  g.fillOval(50, 30, 80, 80);
 Haus:   g.fillRect(300, 250, 150, 120);                                         // Wand
         g.fillPolygon(new int[] { 290, 375, 460 }, new int[] { 250, 180, 250 }, 3);   // Dach
 Farbe je nach Flag (Personen-Panel):
     if (paintFlag) { g.setColor(Color.pink); } else { g.setColor(Color.lightGray); }
     g.fillRect(5, 5, 205, 340);
     g.setColor(Color.black);  g.drawRect(5, 5, 205, 340);       // Rahmen danach
     g.drawString("Vorname: " + vorname, 20, 20);
 Math.random() in paintComponent: das Bild ändert sich bei JEDEM Neuzeichnen (auch beim Vergrössern).
     Wenn Aufgabe/Pseudocode es so will (Wald, Shooter getXPos): ok. Bei Spielfiguren sonst im Timer rechnen.
*/

/*
=====================================================================================
 [R47] EIGENE ZEICHENMETHODE MIT REFERENZPUNKT   Suchwörter: drawTree, Baum, Wald, Referenzpunkt,
                                       drawResistor, Widerstand, Ausrichtung, horizontal, vertikal,
                                       verschachtelt, geschachtelte Schleife, viele zeichnen, Stufen
 Phrasen: Baum zeichnen | Methode zum Zeichnen | viele Objekte zeichnen | Widerstand zeichnen | Wald zeichnen | Bäume zeichnen | zentrieren | Mittelpunkt als Referenz | Netzwerk zeichnen | Schaltung zeichnen | Schaltplan zeichnen
=====================================================================================
 Referenzpunkt -> linke obere Ecke für fillRect/fillOval/drawImage (Breite b, Höhe h):
     oben links    : (x,         y        )
     Mitte         : (x - b / 2, y - h / 2)
     untere Mitte  : (x - b / 2, y - h    )      <- Baum: Referenz = untere Mitte des Stamms
     linke Mitte   : (x,         y - h / 2)
 Baum (Forest): Stamm 20x50, Ovale 40x70 und 40x170, unten 30 px Stamm frei
 public void drawTree(int x, int y, Graphics g) {
     g.setColor(STEM_BROWN_1);
     g.fillRect(x - 10, y - 50, 20, 50);
     g.setColor(FOLIAGE_GREEN_1);
     g.fillOval(x - 20, y - 100, 40, 70);
     g.fillOval(x - 20, y - 200, 40, 170);
 }
 Aufrufen (in paintComponent):   drawTree(getWidth() / 2, getHeight() / 2, g);    // Bildmitte
 100 Bäume zufällig:
     for (int k = 0; k < 100; k++) {
         int x = (int) (Math.random() * getWidth());
         int y = (int) (getHeight() / 2.0 + (Math.random() - 0.5) * 100);
         drawTree(x, y, g);
     }
 10 Stufen à 10 px, je 10 Bäume (verschachtelte Schleife):
     for (int h = 0; h < 10; h++) {
         int y = getHeight() / 2 + h * 10;
         for (int i = 0; i < 10; i++) {
             drawTree((int) (Math.random() * getWidth()), y, g);
         }
     }
 Zufällig eine von 3 Farbkombinationen (in drawTree am Anfang):
     Color laub = FOLIAGE_GREEN_1;  Color stamm = STEM_BROWN_1;
     int r = (int) (Math.random() * 3);
     if (r == 1) { laub = FOLIAGE_GREEN_2;  stamm = STEM_BROWN_2; }
     if (r == 2) { laub = FOLIAGE_GREEN_3;  stamm = STEM_BROWN_3; }

 Mit Ausrichtung (RNetzwerk). Körper 40 x 20, Drähte je 20 lang:
 public void drawResistor(Graphics g, int alignment, String txt, int x, int y) {
     if (alignment == HORIZONTAL) {               // Referenz = linkes Drahtende
         g.drawLine(x, y, x + 20, y);
         g.drawRect(x + 20, y - 10, 40, 20);
         g.drawLine(x + 60, y, x + 80, y);
         g.drawString(txt, x + 35, y - 20);
     } else {                                      // VERTICAL, Referenz = oberes Drahtende
         g.drawLine(x, y, x, y + 20);
         g.drawRect(x - 10, y + 20, 20, 40);
         g.drawLine(x, y + 60, x, y + 80);
         g.drawString(txt, x + 20, y + 45);
     }
 }
 Ganzes Netzwerk (Skizze: R0 endet bei x:200 y:220). Jeder Widerstand ist 80 lang
 -> Referenz des nächsten = vorherige + 80.  R0 startet links: 200 - 80 = 120.
 public void paintComponent(Graphics g) {
     super.paintComponent(g);
     drawResistor(g, HORIZONTAL, "R0", 120, 220);    // endet bei 200/220
     drawResistor(g, VERTICAL,   "R1", 200, 220);    // endet bei 200/300
     drawResistor(g, VERTICAL,   "R2", 200, 300);    // endet bei 200/380
     g.drawLine(160, 380, 240, 380);                  // Querlinie DIREKT am Drahtende von R2
     drawResistor(g, VERTICAL,   "R3", 160, 380);    // 40 links
     drawResistor(g, VERTICAL,   "R4", 240, 380);    // 40 rechts, enden bei 460
     g.drawLine(150, 460, 170, 460);                  // Masse-Strich, 20 breit
     g.drawLine(230, 460, 250, 460);
 }
 FALLE: kein Extra-Draht zwischen R2 und Querlinie (der Draht ist schon im Widerstand drin).
        Sonst liegt die Masse bei y 480 = genau auf lbResultat (120, 480, …).
 Viele Zeilen untereinander (Layout):  int y = 10;  … add(…).setBounds(10, y, 40, 20); … y += 30;
*/

/*
=====================================================================================
 [R48] SIEBENSEGMENT / POLYGON / SWITCH   Suchwörter: Segment, Siebensegment, Ziffer, Polygon,
                                       fillPolygon, setzeWert, setzeZustand, switch, Uhr, Ziffern
 Phrasen: Ziffer anzeigen | Segment zeichnen | Polygon zeichnen | switch case | Uhr anzeigen | Zahl digital anzeigen | Siebensegment
=====================================================================================
 Segment zeichnen (Punkte-Arrays aus Skizze, Raster 4 px):
     if (ein) { g.setColor(Color.RED); } else { g.setColor(Color.BLACK); }
     if (orientierung == HORIZONTAL) {
         int[] px = { x + 2, x + 6, x + 34, x + 38, x + 38, x + 34, x + 6, x + 2 };
         int[] py = { y - 2, y - 6, y - 6, y - 2, y + 2, y + 6, y + 6, y + 2 };
         g.fillPolygon(px, py, 8);
     } else {
         int[] px = { x - 2, x - 6, x - 6, x - 2, x + 2, x + 6, x + 6, x + 2 };
         int[] py = { y + 2, y + 6, y + 34, y + 38, y + 38, y + 34, y + 6, y + 2 };
         g.fillPolygon(px, py, 8);
     }
 SiebenSegment-Konstruktor:
     super(x, y);
     segment[0] = new Segment(x + 6,  y + 6,  Segment.HORIZONTAL);   // oben
     segment[1] = new Segment(x + 46, y + 6,  Segment.VERTIKAL);     // rechts oben
     segment[2] = new Segment(x + 46, y + 46, Segment.VERTIKAL);     // rechts unten
     segment[3] = new Segment(x + 6,  y + 86, Segment.HORIZONTAL);   // unten
     segment[4] = new Segment(x + 6,  y + 46, Segment.VERTIKAL);     // links unten
     segment[5] = new Segment(x + 6,  y + 6,  Segment.VERTIKAL);     // links oben
     segment[6] = new Segment(x + 6,  y + 46, Segment.HORIZONTAL);   // Mitte
 setzeWert mit switch:
 public void setzeWert(int zahl) {
     for (int i = 0; i < segment.length; i++) { segment[i].setzeZustand(false); }   // alle aus
     int[] an;
     switch (zahl) {
     case 0: an = new int[] { 0, 1, 2, 3, 4, 5 };    break;
     case 1: an = new int[] { 1, 2 };                break;
     case 2: an = new int[] { 0, 1, 6, 4, 3 };       break;
     case 3: an = new int[] { 0, 1, 6, 2, 3 };       break;
     case 4: an = new int[] { 5, 6, 1, 2 };          break;
     case 5: an = new int[] { 0, 5, 6, 2, 3 };       break;
     case 6: an = new int[] { 0, 5, 4, 3, 2, 6 };    break;
     case 7: an = new int[] { 0, 1, 2 };             break;
     case 8: an = new int[] { 0, 1, 2, 3, 4, 5, 6 }; break;
     case 9: an = new int[] { 0, 1, 2, 3, 5, 6 };    break;
     default: an = new int[] {};
     }
     for (int i = 0; i < an.length; i++) { segment[an[i]].setzeZustand(true); }
 }
 Uhr-Konstruktor (siebenSegment[5] ganz LINKS):
     siebenSegment[5] = new SiebenSegment(x + 8, y + 8);    siebenSegment[4] = new SiebenSegment(x + 68, y + 8);
     siebenSegment[3] = new SiebenSegment(x + 132, y + 8);  siebenSegment[2] = new SiebenSegment(x + 192, y + 8);
     siebenSegment[1] = new SiebenSegment(x + 256, y + 8);  siebenSegment[0] = new SiebenSegment(x + 316, y + 8);
 setzeZeit (Zeit holen siehe [R32]):
     siebenSegment[5].setzeWert(stunde / 10);   siebenSegment[4].setzeWert(stunde % 10);
     siebenSegment[3].setzeWert(minute / 10);   siebenSegment[2].setzeWert(minute % 10);
     siebenSegment[1].setzeWert(sekunde / 10);  siebenSegment[0].setzeWert(sekunde % 10);
 Trennpunkte:  g.setColor(Color.red);  g.fillRect(x + 124, y + 32, 4, 4);  (y + 72; x + 248 ebenso)
 timerAction:  uhr.setzeZeit();  repaint();        Timer: new SimpleTimer(1000, this);
*/

/*
=====================================================================================
 [R50] MAUS                             Suchwörter: Maus, Klick, mousePressed, mouseMoved, MouseListener,
                                       MouseMotionListener, Mausposition, getX
 Phrasen: Mausposition | Mausklick abfragen | Maus registrieren | MouseListener registrieren
=====================================================================================
 class MeinPanel extends JPanel implements MouseListener, MouseMotionListener {
     public MeinPanel() {
         addMouseListener(this);              // Klicks
         addMouseMotionListener(this);        // Bewegung
     }
     public void mousePressed(MouseEvent e)  { int mx = e.getX(); int my = e.getY(); repaint(); }
     public void mouseReleased(MouseEvent e) { }
     public void mouseClicked(MouseEvent e)  { }   // e.getClickCount() == 2 -> Doppelklick
     public void mouseEntered(MouseEvent e)  { }   // Maus kommt ins Panel
     public void mouseExited(MouseEvent e)   { }
     public void mouseMoved(MouseEvent e)    { }   // ohne gedrückte Taste
     public void mouseDragged(MouseEvent e)  { }   // MIT gedrückter Taste
 }
 Linke/rechte Taste:  e.getButton() == MouseEvent.BUTTON1 (links) / MouseEvent.BUTTON3 (rechts)
 FALLEN: implements -> ALLE Methoden hinschreiben (leer ist ok).
         mouseClicked kommt nicht, wenn die Maus zwischen Drücken und Loslassen bewegt wird
         -> für Spiele mousePressed nehmen.
*/

/*
=====================================================================================
 [R51] TASTATUR / FOKUS                 Suchwörter: Taste, Tastatur, Pfeiltaste, keyPressed, KeyListener,
                                       VK_UP, Fokus, reagiert nicht
 Phrasen: Taste abfragen | Taste gedrückt | Tastatur registrieren | KeyListener registrieren | Pfeiltasten | Schläger mit Tastatur | Schläger bewegen | Taste reagiert nicht | Tasten gehen nicht
=====================================================================================
 class SpielPanel extends JPanel implements KeyListener {
     public SpielPanel() {
         addKeyListener(this);
         setFocusable(true);                        // sonst kommen keine Tasten an
     }
     public void keyPressed(KeyEvent e) {
         if (e.getKeyCode() == KeyEvent.VK_UP)   { schlaeger.y -= 20; }   // hoch = y kleiner
         if (e.getKeyCode() == KeyEvent.VK_DOWN) { schlaeger.y += 20; }
         if (schlaeger.y > 545) { schlaeger.y = 545; }                   // begrenzen
         if (schlaeger.y < 55)  { schlaeger.y = 55; }
         repaint();
     }
     public void keyReleased(KeyEvent e) { }
     public void keyTyped(KeyEvent e) { }           // nur für Zeichen: e.getKeyChar()
 }
 Tasten: VK_LEFT VK_RIGHT VK_UP VK_DOWN VK_SPACE VK_ENTER VK_ESCAPE VK_A … VK_Z
 FOKUS-FALLE: nach Klick auf einen Button hat DER den Fokus -> Panel bekommt keine Tasten.
     Lösung Pong: btStartStop.addKeyListener(spielPanel);
     oder im Panel: requestFocusInWindow();
 Flüssig: in keyPressed nur Merker setzen (links = true), in keyReleased false, im Timer bewegen.
*/

/*
=====================================================================================
 [R52] OBJEKT MIT DER MAUS ZIEHEN       Suchwörter: ziehen, drag, verschieben, mouseDragged
 Phrasen: Objekt verschieben | Drag and Drop
=====================================================================================
 public void mousePressed(MouseEvent e) {
     if (getroffen(e)) {                      // siehe [R21]
         ziehen = true;
         griffDx = e.getX() - x;              // Griffpunkt merken -> Objekt springt nicht
         griffDy = e.getY() - y;
     }
 }
 public void mouseDragged(MouseEvent e) {
     if (ziehen) { x = e.getX() - griffDx;  y = e.getY() - griffDy;  repaint(); }
 }
 public void mouseReleased(MouseEvent e) { ziehen = false; }
*/

/*
=====================================================================================
 [R60] KONSTRUKTOR / SUPER / THIS / VERERBUNG   Suchwörter: Konstruktor, super, this, Elternklasse,
                                       Superklasse, erben, extends, Attribute setzen, überschreiben
 Phrasen: Konstruktor schreiben | Konstruktor aufrufen | Elternklasse aufrufen | Methode überschreiben | Klasse erweitern | Vererbung umsetzen | Objekt erzeugen | Objekt erstellen | Unterklasse | Oberklasse | Klasse ableiten | Interface implementieren | überladen | Sichtbarkeit | private public | Reihenfolge Konstruktor | Reihenfolge der Ausführung | Objekt kopieren | Objekte vergleichen | Referenz | Konstruktor ruft Konstruktor
=====================================================================================
 public class Avatar extends Sprite {
     protected int vx, vy;
     public Avatar(int x, int y, String image) {
         super(x, y, image);          // Attribute der Elternklasse setzen – MUSS erste Zeile sein
         setVelocity();
     }
     @Override
     public void show(Graphics g) {
         super.show(g);               // "ruft Methode der Elternklasse auf"
     }
 }
 Zwei Konstruktoren (Pong BewegtesObjekt):
     public BewegtesObjekt(int x, int y, Image bild) {
         super(x, y, bild);
     }
     public BewegtesObjekt(int x, int y, double vx, double vy, Image bild) {
         super(x, y, bild);
         this.vx = vx;
         this.vy = vy;
     }
 Oberste Klasse (BildObjekt, keine Elternklasse ausser Object):
     public BildObjekt(int x, int y, Image bild) {
         this.x = x;  this.y = y;  this.bild = bild;
         breite = bild.getWidth(null);
         hoehe = bild.getHeight(null);
     }
 Klasse ist selbst ein JPanel (Person): class Person extends JPanel implements MouseListener
     -> im Elternpanel:  add(person1).setBounds(15, 0, 215, 350);
 Skelett aus UML (Demo Vererbung): leere Methoden reichen:  public void update() { }
 this.x = x;     Attribut (this.x) = Parameter (x)
 this(…);        anderer Konstruktor derselben Klasse (erste Zeile)
                 Ballon-Demo:  public Ballon() { this(0, 0, 50); }   -> ruft Ballon(int x, int y, int d)
 REIHENFOLGE bei new SmartPerson("Hans") (Exekution Vererbung, mit Test nachgeprüft):
     1. super(name) -> Konstruktor von Person läuft ganz durch
     2. Attribut-Startwerte von SmartPerson  (private int x = 5;)
     3. Rest vom SmartPerson-Konstruktor      (x = 7;)   -> am Schluss ist x = 7
 OBJEKT-VARIABLEN SIND REFERENZEN (Conditions-Demo, Auto):
     Auto backUp = meinAuto;      KEINE Kopie: beide zeigen auf DASSELBE Auto
     meinAuto = unserAuto;        meinAuto zeigt jetzt aufs Porsche-Objekt, backUp noch auf Mercedes
     meinAuto.fahreKm(50);        ändert auch unserAuto (gleiches Objekt!)
     a == b                       gleiches Objekt?  (nicht: gleicher Inhalt -> eigene Methode / equals)
     System.out.println(meinAuto) -> "Auto@31ef45e3" (Klassenname@Nummer), nicht die Attribute
 protected       Kindklasse darf zugreifen
 Sichtbarkeit:   private = nur diese Klasse (UML -)   public = alle (UML +)   protected = + Kindklassen (UML #)
 Ober-/Unterklasse:  class Avatar extends Sprite  ->  Sprite = Oberklasse, Avatar = Unterklasse
 Überladen = gleicher Name, andere Parameter (z.B. zwei Konstruktoren oben).
 Interface implementieren:  class PlayPanel extends JPanel implements SimpleTimerListener, MouseListener
     -> ALLE Methoden des Interface hinschreiben (Quickfix "Add unimplemented methods") [R90]
 FALLEN: - Elternklasse ohne leeren Konstruktor -> super(…) mit Parametern Pflicht.
         - Elternklasse HAT leeren Konstruktor (Sprite() { }) und super(…) fehlt -> KEIN Compilerfehler,
           aber Java ruft still Sprite() auf: x = 0, y = 0, im = null, species = null
           -> NullPointerException "because avatar.species is null" / Avatar oben links / kein Bild.
           FALSCH:  public Avatar(int x, int y, String image) { this.vx = x; this.vy = y; setVelocity(); }
           RICHTIG: public Avatar(int x, int y, String image) { super(x, y, image); setVelocity(); }
         - int x = 5; in Methode statt x = 5;  -> neue lokale Variable, Attribut bleibt 0!
         - Ein Avatar IST ein Sprite (kann überall verwendet werden, wo Sprite verlangt ist),
           aber ein Sprite ist KEIN Avatar.
*/

/*
=====================================================================================
 [R62] STATIC (KLASSENATTRIBUT)         Suchwörter: static, statisch, Klassenattribut, unterstrichen,
                                       gemeinsam, Zähler, Klassenname.attribut
 Phrasen: Klassenvariable | statisches Attribut | gemeinsamer Zähler | Punkte zählen | static Methode | statische Methode
=====================================================================================
 public static int points;          // EIN Wert für ALLE Objekte
 Zugriff von aussen über den KLASSENNAMEN:   Sprite.points   Avatar.level   PlayPanel.WIDTH
 Zähler aller Objekte:   static int counter;  im Konstruktor counter++;
 Static Methode:   public static int zufall(int von, int bis) { … }   in Klasse Hilfe
     Aufruf:  Hilfe.zufall(1, 6)   -> Klassenname.methode(…), kein Objekt nötig
     (so funktionieren Utility.loadResourceImage(…) und Math.sqrt(…))
 FALLE: static-Methode (z.B. main) kann nicht direkt auf normale Attribute zugreifen
        -> zuerst Objekt erzeugen.
*/

/*
=====================================================================================
 [R70] STRINGS VERGLEICHEN              Suchwörter: String, vergleichen, equals, gleich, beginnt mit,
                                       enthält, Teil, startsWith, contains, substring, charAt
 Phrasen: String vergleichen | Text vergleichen | Teil vergleichen | Anfang prüfen | enthält Text | String Länge | Länge eines Strings | Zeichen auslesen
=====================================================================================
 s.equals("Stop")              gleicher Inhalt?   (NIE s == "Stop")
 s.equalsIgnoreCase("stop")    Gross/klein egal
 s.startsWith("monster")       beginnt mit         s.endsWith(".png")   endet mit
 s.contains("lo W")            enthält             s.indexOf("x")  Position oder -1
 s.substring(0, 5)             Zeichen 0..4        s.substring(6)  ab Index 6
 s.charAt(0) == 'H'            einzelnes Zeichen (char, einfache Anführungszeichen, == ok)
 s.length()                    Länge (mit Klammern; Array: arr.length ohne)
 s.trim()  s.toLowerCase()  s.split(";")  s.replace("a", "b")
 FALLE: s.toUpperCase(); allein bewirkt nichts -> s = s.toUpperCase();
*/

/*
=====================================================================================
 [R71] STRING <-> ZAHL                  Suchwörter: parseInt, String to int, umwandeln, Zahl aus Text,
                                       NumberFormatException, toString
 Phrasen: String zu int | int zu String | Text in Zahl | Zahl in Text | Zahl umwandeln | String to int | try catch | ungültige Eingabe | Eingabe prüfen | Zahlen im String addieren
=====================================================================================
 int i    = Integer.parseInt("42");
 int i2   = Integer.parseInt(tf.getText().trim());
 int lvl  = Integer.parseInt((String) cbLevel.getSelectedItem());
 double d = Double.parseDouble("4.5");               // PUNKT, kein Komma
 String s = "" + 42;   oder  Integer.toString(42)
 Zahl ins Label/Textfeld:  jlPoints.setText(Integer.toString(Sprite.points));   NICHT  jlPoints = …  [R43]
 int ziffer = '7' - '0';                             // 7   ((int) '7' wäre 55!)
 Fehler abfangen:
     try { zahl = Integer.parseInt(tf.getText().trim()); }
     catch (NumberFormatException ex) { zahl = 0; }
 FALLE: "5" + 3 = "53",  Integer.parseInt("5") + 3 = 8
        "Summe ist " + 5 + 5 = "Summe ist 55"  ->  "Summe ist " + (5 + 5) = "Summe ist 10"
*/

/*
=====================================================================================
 [R80] RUNDEN / INT-DIVISION / CAST     Suchwörter: runden, Division, Komma, Cast, abschneiden,
                                       Nachkommastellen, double, int
 Phrasen: runden auf | auf eine Nachkommastelle | Wert begrenzen | abrunden | aufrunden | double zu int | int zu double | Ganzzahldivision | int Division | Typumwandlung | Nachkommastellen anzeigen | Komma abschneiden | Teilen durch null | versteckter Cast | Überlauf | double vergleichen
=====================================================================================
 7 / 2 = 3   (int / int schneidet ab)     7 / 2.0 = 3.5     (double) 7 / 2 = 3.5
 4.0 / 3,  1.0 / 2,  5.0 / 16.0  -> bei Brüchen in Formeln IMMER .0
 (int) 3.99 = 3   (abschneiden)           (int) Math.round(3.5) = 4   (runden)
 (int) (getHeight() * 0.75)   -> ganze Klammer casten
     "ein Zehntel der Differenz":  vx = (int) (0.1 * (xfinal - x));
     FALSCH:  (int) 0.1 * (xfinal - x)  = 0 * …  = IMMER 0  -> Objekt bewegt sich nicht
 1 Nachkommastelle:  Math.round(wert * 10) / 10.0      2 Stellen: Math.round(wert * 100) / 100.0
 Anzeige:  String.format("%.2f", wert)
 Begrenzen:  if (wert > max) { wert = max; }  if (wert < min) { wert = min; }
 int zu double:  double d = zahl;   (geht automatisch)        double zu int:  int i = (int) d;
 Versteckter Cast (Demo GUI):  int c = 0;  c = c + 42.5;  -> Compilerfehler
                               c += 42.5;  -> kompiliert, c = 42 (Komma still weg!)
 Überlauf:  Integer.MAX_VALUE + 1 = -2147483648  (kein Fehler, einfach falsch) -> grosse Zahlen: long/double
 double nie mit == vergleichen:  Math.sin(Math.PI / 6) = 0.49999999999999994, nicht 0.5
     -> if (Math.abs(a - b) < 0.0001) { … }
 Teilen durch null:  int / 0 -> ArithmeticException (Absturz),  double / 0 -> Infinity
     -> vorher prüfen:  if (n != 0) { mittel = summe / n; }
*/

/*
=====================================================================================
 [R81] FORMELN / MATH                   Suchwörter: Formel, Math, Wurzel, Potenz, sin, exp, ln, Widerstand,
                                       BMI, parallel
 Phrasen: Formel umsetzen | Formel programmieren | Wurzel ziehen | hoch zwei | Gerade berechnen | Betrag | Kosinus | Sinus berechnen | Widerstand berechnen | Parallelschaltung | Serieschaltung | Ersatzwiderstand | BMI berechnen | Spannung berechnen | Grad in Radiant
=====================================================================================
 Math.sqrt(x)  Math.pow(b, e)  Math.abs(x)  Math.exp(x)=e^x  Math.log(x)=ln  Math.log10(x)
 Math.sin/cos/tan(RADIANT)  Math.toRadians(grad)  Math.toDegrees(rad)  Math.atan2(dy, dx)
 Math.PI  Math.max(a, b)  Math.min(a, b)  Math.hypot(dx, dy) = Wurzel(dx²+dy²)
 Parallel:   (r3 * r4) / (r3 + r4)
 U über R2 (Serie + Parallel):   u / (r0 + r1 + r2 + (r3 * r4) / (r3 + r4)) * r2
 BMI (Grösse in cm -> m, auf 1 Nachkommastelle):
     private double calcBMI(double groesse, double gewicht) {
         double bmi = gewicht / Math.pow(groesse / 100.0, 2);
         return Math.round(bmi * 10) / 10.0;
     }
 GERADE AUS EINER GRAFIK ablesen (Punkt (x1,y1) bis (x2,y2)):
     wert = y1 + (y2 - y1) / (x2 - x1) * (x - x1)          // alles double, oder .0 anhängen
     BMI-Index: (17,0) bis (33,5) -> index = 0 + (5.0 - 0) / (33 - 17) * (bmi - 17)
 Index aus Wert + begrenzen (calcBildIndex):
     private int calcBildIndex(double bmi) {
         int index = (int) Math.round(5.0 / 16.0 * (bmi - 17.0));
         if (index < 0) { index = 0; }       // waagrechtes Stück links
         if (index > 5) { index = 5; }       // waagrechtes Stück rechts
         return index;
     }
 Kreisfläche:      Math.PI * Math.pow(d / 2.0, 2)
 Quadratische Gl.: disk = b*b - 4*a*c;  x1 = (-b + Math.sqrt(disk)) / (2 * a);
*/

/*
=====================================================================================
 [R82] MATRIX                           Suchwörter: Matrix, Matrizen, 2D-Array, addieren, multiplizieren,
                                       transponieren, Pascal, int[][]
 Phrasen: Matrix multiplizieren | Matrix addieren | Matrix füllen | Matrix ausgeben | 2D Array | zweidimensionales Array | Matrix initialisieren | Matrix anlegen | Zeile einer Matrix
=====================================================================================
 int[][] m = new int[3][3];            m[zeile][spalte]   m.length = Zeilen   m[0].length = Spalten
 Eine Zeile als 1D-Array:  double[] zeile0 = getData()[0];     (getData() gibt double[][] zurück)
 int[][] a = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
 Addieren:
     for (int row = 0; row < DIM; row++)
         for (int col = 0; col < DIM; col++)
             c[row][col] = a[row][col] + b[row][col];
 Multiplizieren  C = A * B:
     for (int row = 0; row < DIM; row++) {
         for (int col = 0; col < DIM; col++) {
             int summe = 0;
             for (int j = 0; j < DIM; j++) {
                 summe += a[row][j] * b[j][col];
             }
             c[row][col] = summe;
         }
     }
 Als Methode mit Rückgabe (U8 Array):
     private int[][] addMatrix(int[][] matrix1, int[][] matrix2) {
         int[][] result = new int[DIM][DIM];
         for (int row = 0; row < DIM; row++) {
             for (int col = 0; col < DIM; col++) {
                 result[row][col] = matrix1[row][col] + matrix2[row][col];
             }
         }
         return result;
     }
     Aufruf (actionPerformed):
         if (e.getSource() == btAdd) { matrixResult = addMatrix(matrixA, matrixB); }
         showResult();
 Zufällig füllen 0..9 (void reicht: Array wird IM ORIGINAL geändert):
     private void randomFillMatrix(int[][] matrix) {
         for (int row = 0; row < matrix.length; row++)
             for (int col = 0; col < matrix[row].length; col++)
                 matrix[row][col] = (int) (Math.random() * 10);
     }
 Transponieren:   t[col][row] = a[row][col];
 Ausgeben in JTextArea:
     data.setText("");
     for (…row…) { for (…col…) { data.append(String.format("%3d", m[row][col]) + " "); } data.append("\n"); }
 Pascal-Dreieck:
     int[][] triangle = new int[7][];
     for (int row = 0; row < triangle.length; row++) {
         triangle[row] = new int[row + 1];
         for (int col = 0; col <= row; col++) {
             if (col == 0 || col == row) { triangle[row][col] = 1; }
             else { triangle[row][col] = triangle[row - 1][col - 1] + triangle[row - 1][col]; }
             data.append(String.format("%4d", triangle[row][col]));      // Element anzeigen
         }
         data.append("\n");                                               // Zeilenumbruch
     }
     Dreiecksform: am Anfang der äusseren Schleife die "black magic"-Zeilen aus dem Aufgabenblatt.
 FALLE: A*B != B*A – Reihenfolge wie in der Aufgabe.  summe pro Element wieder auf 0.
*/

/*
=====================================================================================
 [R83] ARRAY ANLEGEN / INITIALISIEREN / FÜLLEN / DURCHLAUFEN
                                       Suchwörter: Array, Feld, new int[], Länge, length, Summe, Maximum
 Phrasen: Array initialisieren | Array anlegen | Array erstellen | Array deklarieren | Array füllen | Array durchlaufen | Array ausgeben | Array Länge | Länge des Arrays | Array mit Werten | Summe berechnen | Mittelwert | Durchschnitt | Maximum finden | Minimum finden | Array summieren | Element suchen | Elemente vertauschen | Array mischen | letztes Element | grösster Wert | kleinster Wert
=====================================================================================
 LEER anlegen (Grösse fest, Inhalt Standardwert):
     int[] zahlen = new int[10];             // 10 Plätze, Index 0..9, alle 0
     double[] werte = new double[N];         // alle 0.0
     boolean[] an = new boolean[7];          // alle false
     String[] namen = new String[5];         // alle null
     Image[] bild = new Image[8];            // alle null  -> danach füllen!
     Sprite[] sweets = new Sprite[10];      // alle null  -> Objekte mit new erzeugen [R23]
 MIT WERTEN anlegen:
     int[] zahlen = { 3, 5, 7 };
     String[] items = { "1", "2", "3" };
     int[][] a = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };    // 2D, siehe [R82]
 Als Attribut (in der Klasse, ausserhalb der Methoden):
     private int[] punkte = new int[5];
     private Segment[] segment = new Segment[7];
 Später NEU zuweisen (z.B. in einer Methode):
     zahlen = new int[] { 1, 2, 3 };        // nur  zahlen = { 1, 2, 3 };  geht NICHT
     werte = new double[anzahl];
 Zugriff:   zahlen[0] = erstes   zahlen[zahlen.length - 1] = letztes   zahlen.length = Anzahl (OHNE Klammern)
 Füllen / durchlaufen:
     for (int i = 0; i < zahlen.length; i++) {
         zahlen[i] = i * 2;                          // oder:  zahlen[i] = (int) (Math.random() * 10);
     }
     for (int i = 0; i < bild.length; i++) {
         bild[i] = Utility.loadResourceImage("image_" + (i + 1) + ".png");
     }
     for (int i = 0; i < sweets.length; i++) {
         sweets[i] = new Sprite(100 + i * 50, 200, "sweet0.png");   // Objekte erzeugen
     }
 Kurzform nur zum Lesen:  for (int z : zahlen) { summe += z; }
 Zwei Elemente vertauschen (shufflePos) - braucht eine Hilfsvariable:
     int temp = xpos[i];   xpos[i] = xpos[index];   xpos[index] = temp;      // ypos genau gleich
     Ohne temp geht ein Wert verloren -> am Schluss stehen überall die gleichen Positionen.
 Zufälliger Index:  Random rand = new Random();  int index = rand.nextInt(i + 1);    // 0 .. i
 FALLEN: new int[10] -> letzter Index 9 (nicht 10).  Objekt-Array ist voller null bis du new aufrufst.
         Array-Grösse kann man nachher nicht ändern -> neues Array anlegen.

 int summe = 0;   for (int i = 0; i < a.length; i++) { summe += a[i]; }
 int max = a[0];  for (int i = 1; i < a.length; i++) { if (a[i] > max) { max = a[i]; } }
 int min = a[0];  for (int i = 1; i < a.length; i++) { if (a[i] < min) { min = a[i]; } }
 double schnitt = (double) summe / a.length;        // Mittelwert / Durchschnitt
 Suchen (Index von gesucht, -1 = nicht gefunden):
     int index = -1;
     for (int i = 0; i < a.length; i++) { if (a[i] == gesucht) { index = i; break; } }
 Füllen:  for (int i = 0; i < a.length; i++) { a[i] = 42; }
 Bilder in Array laden:  bild[i] = Utility.loadResourceImage("image_" + (i + 1) + ".png");
 Ausgabe kurz: System.out.println(Arrays.toString(a));
*/

/*
=====================================================================================
 [R84] SIGNAL PLOTTEN / FOURIER          Suchwörter: Fourier, Signal, plotten, Rechteck, Dreieck,
                                       Sägezahn, Harmonische, drawPolyline
 Phrasen: Signal berechnen | Signal zeichnen | Plot zeichnen | Fourier berechnen | Rechtecksignal | Dreiecksignal | Sägezahn | Sinus zeichnen | Koordinatensystem | Achsen zeichnen | Funktion zeichnen | Graph zeichnen
=====================================================================================
 actionPerformed (Berechnen-Button):
     int N = 620;                                           // Anzahl Punkte (Plotbreite)
     double amp = Double.parseDouble(tfAmp.getText());
     double freq = Double.parseDouble(tfFreq.getText());
     int nHarm = Integer.parseInt(tfHarm.getText());
     switch (cbForm.getSelectedIndex()) {
     case 0:  signal = berechneRechteck(amp, freq, nHarm, N);  break;
     case 1:  signal = berechneDreieck(amp, freq, nHarm, N);   break;
     case 2:  signal = berechneSaegezahn(amp, freq, nHarm, N); break;
     default: signal = berechneRechteck(amp, freq, nHarm, N);
     }
     plotPanel.setSignal(signal);
     repaint();
 Berechnungsmethode (gibt Array zurück):
     private double[] berechneRechteck(double amp, double freq, int nHarm, int N) {
         double[] y = new double[N];
         for (int n = 0; n < N; n++) {
             double t = (double) n / (N - 1);                  // (double)! sonst 0
             for (int k = 1; k <= nHarm; k++) {
                 y[n] += 4 * amp / Math.PI * Math.sin(2 * Math.PI * freq * (2 * k - 1) * t) / (2 * k - 1);
             }
         }
         return y;
     }
 Für Dreieck / Sägezahn nur die Zeile y[n] += … austauschen:
 Rechteck:  y[n] += 4 * amp / Math.PI * Math.sin(2 * Math.PI * freq * (2 * k - 1) * t) / (2 * k - 1);
 Dreieck:   y[n] += 4 * amp / Math.PI * Math.pow(-1, k + 1)
                    * Math.sin(2 * Math.PI * freq * (2 * k - 1) * t) / Math.pow(2 * k - 1, 2);
 Sägezahn:  y[n] += 2 * amp / Math.PI * Math.pow(-1, k + 1) * Math.sin(2 * Math.PI * freq * k * t) / k;
            (k von 1 bis <= nHarm,  n von 0 bis < N)
 PlotPanel:
     private double[] signal = new double[0];             // leer, damit paintComponent nicht abstürzt
     public void setSignal(double[] signal) { this.signal = signal; }
     public void paintComponent(Graphics g) {
         super.paintComponent(g);
         int[] x = new int[signal.length];
         int[] y = new int[signal.length];
         for (int k = 0; k < x.length; k++) {
             x[k] = k;
             y[k] = (int) (200 - 100 * signal[k]);        // Nulllinie 200, 1.0 = 100 px, MINUS!
         }
         g.setColor(Color.black);
         ((Graphics2D) g).setStroke(new BasicStroke(1));
         g.drawLine(0, 200, 625, 200);                     // x-Achse
         g.drawLine(0, 0, 0, 400);                         // y-Achse
         g.setColor(Color.blue);
         ((Graphics2D) g).setStroke(new BasicStroke(3));
         g.drawPolyline(x, y, x.length);
     }
*/

/*
=====================================================================================
 [R90] FEHLERMELDUNGEN                  Suchwörter: Fehler, Exception, Compiler, rot, geht nicht
 Phrasen: Fehler beheben | rot unterstrichen | Programm stürzt ab | funktioniert nicht | Endlosschleife | Programm hängt | nichts wird gezeichnet | cannot find symbol | missing return | NullPointer
=====================================================================================
 "X cannot be resolved to a type" (rot)      -> import fehlt: Ctrl+Shift+O, oder oben in die Datei:
        import java.awt.*;  import java.awt.event.*;  import javax.swing.*;
        import java.util.GregorianCalendar;  import java.util.Calendar;  import javax.sound.sampled.Clip;
 Code formatieren: Ctrl+Shift+F      Fehlende Listener-Methoden erzeugen: Maus auf Klassenname
        -> Quickfix "Add unimplemented methods"
 NullPointerException            Objekt nie mit new erzeugt / Array-Element null / Bild nicht gefunden
   "Cannot invoke … because "avatar.species" is null"  -> Attribut wurde nie gesetzt. Fast immer:
        super(x, y, image) fehlt im Konstruktor der Kindklasse [R60].
   Stacktrace lesen: OBERSTE Zeile mit deiner Klasse = wo es knallt (Sprite.java:63),
        die Zeilen darunter = wer es aufgerufen hat.  Klick auf (Sprite.java:63) springt hin.
 ArrayIndexOutOfBounds           i <= length statt i < length
 NumberFormatException           parseInt("") / (" 4") / ("4.5") / ("4,5")
 IllegalThreadStateException     timer.start() zweimal
 "cannot convert from double to int"         -> (int) ( … ) ganze Klammer casten
 "Type mismatch: cannot convert from String to JLabel" (oder JTextField)
 "incompatible types: String cannot be converted to JLabel"  (gleicher Fehler, andere Formulierung)
                                             -> jlPoints.setText(…) statt jlPoints = …  [R43]
 "Implicit super constructor … undefined"    -> super(x, y, …) als erste Zeile
 "must implement the inherited abstract method"  -> alle Listener-Methoden hinschreiben
 "Cannot reduce the visibility"              -> public vor timerAction / actionPerformed
 "Cannot make a static reference"            -> in main zuerst Objekt erzeugen
 "may not have been initialized"             -> lokale Variable einen Startwert geben
 "This method must return a result"          -> return in jedem Zweig
 Nichts sichtbar                 -> add() vergessen [R40] / setLayout(null) / repaint() fehlt
 Bewegt sich nicht               -> timer.start() fehlt / pause noch true / update() nicht aufgerufen
 Tasten gehen nicht              -> Fokus [R51]
 "cannot find symbol" / "X cannot be resolved"  -> Tippfehler, Gross/klein, Variable nicht deklariert,
                                                   oder nur im anderen { }-Block deklariert
 "missing return statement"      -> wie "must return a result": return in jedem Zweig
 Programm hängt / Endlosschleife -> while-Bedingung wird nie false (Zähler erhöhen!),
                                    oder Schleife in paintComponent/timerAction statt Timer [R11]
 Bild wird nicht angezeigt       -> [R44]

 NICHT IM OOP1-KURS (kommt in keiner Übung vor, nur falls doch):
     ArrayList:        ArrayList<Sprite> liste = new ArrayList<>();  liste.add(s);  liste.get(i);  liste.size()
     Array sortieren:  java.util.Arrays.sort(a);          Array kopieren:  int[] b = a.clone();
     StringBuilder:    StringBuilder sb = new StringBuilder();  sb.append("x");  sb.toString()
     Radiobutton:      JRadioButton + ButtonGroup  -> lieber ComboBox [R41]
     abstrakte Klasse: abstract class Figur { abstract void zeichne(Graphics g); }  -> Kind MUSS zeichne schreiben
*/
