import fri.shapesge.Obrazok;

public class Pacman {
    private int x;
    private int y;
    private Smer smer;

    private Bludisko bludisko;
    private Obrazok[] obrazky;
    private int snimka;

    public Pacman(Bludisko bludisko, int x, int y) {
        this.bludisko = bludisko;

        // 9 obrazkov na animaciu otvarania ust
        this.obrazky = new Obrazok[9];
        for (int i = 0; i < 9; i++) {
            this.obrazky[i] = new Obrazok("pics/pacman_" + i + ".png", 0, 0);
        }

        this.reset(x, y);
    }

    public void zmenSmer(Smer smer) {
        this.smer = smer;
    }

    public void pohyb() {
        if (this.smer == null) {
            return;
        }

        int noveX = this.x + this.smer.getDx();
        int noveY = this.y + this.smer.getDy();

        if (this.bludisko.jeStena(noveX, noveY)) {
            this.smer = null; // narazil do steny, zastavi sa
        } else {
            this.x = noveX;
            this.y = noveY;
            this.prekresli();
        }
    }

    public void zjedzBodku() {
        this.bludisko.zjedzBodku(this.x, this.y);
    }

    public void animuj() {
        this.obrazky[this.snimka].skry();
        this.snimka++;
        if (this.snimka >= 9) {
            this.snimka = 0;
        }
        this.obrazky[this.snimka].zobraz();
    }

    public void reset(int x, int y) {
        this.x = x;
        this.y = y;
        this.smer = null;
        this.prekresli();

        for (int i = 0; i < 9; i++) {
            this.obrazky[i].skry();
        }
        this.snimka = 0;
        this.obrazky[0].zobraz();
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    private void prekresli() {
        for (int i = 0; i < 9; i++) {
            this.obrazky[i].zmenPolohu(this.x * Bludisko.VELKOST_POLICKA, this.y * Bludisko.VELKOST_POLICKA);
        }
    }
}
