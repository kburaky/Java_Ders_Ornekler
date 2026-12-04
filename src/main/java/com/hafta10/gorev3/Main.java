package com.hafta10.gorev3;

public class Main {
    public static void main(String[] args) {
        Telefon tel = new Telefon("Model X", 5000, 6.5);
        tel.durum();

        tel.videoIzle(90);
        tel.durum();

        tel.videoIzle(150);
        tel.durum();

        tel.sarjEt();
        tel.durum();
    }
}
