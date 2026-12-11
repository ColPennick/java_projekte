import java.util.Scanner;

public class EingabePruefen {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Gib eine ganze Zahl ein: ");
        if (!scanner.hasNextLine()) {
            System.out.println("Keine Eingabe vorhanden.");
            return;
        }

        String eingabe = scanner.nextLine();
        try {
            int zahl = Integer.parseInt(eingabe);
            System.out.println("Deine Zahl: " + zahl);
        } catch (NumberFormatException fehler) {
            // Hier behandeln wir nur die fehlgeschlagene Umwandlung.
            System.out.println("Bitte eine ganze Zahl eingeben.");
        }
    }
}
