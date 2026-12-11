public class Methoden {
    public static void main(String[] args) {
        begruessen("Mira");
        int ergebnis = verdoppeln(4);
        System.out.println("Ergebnis: " + ergebnis);
    }

    static void begruessen(String name) {
        System.out.println("Hallo " + name + "!");
    }

    static int verdoppeln(int zahl) {
        // Der berechnete Wert geht zur aufrufenden Stelle zurueck.
        return zahl * 2;
    }
}
