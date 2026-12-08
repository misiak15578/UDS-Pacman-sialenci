
import fri.shapesge.Kruh;

public class Pacman {
    private static final int VELKOST_POLICKA = 30;

    private int riadok;
    private int stlpec;

    private final Kruh obrazok;

    public Pacman(int riadok, int stlpec) {
        this.riadok = riadok;
        this.stlpec = stlpec;

        int x = stlpec * VELKOST_POLICKA + 3;
        int y = riadok * VELKOST_POLICKA + 3;

        this.obrazok = new Kruh(x, y);
        this.obrazok.zmenPriemer(24);
        this.obrazok.zmenFarbu("yellow");
        this.obrazok.zobraz();
    }

    public void pohyb(int zmenaRiadka, int zmenaStlpca) {
        this.riadok += zmenaRiadka;
        this.stlpec += zmenaStlpca;

        int x = this.stlpec * VELKOST_POLICKA + 3;
        int y = this.riadok * VELKOST_POLICKA + 3;

        this.obrazok.zmenPolohu(x, y);
    }

    public int getRiadok() {
        return this.riadok;
    }

    public int getStlpec() {
        return this.stlpec;
    }
}
