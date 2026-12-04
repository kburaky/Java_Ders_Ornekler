package com.hafta10.gorev3;

public class Telefon {
    
    private String model;
    private final Batarya batarya;  // Composition
    private final Ekran ekran;      // Composition
    
    public Telefon(String model, int mAh,
                   double inc) {
        this.model = model;
        // parçaları Telefon kendisi üretir
        this.batarya = new Batarya(mAh);
        this.ekran = new Ekran(inc);
    }
    public void videoIzle(int dakika) {
        batarya.harca(dakika / 2);  // 2 dk = %1
        System.out.println(dakika
            + " dk video izlendi.");
    }
    public void sarjEt() {
        batarya.sarjEt();
        System.out.println("Sarj edildi.");
    }
    public void durum() {
        System.out.println(model + " | "
            + ekran.getInc() + " inc | "
            + batarya.getKapasite() + " mAh | %"
            + batarya.getYuzde());
    }
}
