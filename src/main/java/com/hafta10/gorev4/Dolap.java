public class Dolap {
    private int no;
    private Uye kullanan;   // dolabı kullanan üye
    public Dolap(int no) {
        this.no = no;
    }
    public boolean bosMu() {
        return kullanan == null;
    }
    public void ata(Uye uye) {
        kullanan = uye;
    }
    public int getNo() { return no; }
}
