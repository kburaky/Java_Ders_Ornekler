public class Main {
    public static void main(String[] args) {
        SporSalonu salon = new SporSalonu("Asi Fitness", 2);

        Antrenor zeynep = new Antrenor("Zeynep", "Fitness");
        Uye ali = new Uye("Ali");
        Uye ayse = new Uye("Ayşe");
        Uye can = new Uye("Can");

        ali.antrenorSec(zeynep);
        ayse.antrenorSec(zeynep);

        salon.uyeEkle(ali);
        salon.uyeEkle(ayse);
        salon.uyeEkle(can);

        salon.rapor();
    }
}
