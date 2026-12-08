import fri.shapesge.Kruh;
import java.util.Random;

public class Duch {
    private final int povodnyRiadok;
    private final int povodnyStlpec;

    private int riadok;
    private int stlpec;

    private int smerRiadok;
    private int smerStlpec;

    private final Kruh obrazok;
    private final Random random;

    public Duch(int riadok, int stlpec, String farba) {
        this.povodnyRiadok = riadok;
        this.povodnyStlpec = stlpec;

        this.riadok = riadok;
        this.stlpec = stlpec;

        this.smerRiadok = 0;
        this.smerStlpec = 0;

        this.random = new Random();

        int x = stlpec * 30 + 3;
        int y = riadok * 30 + 3;

        this.obrazok = new Kruh(x, y);
        this.obrazok.zmenPriemer(24);
        this.obrazok.zmenFarbu(farba);
        this.obrazok.zobraz();
    }

    public void pohyb(Bludisko bludisko) {
        int[][] smery = {
            {-1, 0}, {1, 0}, {0, -1}, {0, 1}
        };

        int[] mozneSmery = new int[4];
        int pocet = 0;

        for (int i = 0; i < 4; i++) {
            int novyRiadok = this.riadok + smery[i][0];
            int novyStlpec = this.stlpec + smery[i][1];

            if (!bludisko.jeStena(novyRiadok, novyStlpec)) {
                mozneSmery[pocet] = i;
                pocet++;
            }
        }

        if (pocet == 0) {
            return;
        }

        int opacnyRiadok = -this.smerRiadok;
        int opacnyStlpec = -this.smerStlpec;

        int[] ineSmery = new int[4];
        int pocetInych = 0;

        for (int i = 0; i < pocet; i++) {
            int smer = mozneSmery[i];

            if (smery[smer][0] != opacnyRiadok ||
                smery[smer][1] != opacnyStlpec) {

                ineSmery[pocetInych] = smer;
                pocetInych++;
            }
        }

        int vybranySmer;

        if (pocetInych > 0) {
            vybranySmer = ineSmery[
                random.nextInt(pocetInych)
            ];
        } else {
            vybranySmer = mozneSmery[
                random.nextInt(pocet)
            ];
        }

        this.smerRiadok = smery[vybranySmer][0];
        this.smerStlpec = smery[vybranySmer][1];

        this.riadok += this.smerRiadok;
        this.stlpec += this.smerStlpec;

        int x = this.stlpec * 30 + 3;
        int y = this.riadok * 30 + 3;

        this.obrazok.zmenPolohu(x, y);
    }

    public void reset() {
        this.riadok = this.povodnyRiadok;
        this.stlpec = this.povodnyStlpec;

        this.smerRiadok = 0;
        this.smerStlpec = 0;

        int x = this.stlpec * 30 + 3;
        int y = this.riadok * 30 + 3;

        this.obrazok.zmenPolohu(x, y);
    }

    public int getRiadok() {
        return this.riadok;
    }

    public int getStlpec() {
        return this.stlpec;
    }
}