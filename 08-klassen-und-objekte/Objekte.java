public class Objekte {
    public static void main(String[] args) {
        Konto erstesKonto = new Konto();
        Konto zweitesKonto = new Konto();
        erstesKonto.einzahlen(250);
        zweitesKonto.einzahlen(100);

        System.out.println("Erstes Konto: " + erstesKonto.gibGuthabenCent());
        System.out.println("Zweites Konto: " + zweitesKonto.gibGuthabenCent());
        System.out.println("Negative Einzahlung: " + erstesKonto.einzahlen(-10));
    }
}

class Konto {
    private int guthabenCent;

    Konto() {
        this.guthabenCent = 0;
    }

    boolean einzahlen(int betragCent) {
        if (betragCent <= 0 || betragCent > Integer.MAX_VALUE - guthabenCent) {
            return false;
        }
        // Nur gueltige Einzahlungen veraendern dieses Konto.
        guthabenCent = guthabenCent + betragCent;
        return true;
    }

    int gibGuthabenCent() {
        return guthabenCent;
    }
}
