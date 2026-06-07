/**
 * Die Klasse Konto modelliert ein einfaches Bankkonto.
 *
 * Sie speichert den Kontoinhaber, den Kontostand, eine Kontonummer
 * sowie ein Überziehungslimit und stellt Methoden zum Einzahlen,
 * Abheben, Überweisen und Verzinsen bereit.
 */
public class Konto {

    // ---------------------------------------------------------------
    // Attribute (Instanzvariablen)
    // ---------------------------------------------------------------

    /** Name des Kontoinhabers */
    String inhaber;

    /** Aktueller Kontostand in Euro */
    double kontostand;

    /** Eindeutige Kontonummer (wird beim Erstellen vergeben) */
    int kontonummer;

    /**
     * Maximaler Betrag, um den das Konto überzogen werden darf.
     * Beispiel: ueberziehungsLimit = 500.0 bedeutet, der Kontostand
     * darf bis auf -500.0 Euro sinken.
     */
    double ueberziehungsLimit;

    // ---------------------------------------------------------------
    // Konstruktor
    // ---------------------------------------------------------------

    /**
     * Erstellt ein neues Konto mit den angegebenen Werten.
     *
     * @param nummer        Kontonummer
     * @param name          Name des Inhabers
     * @param startBetrag   Startguthaben in Euro
     * @param limit         Erlaubtes Überziehungslimit in Euro (positiver Wert)
     */
    public Konto(int nummer, String name, double startBetrag, double limit) {
        kontonummer      = nummer;
        inhaber          = name;
        kontostand       = startBetrag;
        ueberziehungsLimit = limit;
    }

    // ---------------------------------------------------------------
    // Methoden
    // ---------------------------------------------------------------

    /**
     * Zahlt einen positiven Betrag auf das Konto ein.
     * Negative Beträge werden ignoriert.
     *
     * @param betrag Einzuzahlender Betrag in Euro
     */
    public void einzahlen(double betrag) {
        if (betrag > 0) {
            kontostand = kontostand + betrag;
            System.out.println("Einzahlung: " + betrag + " Euro auf Konto " + kontonummer);
        } else {
            System.out.println("Fehler: Einzahlungsbetrag muss positiv sein.");
        }
    }

    /**
     * Hebt einen Betrag vom Konto ab, sofern das Überziehungslimit
     * nicht überschritten wird.
     *
     * Bedingung: kontostand - betrag >= -ueberziehungsLimit
     *
     * @param betrag Abzuhebender Betrag in Euro
     */
    public void abheben(double betrag) {
        if (betrag <= 0) {
            System.out.println("Fehler: Abhebebetrag muss positiv sein.");
            return; //Methode wird hier sofort abgebrochen!
        }

        // Prüfen ob der Betrag unter Berücksichtigung des Limits abgehoben werden darf
        if (kontostand - betrag >= -ueberziehungsLimit) {
            kontostand = kontostand - betrag;
            System.out.println("Abhebung: " + betrag + " Euro von Konto " + kontonummer);
        } else {
            System.out.println("Fehler: Abhebung abgelehnt – Überziehungslimit von "
                    + ueberziehungsLimit + " Euro würde überschritten.");
        }
    }

    /**
     * Überweist einen Betrag von diesem Konto auf ein anderes Konto.
     *
     * Dabei wird geprüft, ob die Abhebung auf diesem Konto möglich ist.
     * Wenn ja, wird der Betrag abgehoben und auf dem Zielkonto eingezahlt.
     *
     * @param betrag    Zu überweisender Betrag in Euro
     * @param zielKonto Das Konto, das den Betrag erhalten soll
     */
    public void ueberweisen(double betrag, Konto zielKonto) {
        System.out.println("Überweisung von Konto " + kontonummer
                + " an Konto " + zielKonto.kontonummer + ": " + betrag + " Euro");

        // Prüfen ob die Abhebung möglich ist
        if (kontostand - betrag >= -ueberziehungsLimit) {
            kontostand = kontostand - betrag;       // Betrag abziehen
            zielKonto.kontostand = zielKonto.kontostand + betrag;  // Betrag gutschreiben
            System.out.println("Überweisung erfolgreich.");
        } else {
            System.out.println("Fehler: Überweisung abgelehnt – nicht genug Guthaben.");
        }
    }

