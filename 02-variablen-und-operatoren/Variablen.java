public class Variablen {
    public static void main(String[] args) {
        String name = "Mira";
        int alter = 25;
        alter = alter + 1;

        System.out.println(name + " ist " + alter + " Jahre alt.");
        System.out.println("Ganze Division: " + (7 / 2));
        System.out.println("Kommazahl: " + (7.0 / 2));
        System.out.println("Rest: " + (7 % 2));

        // Der Vergleich ergibt entweder true oder false.
        boolean volljaehrig = alter >= 18;
        System.out.println("Volljaehrig: " + volljaehrig);
    }
}
