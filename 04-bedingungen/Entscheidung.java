public class Entscheidung {
    public static void main(String[] args) {
        int alter = 18;
        boolean hatTicket = true;

        // Nur wenn beides zutrifft, wird der erste Zweig ausgefuehrt.
        if (alter >= 18 && hatTicket) {
            System.out.println("Zutritt erlaubt");
        } else {
            System.out.println("Kein Zutritt");
        }
    }
}
