import fri.shapesge.Kruh;
public class Bodka {
    private int x;
    private int y;
    private boolean zjedena;
    private Kruh kruh;

    public Bodka(int x, int y) {
        this.x = x;
        this.y = y;
        this.kruh = new Kruh(x, y);
        this.kruh.zmenPriemer(6);
        this.kruh.zmenFarbu("white");
        this.zobraz();
    }

    public void zobraz() {
        this.kruh.zobraz();
        this.zjedena = false;
    }
    
    // vrati true, ak sa bodka prave zjedla
    public boolean zjedz() {
        if (this.zjedena) {
            return false;
        }
        
        this.kruh.skry();
        this.zjedena = true;
        return true;
    }
}