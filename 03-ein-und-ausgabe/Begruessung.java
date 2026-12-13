import java.util.Scanner;

public class Begruessung {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Wie heisst du? ");
        String name = scanner.nextLine();
        System.out.print("Wie alt bist du? ");
        String eingabe = scanner.nextLine();
        scanner.close(); // Wichtig: Scanner nach der Benutzung immer schließen, weil sonst Ressourcen nicht freigegeben werden.

        // Aus einer Zeile Text wird eine ganze Zahl.
        int alter = Integer.parseInt(eingabe);
        System.out.println("Hallo " + name + "!");
        System.out.println("Naechstes Jahr bist du " + (alter + 1) + ".");

    }
}
