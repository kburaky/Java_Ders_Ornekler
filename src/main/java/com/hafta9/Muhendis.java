package com.hafta9;

/**
 *
 * @author BURAK
 */
public class Muhendis 
             extends Calisan 
             implements Raporlanabilir {

    public Muhendis(String adSoyad, double maas) {
        super(adSoyad, maas);
    }

    
    
    @Override
    public double maasHesapla() {
        
        maas+=5000;
        
        return maas;
    }

    @Override
    public void raporOlustur() {
        System.out.println("Muhendis Raporu Olusturuldu.");
    }
    
    
    
    
    
}
