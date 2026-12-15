import fri.shapesge.BlokTextu;
import fri.shapesge.Manazer;
import fri.shapesge.StylFontu;

public class Hra {
    private Manazer manazer;
    private Bludisko bludisko;
    private Pacman pacman;
    private Duch[] duchovia;
    private Hrac hrac;

    private BlokTextu textInfo;
    private BlokTextu textSprava;
    private int pocitadloDuchov;
    private boolean koniec;

    public Hra() {
        this.manazer = new Manazer();
        this.bludisko = new Bludisko();
        this.pacman = new Pacman(this.bludisko, this.bludisko.getPacmanX(), this.bludisko.getPacmanY());

        String[] farby = {"red", "magenta", "green", "brown"};
        this.duchovia = new Duch[this.bludisko.getPocetDuchov()];
        for (int i = 0; i < this.duchovia.length; i++) {
            this.duchovia[i] = new Duch(this.bludisko, this.pacman,
                this.bludisko.getDuchX(i), this.bludisko.getDuchY(i), farby[i]);
        }

        // text pod bludiskom
        this.textInfo = new BlokTextu("", 10, 352);
        this.textInfo.zmenFont("Arial", StylFontu.BOLD, 18);
        this.textInfo.zmenFarbu("yellow");
        this.textInfo.zobraz();

        this.textSprava = new BlokTextu("", 250, 352);
        this.textSprava.zmenFont("Arial", StylFontu.BOLD, 18);
        this.textSprava.zmenFarbu("white");

        this.spustiHru();
        this.manazer.spravujObjekt(this);
    }

    // nova hra - vola sa aj medzernikom
    public void spustiHru() {
        this.hrac = new Hrac();
        this.bludisko.obnovBodky();
        this.vratPostavyNaStart();
        this.koniec = false;
        this.textSprava.skry();
        this.zobrazInfo();
    }

    // vola Manazer automaticky
    public void tik() {
        if (this.koniec) {
            return;
        }

        int bodkyPred = this.bludisko.getPocetBodiek();
        this.pacman.pohyb();
        this.pacman.zjedzBodku();
        if (this.bludisko.getPocetBodiek() < bodkyPred) {
            this.hrac.pridajBody(10);
            this.zobrazInfo();
        }

        if (!this.bludisko.suBodky()) {
            this.koniecHry();
            return;
        }

        this.skontrolujKolizie();

        // duchovia sa hybu len kazdy druhy tik, aby boli pomalsi
        this.pocitadloDuchov++;
        if (this.pocitadloDuchov >= 2 && !this.koniec) {
            this.pocitadloDuchov = 0;
            for (int i = 0; i < this.duchovia.length; i++) {
                if (i == 0) {
                    this.duchovia[i].prenasleduj(); // prvy duch nahana Pac-Mana
                } else {
                    this.duchovia[i].pohyb();
                }
            }
            this.skontrolujKolizie();
        }
    }

    public void skontrolujKolizie() {
        for (int i = 0; i < this.duchovia.length; i++) {
            Duch duch = this.duchovia[i];
            if (duch.getX() == this.pacman.getX() && duch.getY() == this.pacman.getY()) {
                this.hrac.odoberZivot();
                this.zobrazInfo();

                if (this.hrac.getZivoty() == 0) {
                    this.koniecHry();
                } else {
                    this.vratPostavyNaStart();
                }
                return;
            }
        }
    }

    public void koniecHry() {
        this.koniec = true;
        if (this.bludisko.suBodky()) {
            this.textSprava.zmenText("KONIEC HRY! (medzernik = nova hra)");
        } else {
            this.textSprava.zmenText("VYHRAL SI! (medzernik = nova hra)");
        }
        this.textSprava.zobraz();
    }

    // sipky
    public void hore() {
        this.pacman.zmenSmer(Smer.HORE);
    }

    public void dole() {
        this.pacman.zmenSmer(Smer.DOLE);
    }

    public void vlavo() {
        this.pacman.zmenSmer(Smer.VLAVO);
    }

    public void vpravo() {
        this.pacman.zmenSmer(Smer.VPRAVO);
    }

    // vola Manazer automaticky - otvaranie ust
    public void animacia() {
        if (!this.koniec) {
            this.pacman.animuj();
        }
    }

    private void vratPostavyNaStart() {
        this.pacman.reset(this.bludisko.getPacmanX(), this.bludisko.getPacmanY());
        for (int i = 0; i < this.duchovia.length; i++) {
            this.duchovia[i].reset();
        }
        this.pocitadloDuchov = 0;
    }

    private void zobrazInfo() {
        this.textInfo.zmenText("Skore: " + this.hrac.getSkore() + "   Zivoty: " + this.hrac.getZivoty());
    }
}
