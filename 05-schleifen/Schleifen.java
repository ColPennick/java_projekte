public class Schleifen {
    public static void main(String[] args) {
        // Addiert 1, 2 und 3 nacheinander.
        int summe = 0;
        for (int zahl = 1; zahl <= 3; zahl++) {
            summe = summe + zahl;
            System.out.println("Zahl: " + zahl);
        }
        System.out.println("Summe: " + summe);

        int rest = 2;
        while (rest > 0) {
            System.out.println("Rest: " + rest);
            rest--;
        }
    }
}
