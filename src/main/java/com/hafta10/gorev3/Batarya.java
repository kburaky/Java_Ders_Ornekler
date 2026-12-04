package com.hafta10.gorev3;

public class Batarya {
    private int kapasite;   // mAh
    private int yuzde;
    
    public Batarya(int kapasite) {
        this.kapasite = kapasite;
        this.yuzde = 100;
    }
    
    public void harca(int miktar) {
        yuzde = Math.max(0, yuzde - miktar);
    }
    
    public void sarjEt() {
        yuzde = 100;
    }
    
    public int getYuzde() { return yuzde; }
    
    public int getKapasite() { return kapasite; }
}
