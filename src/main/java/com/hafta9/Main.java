package com.hafta9;

/**
 *
 * @author BURAK
 */
public class Main {
    public static void main(String[] args) {
        
        Muhendis m = new Muhendis("Burak Yilmaz", 50000);
        
        m.bilgiGoster();
        m.maasHesapla();
        
        System.out.println("Yeni Maas: "+ m.maas);
        
        
        m.raporOlustur();
        
        
    }
}
