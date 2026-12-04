package com.hafta10.gorev1;

public class Arac {
    
    private String plaka;
    private String model;
    
    
    public Arac(String plaka, String model) {
        this.plaka = plaka;
        this.model = model;
    }
    public String bilgi() {
        return plaka + " (" + model + ")";
    }
}
