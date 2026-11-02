package com.hafta6;

/**
 *
 * @author BURAK
 */
public class Dikdortgen extends Sekil {
    
    private double kisaKenar;
    private double uzunKenar;

    public Dikdortgen(double kisaKenar, double uzunKenar) {
        this.kisaKenar = kisaKenar;
        this.uzunKenar = uzunKenar;
    }

    @Override
    public double alanHesapla(){
        return kisaKenar*uzunKenar;
    }
    
    @Override
    public void bilgileriGoster(){
        super.bilgileriGoster();
        System.out.println("Dikdortgen Sinifi calistirildi");
    }
    
    
    public double getKisaKenar() {
        return kisaKenar;
    }

    public void setKisaKenar(double kisaKenar) {
        this.kisaKenar = kisaKenar;
    }

    public double getUzunKenar() {
        return uzunKenar;
    }

    public void setUzunKenar(double uzunKenar) {
        this.uzunKenar = uzunKenar;
    }
    
    
    
    
}
