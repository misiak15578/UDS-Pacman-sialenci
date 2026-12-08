import fri.shapesge.Manazer;

public class Hra {
    private final Manazer manazer;
    private final Bludisko bludisko;
    private final Pacman pacman;
    private final Duch[] duchovia;

    private int smerRiadok;
    private int smerStlpec;
    private int pocitadloDuchov;

    private boolean koniecHry;

    public Hra() {
        this.manazer = new Manazer();
        this.bludisko = new Bludisko();

        this.pacman = new Pacman(
            this.bludisko.getPacmanRiadok(),
            this.bludisko.getPacmanStlpec()
        );

        String[] farby = {"red"};

        this.duchovia = new Duch[
            this.bludisko.getPocetDuchov()
        ];

        for (int i = 0; i < this.duchovia.length; i++) {
            this.duchovia[i] = new Duch(
                this.bludisko.getDuchRiadok(i),
                this.bludisko.getDuchStlpec(i),
                farby[i % farby.length]
            );
        }

        this.restartujStav();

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

    public void animacia() {
        if (!this.koniecHry) {
            this.pacman.animuj();
        }
    }

    public void tik() {
        if (this.koniecHry) {
            return;
        }

        this.pohybPacmana();

        if (this.skontrolujKoliziu()) {
            return;
        }

        this.pocitadloDuchov++;

        if (this.pocitadloDuchov >= 2) {
            this.pocitadloDuchov = 0;

            for (Duch duch : this.duchovia) {
                duch.pohyb(this.bludisko);

                if (this.skontrolujKoliziu()) {
                    return;
                }
            }
        }

        if (this.bludisko.getPocetBodiek() == 0) {
            this.koniecHry = true;
            System.out.println("HRA DOKONCENA! VYHRAL SI!");
        }
    }

    private void pohybPacmana() {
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

            this.bludisko.zoberBodku(
                novyRiadok,
                novyStlpec
            );
        } else {
            this.smerRiadok = 0;
            this.smerStlpec = 0;
        }
    }

    private boolean skontrolujKoliziu() {
        for (Duch duch : this.duchovia) {
            if (this.pacman.getRiadok() == duch.getRiadok() &&
                this.pacman.getStlpec() == duch.getStlpec()) {

                this.koniecHry = true;
                System.out.println("KONIEC HRY! ZJEDOL TA DUCH!");
                return true;
            }
        }

        return false;
    }

    public void restart() {
        this.bludisko.reset();

        this.pacman.reset(
            this.bludisko.getPacmanRiadok(),
            this.bludisko.getPacmanStlpec()
        );

        for (Duch duch : this.duchovia) {
            duch.reset();
        }

        this.restartujStav();

        System.out.println("HRA BOLA RESTARTOVANA!");
    }

    private void restartujStav() {
        this.smerRiadok = 0;
        this.smerStlpec = 0;
        this.pocitadloDuchov = 0;
        this.koniecHry = false;
    }
}