import java.util.ArrayList;
import java.util.Scanner;

public class Lernstand {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> noten = new ArrayList<Integer>();

        System.out.println("Noten von 1 bis 6 eingeben, 0 beendet.");
        while (scanner.hasNextLine()) {
            String eingabe = scanner.nextLine().trim();
            int note;
            try {
                note = Integer.parseInt(eingabe);
            } catch (NumberFormatException fehler) {
                System.out.println("Bitte eine ganze Zahl eingeben.");
                continue;
            } 

            if (note == 0) {
                break;
            }
            if (note < 1 || note > 6) {
                System.out.println("Nur Noten von 1 bis 6 sind erlaubt.");
                continue;
            }
            noten.add(note);
        } 
        scanner.close(); // Scanner nach der Benutzung immer schließen, um Ressourcen freizugeben :) 

        auswerten(noten);
    }

    static void auswerten(ArrayList<Integer> noten) {
        if (noten.isEmpty()) {
            System.out.println("Keine Noten vorhanden.");
            return;
        }

        long summe = 0;
        for (int note : noten) {
            summe = summe + note;
        }
        // Die Umwandlung erlaubt ein Ergebnis mit Nachkommaanteil.
        double durchschnitt = summe / (double) noten.size();
        System.out.println("Anzahl: " + noten.size());
        System.out.println("Durchschnitt: " + durchschnitt);
    }
}
