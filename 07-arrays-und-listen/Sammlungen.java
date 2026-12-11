import java.util.ArrayList;

public class Sammlungen {
    public static void main(String[] args) {
        int[] punkte = {10, 20, 30};
        int summe = 0;
        for (int i = 0; i < punkte.length; i++) {
            summe = summe + punkte[i];
        }
        System.out.println("Punktesumme: " + summe);

        ArrayList<String> namen = new ArrayList<String>();
        namen.add("Mira");
        namen.add("Ali");
        System.out.println("Anzahl: " + namen.size());
        // Jeder Name wird einmal ausgegeben.
        for (String name : namen) {
            System.out.println(name);
        }
    }
}
