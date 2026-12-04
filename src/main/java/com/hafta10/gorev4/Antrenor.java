public class Antrenor {
    private String ad, brans;
    public Antrenor(String ad, String brans) {
        this.ad = ad;
        this.brans = brans;
    }
    public String bilgi() {
        return ad + " (" + brans + ")";
    }
}
