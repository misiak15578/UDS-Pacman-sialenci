import fri.shapesge.Obdlznik;

public class Bludisko {
    private static final int VELKOST_POLICKA = 30;

    private final String[] mapa = {
        "####################",
        "#....#........#....#",
        "#.##.#.######.#.##.#",
        "#.#..............#.#",
        "#.#.##.##xx##.##.#.#",
        "#......#DxxD#......#",
        "#.#.##.######.##.#.#",
        "#.#..............#.#",
        "#.##.#.######.#.##.#",
        "#....#....P...#....#",
        "####################"
    };

    private Obdlznik[][] steny;
    private Bodka[][] bodky;
    private int pocetBodiek;

    public Bludisko() {
        this.steny = new Obdlznik[mapa.length][mapa[0].length()];
        this.bodky = new Bodka[mapa.length][mapa[0].length()];

        this.vykresli();
    }

    private void vykresli() {
        this.pocetBodiek = 0;

        for (int r = 0; r < mapa.length; r++) {
            for (int s = 0; s < mapa[r].length(); s++) {
                int x = s * VELKOST_POLICKA;
                int y = r * VELKOST_POLICKA;

                char znak = mapa[r].charAt(s);

                if (znak == '#') {
                    this.steny[r][s] = new Obdlznik(x, y);
                    this.steny[r][s].zmenStrany(30, 30);
                    this.steny[r][s].zmenFarbu("blue");
                    this.steny[r][s].zobraz();
                }

                if (znak == '.') {
                    this.bodky[r][s] = new Bodka(x + 12, y + 12);
                    this.pocetBodiek++;
                }
            }
        }
    }

    public boolean jeStena(int r, int s) {
        if (r < 0 || r >= mapa.length ||
            s < 0 || s >= mapa[0].length()) {
            return true;
        }

        return mapa[r].charAt(s) == '#';
    }

    public void zoberBodku(int r, int s) {
        if (r >= 0 && r < mapa.length &&
            s >= 0 && s < mapa[0].length()) {

            if (this.bodky[r][s] != null &&
                this.bodky[r][s].jeViditelna()) {

                this.bodky[r][s].zjedz();
                this.pocetBodiek--;
            }
        }
    }

    public int getPocetBodiek() {
        return this.pocetBodiek;
    }

    public void reset() {
        this.pocetBodiek = 0;

        for (int r = 0; r < mapa.length; r++) {
            for (int s = 0; s < mapa[r].length(); s++) {
                if (this.bodky[r][s] != null) {
                    this.bodky[r][s].reset();
                    this.pocetBodiek++;
                }
            }
        }
    }

    public int getPacmanRiadok() {
        for (int r = 0; r < mapa.length; r++) {
            for (int s = 0; s < mapa[r].length(); s++) {
                if (mapa[r].charAt(s) == 'P') {
                    return r;
                }
            }
        }
        return 9;
    }

    public int getPacmanStlpec() {
        for (int r = 0; r < mapa.length; r++) {
            for (int s = 0; s < mapa[r].length(); s++) {
                if (mapa[r].charAt(s) == 'P') {
                    return s;
                }
            }
        }
        return 10;
    }

    public int getPocetDuchov() {
        int pocet = 0;

        for (int r = 0; r < mapa.length; r++) {
            for (int s = 0; s < mapa[r].length(); s++) {
                if (mapa[r].charAt(s) == 'D') {
                    pocet++;
                }
            }
        }

        return pocet;
    }

    public int getDuchRiadok(int cislo) {
        int pocet = 0;

        for (int r = 0; r < mapa.length; r++) {
            for (int s = 0; s < mapa[r].length(); s++) {
                if (mapa[r].charAt(s) == 'D') {
                    if (pocet == cislo) {
                        return r;
                    }
                    pocet++;
                }
            }
        }

        return -1;
    }

    public int getDuchStlpec(int cislo) {
        int pocet = 0;

        for (int r = 0; r < mapa.length; r++) {
            for (int s = 0; s < mapa[r].length(); s++) {
                if (mapa[r].charAt(s) == 'D') {
                    if (pocet == cislo) {
                        return s;
                    }
                    pocet++;
                }
            }
        }

        return -1;
    }
}