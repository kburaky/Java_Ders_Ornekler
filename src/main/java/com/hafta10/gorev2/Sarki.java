package com.hafta10.gorev2;

public class Sarki {
    private String ad;
    private String sanatci;
    private int sure;   // saniye
    public Sarki(String ad, String sanatci,
                 int sure) {
        this.ad = ad;
        this.sanatci = sanatci;
        this.sure = sure;
    }
    public int getSure() {
        return sure;
    }
    @Override
    public String toString() {
        return ad + " - " + sanatci + " ("
            + sure / 60 + ":"
            + String.format("%02d", sure % 60) + ")";
    }
}
