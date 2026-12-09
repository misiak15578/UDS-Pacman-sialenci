import fri.shapesge.Kruh;

public class Bodka {
    private final Kruh kruh;
    private boolean viditelna;

    public Bodka(int x, int y) {
        this.kruh = new Kruh(x, y);
        this.kruh.zmenPriemer(6);
        this.kruh.zmenFarbu("white");
        this.kruh.zobraz();

        this.viditelna = true;
    }

    public void zjedz() {
        if (this.viditelna) {
            this.kruh.skry();
            this.viditelna = false;
        }
    }

    public void reset() {
        if (!this.viditelna) {
            this.kruh.zobraz();
            this.viditelna = true;
        }
    }

    public boolean jeViditelna() {
        return this.viditelna;
    }
}