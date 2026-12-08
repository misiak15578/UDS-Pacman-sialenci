import fri.shapesge.Obrazok;

public class Pacman {
    private static final int VELKOST_POLICKA = 30;
    private static final int POCET_SNIMOK = 9;

    private int riadok;
    private int stlpec;
    private int snimka;

    private final Obrazok[] obrazky;

    public Pacman(int riadok, int stlpec) {
        this.riadok = riadok;
        this.stlpec = stlpec;
        this.snimka = 0;

        this.obrazky = new Obrazok[POCET_SNIMOK];

        int x = stlpec * VELKOST_POLICKA;
        int y = riadok * VELKOST_POLICKA;

        for (int i = 0; i < POCET_SNIMOK; i++) {
            this.obrazky[i] = new Obrazok(
                "pics/pacman_" + i + ".png", x, y
            );

            if (i == 0) {
                this.obrazky[i].zobraz();
            } else {
                this.obrazky[i].skry();
            }
        }
    }

    public void pohyb(int zmenaRiadka, int zmenaStlpca) {
        this.riadok += zmenaRiadka;
        this.stlpec += zmenaStlpca;

        int x = this.stlpec * VELKOST_POLICKA;
        int y = this.riadok * VELKOST_POLICKA;

        for (Obrazok obrazok : this.obrazky) {
            obrazok.zmenPolohu(x, y);
        }
    }

    public void animuj() {
        this.obrazky[this.snimka].skry();

        this.snimka++;

        if (this.snimka >= POCET_SNIMOK) {
            this.snimka = 0;
        }

        this.obrazky[this.snimka].zobraz();
    }

    public void reset(int riadok, int stlpec) {
        this.riadok = riadok;
        this.stlpec = stlpec;

        int x = stlpec * VELKOST_POLICKA;
        int y = riadok * VELKOST_POLICKA;

        for (int i = 0; i < POCET_SNIMOK; i++) {
            this.obrazky[i].zmenPolohu(x, y);
            this.obrazky[i].skry();
        }

        this.snimka = 0;
        this.obrazky[0].zobraz();
    }

    public int getRiadok() {
        return this.riadok;
    }

    public int getStlpec() {
        return this.stlpec;
    }
}