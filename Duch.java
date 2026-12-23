import fri.shapesge.Kruh;
import java.util.Random;

public class Duch {
    private int x;
    private int y;
    private Smer smer;

    private int startX;
    private int startY;
    private Bludisko bludisko;
    private Pacman pacman;
    private Kruh kruh;
    private Random random;

    public Duch(Bludisko bludisko, Pacman pacman, int x, int y, String farba) {
        this.bludisko = bludisko;
        this.pacman = pacman;
        this.startX = x;
        this.startY = y;
        this.random = new Random();

        this.kruh = new Kruh(0, 0);
        this.kruh.zmenPriemer(24);
        this.kruh.zmenFarbu(farba);
        this.kruh.zobraz();

        this.reset();
    }

    // ide rovno, kym moze; pri stene alebo obcas na krizovatke si vyberie novy smer
    public void pohyb() {
        if (this.smer == null || !this.mozeIst(this.smer) || this.random.nextInt(4) == 0) {
            this.smer = this.nahodnySmer();
        }
        this.posun(this.smer);
    }

    // skusi ist smerom k Pac-Manovi, ked to nejde, pohne sa nahodne
    public void prenasleduj() {
        Smer smerKPacmanovi = null;

        if (this.pacman.getX() < this.x && this.mozeIst(Smer.VLAVO)) {
            smerKPacmanovi = Smer.VLAVO;
        } else if (this.pacman.getX() > this.x && this.mozeIst(Smer.VPRAVO)) {
            smerKPacmanovi = Smer.VPRAVO;
        } else if (this.pacman.getY() < this.y && this.mozeIst(Smer.HORE)) {
            smerKPacmanovi = Smer.HORE;
        } else if (this.pacman.getY() > this.y && this.mozeIst(Smer.DOLE)) {
            smerKPacmanovi = Smer.DOLE;
        }

        // obcas sa pohne nahodne, aby sa nezasekol
        if (smerKPacmanovi == null || this.random.nextInt(4) == 0) {
            this.pohyb();
        } else {
            this.smer = smerKPacmanovi;
            this.posun(this.smer);
        }
    }

    public void reset() {
        this.x = this.startX;
        this.y = this.startY;
        this.smer = null;
        this.prekresli();
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    private boolean mozeIst(Smer s) {
        return !this.bludisko.jeStena(this.x + s.getDx(), this.y + s.getDy());
    }

    private Smer nahodnySmer() {
        Smer[] smery = Smer.values();
        // skusa nahodne smery, kym nenajde taky, kde nie je stena
        for (int pokus = 0; pokus < 20; pokus++) {
            Smer s = smery[this.random.nextInt(smery.length)];
            if (this.mozeIst(s)) {
                return s;
            }
        }
        return this.smer;
    }

    private void posun(Smer s) {
        if (s != null && this.mozeIst(s)) {
            this.x = this.x + s.getDx();
            this.y = this.y + s.getDy();
            this.prekresli();
        }
    }

    private void prekresli() {
        this.kruh.zmenPolohu(this.x * Bludisko.VELKOST_POLICKA + 3, this.y * Bludisko.VELKOST_POLICKA + 3);
    }
}
