
import fri.shapesge.Manazer;

public class Hra {
    private final Manazer manazer;
    private final Bludisko bludisko;
    private final Pacman pacman;

    private int smerRiadok;
    private int smerStlpec;

    public Hra() {
        this.manazer = new Manazer();
        this.bludisko = new Bludisko();

        this.pacman = new Pacman(1, 1);

        this.smerRiadok = 0;
        this.smerStlpec = 0;

        this.bludisko.zoberBodku(1, 1);

        this.manazer.spravujObjekt(this);
    }

    public void hore() {
        this.smerRiadok = -1;
        this.smerStlpec = 0;
    }

    public void dole() {
        this.smerRiadok = 1;
        this.smerStlpec = 0;
    }

    public void vlavo() {
        this.smerRiadok = 0;
        this.smerStlpec = -1;
    }

    public void vpravo() {
        this.smerRiadok = 0;
        this.smerStlpec = 1;
    }

    public void tik() {
        if (this.smerRiadok == 0 &&
            this.smerStlpec == 0) {
            return;
        }

        int novyRiadok =
            this.pacman.getRiadok() + this.smerRiadok;

        int novyStlpec =
            this.pacman.getStlpec() + this.smerStlpec;

        if (!this.bludisko.jeStena(novyRiadok, novyStlpec)) {
            this.pacman.pohyb(
                this.smerRiadok,
                this.smerStlpec
            );

            this.bludisko.zoberBodku(novyRiadok, novyStlpec);
        } else {
            this.smerRiadok = 0;
            this.smerStlpec = 0;
        }
    }
}
