/**
 * Die Klasse Bank verwaltet mehrere Konto-Objekte.
 *
 * Sie kann Konten erstellen, suchen und anzeigen.
 * Die main-Methode demonstriert die Zusammenarbeit von Bank und Konto.
 */

// ArrayList wird benötigt, um eine variable Anzahl von Konten zu speichern
import java.util.ArrayList;

public class Bank {

    // ---------------------------------------------------------------
    // Attribute
    // ---------------------------------------------------------------

    /** Name der Bank */
    String bankName;






















































    

    /**
     * Liste aller verwalteten Konten.
     * ArrayList kann dynamisch wachsen – anders als ein normales Array
     * muss die Größe nicht vorher festgelegt werden.
     */
    ArrayList<Konto> kontenListe;

    /**
     * Zähler für die nächste zu vergebende Kontonummer.
     * Startet bei 1001 und wird bei jeder Kontoerstellung um 1 erhöht.
     */
    int naechsteKontonummer;

    // ---------------------------------------------------------------
    // Konstruktor
    // ---------------------------------------------------------------

    /**
     * Erstellt eine neue Bank mit leerem Kontenbestand.
     *
     * @param name Name der Bank
     */
    public Bank(String name) {
        bankName          = name;
        kontenListe       = new ArrayList<Konto>();
        naechsteKontonummer = 1001;  // Kontonummern starten bei 1001
    }

    // ---------------------------------------------------------------
    // Methoden
    // ---------------------------------------------------------------

    /**
     * Erstellt ein neues Konto und fügt es der Kontenliste hinzu.
     *
     * Die Kontonummer wird automatisch vergeben.
     *
     * @param inhaber     Name des Kontoinhabers
     * @param startBetrag Startguthaben in Euro
     * @param limit       Überziehungslimit in Euro
     * @return Das neu erstellte Konto-Objekt
     */
    public Konto kontoEroeffnen(String inhaber, double startBetrag, double limit) {
        // Neues Konto-Objekt erstellen
        Konto neuesKonto = new Konto(naechsteKontonummer, inhaber, startBetrag, limit);

        // Konto zur Liste hinzufügen
        kontenListe.add(neuesKonto);

        // Kontonummer für das nächste Konto erhöhen
        naechsteKontonummer++;

        System.out.println("Konto eröffnet für: " + inhaber
                + " (Nr. " + neuesKonto.getKontonummer() + ")");

        return neuesKonto;
    }

    /**
     * Sucht ein Konto anhand der Kontonummer.
     *
     * Durchläuft alle Konten in der Liste und vergleicht die Nummern.
     * Gibt null zurück, wenn kein passendes Konto gefunden wurde.
     *
     * @param nummer Die gesuchte Kontonummer
     * @return Das gefundene Konto oder null
     */
    public Konto kontoSuchen(int nummer) {
        // for-each-Schleife: geht jedes Konto in der Liste durch
        for (Konto k : kontenListe) {
            if (k.getKontonummer() == nummer) {
                return k;  // Konto gefunden → sofort zurückgeben
            }
        }
        // Kein Konto mit dieser Nummer gefunden
        System.out.println("Kein Konto mit Nummer " + nummer + " gefunden.");
        return null;
    }

    /**
     * Zeigt alle Konten der Bank mit ihrem aktuellen Stand an.
     */
    public void alleKontenAnzeigen() {
        System.out.println("\n=== Kontenübersicht: " + bankName + " ===");

        if (kontenListe.isEmpty()) {
            System.out.println("Keine Konten vorhanden.");
        } else {
            // Index-Schleife: gibt jedes Konto nummeriert aus
            for (int i = 0; i < kontenListe.size(); i++) {
                kontenListe.get(i).kontostandAusgeben();
            }
        }

        System.out.println("==============================\n");
    }

    /**
     * Berechnet das Gesamtguthaben aller Konten in der Bank.
     *
     * @return Summe aller Kontostände in Euro
     */
    public double gesamtguthabenBerechnen() {
        double summe = 0;

        for (Konto k : kontenListe) {
            summe = summe + k.getKontostand();
        }

        return summe;
    }

    // ---------------------------------------------------------------
    // main-Methode – Programmeinstieg und Demonstration
    // ---------------------------------------------------------------

    /**
     * Hauptmethode: Hier startet das Programm.
     * Sie zeigt, wie Bank und Konto zusammenarbeiten.
     */
    public static void main(String[] args) {

        // === 1. Bank erstellen ===
        Bank meineBankBank = new Bank("Musterbank AG");
        System.out.println("Bank gegründet: " + meineBankBank.bankName + "\n");

        // === 2. Konten eröffnen ===
        // kontoEroeffnen(Inhaber, Startguthaben, Überziehungslimit)
        Konto anna  = meineBankBank.kontoEroeffnen("Anna",  1000.0, 500.0);
        Konto bernd = meineBankBank.kontoEroeffnen("Bernd",  200.0, 100.0);
        Konto clara = meineBankBank.kontoEroeffnen("Clara",    0.0, 250.0);

        // === 3. Kontenübersicht ausgeben ===
        meineBankBank.alleKontenAnzeigen();

        // === 4. Einzahlungen ===
        System.out.println("--- Einzahlungen ---");
        anna.einzahlen(500.0);   // Anna zahlt 500 Euro ein  → 1500 Euro
        clara.einzahlen(300.0);  // Clara zahlt 300 Euro ein →  300 Euro

        // === 5. Abhebungen ===
        System.out.println("\n--- Abhebungen ---");
        bernd.abheben(50.0);    // Bernd hebt 50 Euro ab     →  150 Euro
        bernd.abheben(300.0);   // Wird abgelehnt (150 - 300 = -150 < -100 Limit)

        // === 6. Überweisung ===
        System.out.println("\n--- Überweisung ---");
        // Anna überweist 200 Euro an Bernd
        anna.ueberweisen(200.0, bernd);  // Anna: 1300, Bernd: 350

        // === 7. Zinsen gutschreiben ===
        System.out.println("\n--- Zinsen (2,5 %) ---");
        anna.zinsenGutschreiben(2.5);   // 2,5 % von 1300 = 32,50 Euro
        bernd.zinsenGutschreiben(2.5);  // 2,5 % von 350  =  8,75 Euro
        clara.zinsenGutschreiben(2.5);  // 2,5 % von 300  =  7,50 Euro

        // === 8. Konto über Nummer suchen ===
        System.out.println("\n--- Kontosuche ---");
        Konto gefunden = meineBankBank.kontoSuchen(1002); // sucht Bernds Konto
        if (gefunden != null) {
            System.out.println("Gefunden: " + gefunden.getInhaber());
            gefunden.kontostandAusgeben();
        }

        // === 9. Abschließende Kontenübersicht ===
        meineBankBank.alleKontenAnzeigen();

        // === 10. Gesamtguthaben ===
        System.out.println("Gesamtguthaben der Bank: "
                + meineBankBank.gesamtguthabenBerechnen() + " Euro");
    }
}
