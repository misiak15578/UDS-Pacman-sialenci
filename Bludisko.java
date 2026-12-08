
import fri.shapesge.Obdlznik;

public class Bludisko {
    private static final int VELKOST_POLICKA = 30;

    private String[] mapa = {
        "#####################",
        "#.........#.........#",
        "#.###.###.#.###.###.#",
        "#.###.###.#.###.###.#",
        "#...................#",
        "#.###.#.#####.#.###.#",
        "#.....#...#...#.....#",
        "#####.### # ###.#####",
        "#.........#.........#",
        "#.###.###.#.###.###.#",
        "#...#...........#...#",
        "###.#.#.#####.#.#.###",
        "#.....#...#...#.....#",
        "#.########.########.#",
        "#####################"
    };

    private Obdlznik[][] steny;
    private Bodka[][] bodky;

    public Bludisko() {
        this.steny = new Obdlznik[mapa.length][mapa[0].length()];
        this.bodky = new Bodka[mapa.length][mapa[0].length()];

        this.vykresli();
    }

    private void vykresli() {
        for (int r = 0; r < mapa.length; r++) {
            for (int s = 0; s < mapa[r].length(); s++) {

                int x = s * VELKOST_POLICKA;
                int y = r * VELKOST_POLICKA;

                if (mapa[r].charAt(s) == '#') {
                    this.steny[r][s] = new Obdlznik(x, y);
                    this.steny[r][s].zmenStrany(30, 30);
                    this.steny[r][s].zmenFarbu("#1919FF");
                    this.steny[r][s].zobraz();
                }

                if (mapa[r].charAt(s) == '.') {
                    this.bodky[r][s] =
                        new Bodka(x + 12, y + 12);
                }
            }
        }
    }

    public boolean jeStena(int r, int s) {
        if (r < 0 || r >= mapa.length) {
            return true;
        }

        if (s < 0 || s >= mapa[0].length()) {
            return true;
        }

        return mapa[r].charAt(s) == '#';
    }

    public void zoberBodku(int r, int s) {
        if (r >= 0 && r < mapa.length &&
            s >= 0 && s < mapa[0].length()) {

            if (this.bodky[r][s] != null) {
                this.bodky[r][s].zjedz();
            }
        }
    }
}
