import fri.shapesge.Obdlznik;
 
public class Bludisko {
    public static final int VELKOST_POLICKA = 30;
 
    // hodnoty v mape
    private static final int PRAZDNE = 0;
    private static final int STENA = 1;
    private static final int BODKA = 2;
 
    // # stena, . bodka, P Pac-Man, D duch, x prazdne
    private String[] rozlozenie = {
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
 
    private int[][] mapa;
    private Bodka[][] bodky;
    private int pocetBodiek;
 
    private int pacmanX;
    private int pacmanY;
 
    private int[] duchoviaX;
    private int[] duchoviaY;
    private int pocetDuchov;
 
    public Bludisko() {
        this.nacitajMapu();
    }
 
    public void nacitajMapu() {
        int vyska = this.rozlozenie.length;
        int sirka = this.rozlozenie[0].length();
 
        this.mapa = new int[vyska][sirka];
        this.bodky = new Bodka[vyska][sirka];
        this.duchoviaX = new int[10];
        this.duchoviaY = new int[10];
        this.pocetBodiek = 0;
        this.pocetDuchov = 0;
 
        for (int y = 0; y < vyska; y++) {
            for (int x = 0; x < sirka; x++) {
                char znak = this.rozlozenie[y].charAt(x);
 
                if (znak == '#') {
                    this.mapa[y][x] = STENA;
                    Obdlznik stena = new Obdlznik(x * VELKOST_POLICKA, y * VELKOST_POLICKA);
                    stena.zmenStrany(VELKOST_POLICKA, VELKOST_POLICKA);
                    stena.zmenFarbu("blue");
                    stena.zobraz();
                } else if (znak == '.') {
                    this.mapa[y][x] = BODKA;
                    this.bodky[y][x] = new Bodka(x * VELKOST_POLICKA + 12, y * VELKOST_POLICKA + 12);
                    this.pocetBodiek++;
                } else if (znak == 'P') {
                    this.mapa[y][x] = PRAZDNE;
                    this.pacmanX = x;
                    this.pacmanY = y;
                } else if (znak == 'D') {
                    this.mapa[y][x] = PRAZDNE;
                    this.duchoviaX[this.pocetDuchov] = x;
                    this.duchoviaY[this.pocetDuchov] = y;
                    this.pocetDuchov++;
                } else {
                    this.mapa[y][x] = PRAZDNE;
                }
            }
        }
    }
 
    public boolean jeStena(int x, int y) {
        // mimo mapy sa tiez neda ist
        if (y < 0 || y >= this.mapa.length || x < 0 || x >= this.mapa[0].length) {
            return true;
        }
        return this.mapa[y][x] == STENA;
    }
 
    public boolean suBodky() {
        return this.pocetBodiek > 0;
    }
 
    public void zjedzBodku(int x, int y) {
        if (this.bodky[y][x] != null) {
            if (this.bodky[y][x].zjedz()) {
                this.pocetBodiek--;
            }
        }
    }
 
    public int getPocetBodiek() {
        return this.pocetBodiek;
    }
 
    // pri novej hre zobrazi vsetky bodky znova
    public void obnovBodky() {
        this.pocetBodiek = 0;
        for (int y = 0; y < this.bodky.length; y++) {
            for (int x = 0; x < this.bodky[y].length; x++) {
                if (this.bodky[y][x] != null) {
                    this.bodky[y][x].zobraz();
                    this.pocetBodiek++;
                }
            }
        }
    }
 
    public int getPacmanX() {
        return this.pacmanX;
    }
 
    public int getPacmanY() {
        return this.pacmanY;
    }
 
    public int getPocetDuchov() {
        return this.pocetDuchov;
    }
 
    public int getDuchX(int cislo) {
        return this.duchoviaX[cislo];
    }
 
    public int getDuchY(int cislo) {
        return this.duchoviaY[cislo];
    }
}