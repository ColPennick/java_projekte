import java.util.Scanner;

public class EingabePruefen {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Wichtig: Scanner nach der Benutzung immer schließen, weil sonst Ressourcen nicht freigegeben werden.
        System.out.print("Gib eine ganze Zahl ein: ");
        if (!scanner.hasNextLine()) {
            System.out.println("Keine Eingabe vorhanden.");
            scanner.close(); // vor Rückgabe schließen, um Ressourcen freizugeben.
            return;
        }

        String eingabe = scanner.nextLine();
        try {
            int zahl = Integer.parseInt(eingabe);
            System.out.println("Deine Zahl: " + zahl);
        } catch (NumberFormatException fehler) {
            // Hier behandeln wir nur die fehlgeschlagene Umwandlung.
            System.out.println("Bitte eine ganze Zahl eingeben.");
        } finally {
            scanner.close(); // finally-Block: Scanner nach der Benutzung immer schließen, um Ressourcen freizugeben.
        }   
    }
}
