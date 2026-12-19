
/**
 * Write a description of class Hrac here.
 * 
 * @author (Saimon) 
 * @version (a version number or a date)
 */
public class Hrac {
    private int skore;
    private int zivoty;

    public Hrac() {
        this.skore = 0;
        this.zivoty = 3;
    }

    public void pridajBody(int body) {
        this.skore = this.skore + body;
    }

    public void odoberZivot() {
        if (this.zivoty > 0) {
            this.zivoty = this.zivoty - 1;
        }
    }

    public int getSkore() {
        return this.skore;
    }

    public int getZivoty() {
        return this.zivoty;
    }
}
