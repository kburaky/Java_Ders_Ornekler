package com.hafta10.gorev1;

public class Sofor {
    
    private String ad;
    private Arac arac;  // Association: aracı tanır
    
    
    public Sofor(String ad) {
        this.ad = ad;
    }
    public void aracAta(Arac arac) {
        this.arac = arac;
    }
    public void aracBirak() {
        this.arac = null;
    }
    public void yolaCik() {
        if (arac == null) {
            System.out.println(ad + ": Arac yok!");
        } else {
            System.out.println(ad + ", "
                + arac.bilgi() + " ile yola cikti.");
        }
    }
}
