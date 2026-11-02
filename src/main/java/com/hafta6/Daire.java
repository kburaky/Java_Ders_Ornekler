package com.hafta6;

/**
 *
 * @author BURAK
 */
public class Daire extends Sekil {
    private double yaricap;
    public final double PI_SAYISI=3.14;

    public Daire(double yaricap) {
        this.yaricap = yaricap;
    }

    @Override
    public double alanHesapla(){
        return PI_SAYISI*(yaricap*yaricap);
    }
    
    public double getYaricap() {
        return yaricap;
    }

    public void setYaricap(double yaricap) {
        this.yaricap = yaricap;
    }
    
    
    
    
}
