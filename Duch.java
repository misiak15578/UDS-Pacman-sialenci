
import fri.shapesge.Kruh;

public class Duch {
    private int riadok;
    private int stlpec;

    private final Kruh obrazok;

    public Duch(int riadok, int stlpec) {
        this.riadok = riadok;
        this.stlpec = stlpec;

        int x = stlpec * 30 + 3;
        int y = riadok * 30 + 3;

        this.obrazok = new Kruh(x, y);
        this.obrazok.zmenPriemer(24);
        this.obrazok.zmenFarbu("red");
        this.obrazok.zobraz();
    }

    public int getRiadok() {
        return this.riadok;
    }

    public int getStlpec() {
        return this.stlpec;
    }
}
