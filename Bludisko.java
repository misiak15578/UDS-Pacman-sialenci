
import fri.shapesge.Obdlznik;

public class Bludisko {
    private static final int VELKOST_POLICKA = 25;

    private static final String[] MAPA = {
        "###############",
        "#             #",
        "# ### ### ### #",
        "#             #",
        "# ### # # ### #",
        "#     # #     #",
        "##### # # #####",
        "#             #",
        "# ### ### ### #",
        "#             #",
        "# ### # # ### #",
        "#     # #     #",
        "# ### ### ### #",
        "#             #",
        "###############"
    };

    public Bludisko() {
        this.zobrazMapu();
    }

    private void zobrazMapu() {
        for (int riadok = 0; riadok < MAPA.length; riadok++) {
            for (int stlpec = 0; stlpec < MAPA[riadok].length(); stlpec++) {

                int x = stlpec * VELKOST_POLICKA;
                int y = riadok * VELKOST_POLICKA;

                Obdlznik policko = new Obdlznik(x, y);
                policko.zmenStrany(VELKOST_POLICKA, VELKOST_POLICKA);

                if (MAPA[riadok].charAt(stlpec) == '#') {
                    policko.zmenFarbu("blue");
                } else {
                    policko.zmenFarbu("black");
                }

                policko.zobraz();
            }
        }
    }
}
