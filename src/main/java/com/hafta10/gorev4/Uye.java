public class Uye {
    private String ad;
    private Antrenor antrenor;   // Association
    public Uye(String ad) {
        this.ad = ad;
    }
    public void antrenorSec(Antrenor antrenor) {
        this.antrenor = antrenor;
    }
    public String getAd() { return ad; }
    public String antrenorBilgi() {
        if (antrenor == null) return "yok";
        return antrenor.bilgi();
    }
}
