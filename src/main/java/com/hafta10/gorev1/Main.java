package com.hafta10.gorev1;

public class Main {
    public static void main(String[] args) {
        
        Arac arac = new Arac("31 ABC 123", "Minibus");
        Sofor ahmet = new Sofor("Ahmet");
        Sofor mehmet = new Sofor("Mehmet");

        mehmet.yolaCik();

        ahmet.aracAta(arac);
        ahmet.yolaCik();

        ahmet.aracBirak();
        mehmet.aracAta(arac);
        mehmet.yolaCik();
        ahmet.yolaCik();
    }
}
