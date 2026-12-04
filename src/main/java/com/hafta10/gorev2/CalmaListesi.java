package com.hafta10.gorev2;

import java.util.ArrayList;

public class CalmaListesi {
    private String ad;
    private ArrayList<Sarki> sarkilar;
    public CalmaListesi(String ad) {
        this.ad = ad;
        sarkilar = new ArrayList<>();
    }
    // Aggregation: şarkı dışarıdan gelir
    public void sarkiEkle(Sarki sarki) {
        sarkilar.add(sarki);
    }
    public void sarkiCikar(Sarki sarki) {
        sarkilar.remove(sarki);
    }
    public int toplamSure() {
        int toplam = 0;
        for (Sarki s : sarkilar) {
            toplam += s.getSure();
        }
        return toplam;
    }
    public void listele() {
        System.out.println("== " + ad + " ==");
        for (Sarki s : sarkilar) {
            System.out.println("  " + s);
        }
        int t = toplamSure();
        System.out.println("  Toplam: " + t / 60
            + " dk " + t % 60 + " sn");
    }
}
