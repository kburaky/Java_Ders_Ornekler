package com.hafta10.gorev2;

public class Main {
    public static void main(String[] args) {
        Sarki s1 = new Sarki("Asi Kiyisi", "Grup Defne", 215);
        Sarki s2 = new Sarki("Gece Treni", "Ece Kaya", 187);
        Sarki s3 = new Sarki("Yagmur", "Grup Defne", 242);

        CalmaListesi spor = new CalmaListesi("Spor");
        CalmaListesi yol = new CalmaListesi("Yolculuk");

        spor.sarkiEkle(s1);
        spor.sarkiEkle(s2);
        yol.sarkiEkle(s2);   // aynı şarkı iki listede
        yol.sarkiEkle(s3);

        spor.listele();
        yol.listele();

        spor = null;         // liste silindi
        System.out.println("Sarki duruyor: " + s2);
    }
}
