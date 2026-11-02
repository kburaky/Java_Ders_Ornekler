package com.hafta6;

/**
 *
 * @author BURAK
 */
public class Main {
    public static void main(String[] args) {
        Dikdortgen d1 = new Dikdortgen(5, 10);
        Daire da1 = new Daire(4);
        
        System.out.println("Dikdortgen Alani: "+d1.alanHesapla());
        System.out.println("Daire Alani: "+da1.alanHesapla());
        
        System.out.println("super kullanimi: ");
        d1.bilgileriGoster();
        
        
        
    }
}
