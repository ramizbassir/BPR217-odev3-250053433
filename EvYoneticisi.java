package cihaz;

import hata.AsiriYukException;

import java.util.Arrays;

public class EvYoneticisi {

    private Cihaz[] cihazlar = new Cihaz[20];
    private int cihazSayisi = 0;

    public void cihazEkle(Cihaz cihaz) {
        if (cihazSayisi == cihazlar.length) {
            throw new IllegalArgumentException("Ev dolu: en fazla " + cihazlar.length + " cihaz eklenebilir.");
        }
        for (int i = 0; i < cihazSayisi; i++) {
            if (cihazlar[i].equals(cihaz)) {
                throw new IllegalArgumentException(cihaz.getSeriNo() + " seri numaralı cihaz zaten kayıtlı (" + cihazlar[i].getAd() + ").");
            }
        }
        cihazlar[cihazSayisi] = cihaz;
        cihazSayisi++;
    }

    public void cihazAc(String seriNo) throws AsiriYukException {
        Cihaz cihaz = cihazBul(seriNo);
        if (cihaz.acikMi()) {
            return;
        }
        int yeniToplam = acikCihazlarinToplamGucu() + cihaz.getGucWatt();
        if (yeniToplam > Cihaz.AZAMI_TOPLAM_GUC) {
            throw new AsiriYukException(cihaz.getSeriNo() + " " + cihaz.getAd() + " açılamadı: toplam güç "
                    + yeniToplam + " W olur, sınır " + Cihaz.AZAMI_TOPLAM_GUC + " W");
        }
        cihaz.ac();
    }

    public int acikCihazlarinToplamGucu() {
        int toplam = 0;
        for (int i = 0; i < cihazSayisi; i++) {
            if (cihazlar[i].acikMi()) {
                toplam += cihazlar[i].getGucWatt();
            }
        }
        return toplam;
    }

    public void gucuneGoreSiraliYazdir() {
        Cihaz[] kopya = Arrays.copyOf(cihazlar, cihazSayisi);
        Arrays.sort(kopya);
        for (Cihaz cihaz : kopya) {
            System.out.println("  " + cihaz);
        }
    }

    public void sicaklikAyarlanabilenleriYazdir() {
        for (int i = 0; i < cihazSayisi; i++) {
            if (cihazlar[i] instanceof SicaklikAyarlanabilir) {
                System.out.println("  " + cihazlar[i]);
            }
        }
    }

    public void tumCihazlariYazdir() {
        for (int i = 0; i < cihazSayisi; i++) {
            System.out.println("  " + cihazlar[i]);
        }
    }

    public int getCihazSayisi() {
        return cihazSayisi;
    }

    private Cihaz cihazBul(String seriNo) {
        for (int i = 0; i < cihazSayisi; i++) {
            if (cihazlar[i].getSeriNo().equals(seriNo)) {
                return cihazlar[i];
            }
        }
        throw new IllegalArgumentException(seriNo + " seri numaralı cihaz bulunamadı.");
    }
}