    /**
     * Schreibt Zinsen auf den Kontostand gut.
     *
     * Der Zinssatz wird in Prozent angegeben (z.B. 2.5 für 2,5 %).
     * Zinsen werden nur bei positivem Kontostand berechnet.
     *
     * @param zinssatzInProzent Jahreszinssatz in Prozent
     */
    public void zinsenGutschreiben(double zinssatzInProzent) {
        if (kontostand > 0) {
            // Zinsbetrag berechnen: Kontostand * Zinssatz / 100
            double zinsbetrag = kontostand * zinssatzInProzent / 100;
            kontostand = kontostand + zinsbetrag;
            System.out.println("Zinsen (" + zinssatzInProzent + " %): +"
                    + zinsbetrag + " Euro auf Konto " + kontonummer);
        } else {
            System.out.println("Keine Zinsen – Kontostand nicht positiv.");
        }
    }

    /**
     * Gibt den aktuellen Kontostand auf der Konsole aus.
     */
    public void kontostandAusgeben() {
        System.out.println("Konto " + kontonummer + " (" + inhaber
                + "): " + kontostand + " Euro");
    }

    // ---------------------------------------------------------------
    // Getter und Setter
    // ---------------------------------------------------------------

    /** Gibt den Kontostand zurück */
    public double getKontostand() {
        return kontostand;
    }

    /** Gibt den Inhabernamen zurück */
    public String getInhaber() {
        return inhaber;
    }

    /** Gibt die Kontonummer zurück */
    public int getKontonummer() {
        return kontonummer;
    }

    /** Setzt einen neuen Inhabernamen */
    public void setInhaber(String neuerName) {
        inhaber = neuerName;
    }

    /** Setzt einen neuen Kontostand direkt (nur für interne Korrekturen) */
    public void setKontostand(double neuerStand) {
        kontostand = neuerStand;
    }

    /** Setzt ein neues Überziehungslimit */
    public void setUeberziehungsLimit(double neuesLimit) {
        ueberziehungsLimit = neuesLimit;
    }

    // ---------------------------------------------------------------
    // Hauptprogramm
    // ---------------------------------------------------------------

