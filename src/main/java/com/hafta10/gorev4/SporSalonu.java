import java.util.ArrayList;

public class SporSalonu {
    private String ad;
    private ArrayList<Dolap> dolaplar;  // Comp.
    private ArrayList<Uye> uyeler;      // Aggr.
    public SporSalonu(String ad, int dolapSayisi) {
        this.ad = ad;
        dolaplar = new ArrayList<>();
        uyeler = new ArrayList<>();
        for (int i = 1; i <= dolapSayisi; i++) {
            dolaplar.add(new Dolap(i));
        }
    }
    public void uyeEkle(Uye uye) {
        uyeler.add(uye);
        for (Dolap d : dolaplar) {
            if (d.bosMu()) {
                d.ata(uye);
                System.out.println(uye.getAd()
                    + " -> Dolap " + d.getNo());
                return;
            }
        }
        System.out.println(uye.getAd()
            + " -> Boş dolap yok!");
    }
    public void rapor() {
        System.out.println("== " + ad + ": "
            + uyeler.size() + " üye ==");
        for (Uye u : uyeler) {
            System.out.println("  " + u.getAd()
                + " | Antrenör: "
                + u.antrenorBilgi());
        }
    }
}