    public static void main(String[] args) {

        // =============================================================
        // 1. ZWEI KONTO-OBJEKTE ERSTELLEN (Konstruktor aufrufen)
        // =============================================================

        // Der Konstruktor Konto(nummer, name, startBetrag, ueberziehungsLimit)
        // legt ein neues Konto-Objekt im Speicher an und belegt alle
        // Attribute mit den übergebenen Werten.
        // k1 bekommt die Kontonummer 1001, gehört Anna, hat 1000 Euro
        // Startguthaben und darf bis 500 Euro überzogen werden.
        Konto k1 = new Konto(1001, "Anna",  1000.0, 500.0);

        // k2 bekommt die Kontonummer 1002, gehört Bernd, startet mit
        // 200 Euro und hat ein Überziehungslimit von 100 Euro.
        Konto k2 = new Konto(1002, "Bernd",  200.0, 100.0);

        System.out.println("=== Konten erstellt ===");

        // =============================================================
        // 2. kontostandAusgeben()
        // =============================================================

        // Gibt Kontonummer, Inhabername und aktuellen Kontostand
        // direkt auf der Konsole aus. Gibt nichts zurück (void).
        k1.kontostandAusgeben(); // → Konto 1001 (Anna): 1000.0 Euro
        k2.kontostandAusgeben(); // → Konto 1002 (Bernd): 200.0 Euro

        // =============================================================
        // 3. einzahlen(betrag)
        // =============================================================

        System.out.println("\n=== Einzahlungen ===");

        // Addiert den übergebenen Betrag auf den aktuellen Kontostand.
        // Vorher: k1.kontostand = 1000.0
        // Rechnung: 1000.0 + 500.0 = 1500.0
        // Nachher: k1.kontostand = 1500.0
        k1.einzahlen(500.0);

        // Vorher: k2.kontostand = 200.0
        // Rechnung: 200.0 + 150.0 = 350.0
        // Nachher: k2.kontostand = 350.0
        k2.einzahlen(150.0);

        // Negativer Betrag wird abgelehnt – die Methode gibt eine
        // Fehlermeldung aus und ändert den Kontostand nicht.
        k1.einzahlen(-100.0); // → Fehler: Einzahlungsbetrag muss positiv sein.

        k1.kontostandAusgeben(); // → 1500.0 Euro
        k2.kontostandAusgeben(); // →  350.0 Euro

        // =============================================================
        // 4. abheben(betrag)
        // =============================================================

        System.out.println("\n=== Abhebungen ===");

        // Zieht den übergebenen Betrag vom Kontostand ab, sofern das
        // Überziehungslimit nicht überschritten wird.
        // Vorher: k2.kontostand = 350.0
        // Rechnung: 350.0 - 100.0 = 250.0
        // Nachher: k2.kontostand = 250.0
        k2.abheben(100.0);

        // Abhebung wird abgelehnt: 250.0 - 400.0 = -150.0
        // Das liegt unter dem Limit von -100.0 → Fehlermeldung.
        k2.abheben(400.0); // → Fehler: Überziehungslimit würde überschritten.

        k2.kontostandAusgeben(); // → 250.0 Euro (unverändert)

        // =============================================================
        // 5. ueberweisen(betrag, zielKonto)
        // =============================================================

        System.out.println("\n=== Überweisung ===");

        // Zieht den Betrag vom sendenden Konto ab und schreibt ihn
        // dem Zielkonto gut – nur wenn die Abhebung möglich ist.
        // Vorher: k1 = 1500.0 Euro, k2 = 250.0 Euro
        // Nachher: k1 = 1500.0 - 300.0 = 1200.0 Euro
        //          k2 =  250.0 + 300.0 =  550.0 Euro
        k1.ueberweisen(300.0, k2);

        k1.kontostandAusgeben(); // → 1200.0 Euro
        k2.kontostandAusgeben(); // →  550.0 Euro

        // =============================================================
        // 6. zinsenGutschreiben(zinssatzInProzent)
        // =============================================================

        System.out.println("\n=== Zinsen ===");

        // Berechnet den Zinsbetrag (Kontostand * Zinssatz / 100)
        // und addiert ihn zum Kontostand.
        // k1: 1200.0 * 2.5 / 100 = 30.0 Euro Zinsen
        // Nachher: k1.kontostand = 1200.0 + 30.0 = 1230.0 Euro
        k1.zinsenGutschreiben(2.5);

        // k2: 550.0 * 2.5 / 100 = 13.75 Euro Zinsen
        // Nachher: k2.kontostand = 550.0 + 13.75 = 563.75 Euro
        k2.zinsenGutschreiben(2.5);

        // =============================================================
        // 7. GETTER – Werte auslesen
        // =============================================================

        System.out.println("\n=== Getter ===");

        // getKontostand() gibt den aktuellen Kontostand als double zurück.
        // Der Rückgabewert wird hier direkt in println() verwendet.
        System.out.println("Kontostand Anna:  " + k1.getKontostand() + " Euro");
        System.out.println("Kontostand Bernd: " + k2.getKontostand() + " Euro");

        // getInhaber() gibt den Inhabernamen als String zurück.
        System.out.println("Inhaber k1: " + k1.getInhaber());

        // getKontonummer() gibt die Kontonummer als int zurück.
        System.out.println("Kontonummer k2: " + k2.getKontonummer());

        // =============================================================
        // 8. SETTER – Werte verändern
        // =============================================================

        System.out.println("\n=== Setter ===");

        // setInhaber() ersetzt den gespeicherten Inhabernamen
        // durch den neu übergebenen Namen.
        // Vorher: k1.inhaber = "Anna"
        // Nachher: k1.inhaber = "Anna Müller"
        k1.setInhaber("Anna Müller");
        System.out.println("Neuer Inhabername k1: " + k1.getInhaber());

        // setKontostand() setzt den Kontostand direkt auf einen neuen Wert,
        // ohne Einzahlung oder Abhebung zu durchlaufen.
        // Vorher: k2.kontostand = 563.75
        // Nachher: k2.kontostand = 400.0
        k2.setKontostand(400.0);
        System.out.println("Neuer Kontostand k2: " + k2.getKontostand() + " Euro");

        // setUeberziehungsLimit() ändert den maximal erlaubten
        // Negativbetrag des Kontos.
        // Vorher: k2.ueberziehungsLimit = 100.0
        // Nachher: k2.ueberziehungsLimit = 300.0
        k2.setUeberziehungsLimit(300.0);
        System.out.println("Neues Überziehungslimit k2: 300.0 Euro");

        // =============================================================
        // 9. ABSCHLIESSENDE ÜBERSICHT
        // =============================================================

        System.out.println("\n=== Endstand ===");
        k1.kontostandAusgeben();
        k2.kontostandAusgeben();
    }
}
