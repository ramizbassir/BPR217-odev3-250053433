package cihaz;

import hata.GecersizDegerException;

public abstract class Cihaz implements Comparable<Cihaz> {

    public static final int AZAMI_TOPLAM_GUC = 3500;
    private static int olusturulanCihazSayisi = 0;

    private final String seriNo;
    private String ad;
    private String oda;
    private int gucWatt;
    private boolean acik;

    public Cihaz(String seriNo, String ad, String oda, int gucWatt) {
        if (!seriNoGecerliMi(seriNo)) {
            throw new GecersizDegerException("Seri numarası \"AE-\" ve ardından 4 rakam olmalıdır: " + seriNo);
        }
        if (gucWatt < 1 || gucWatt > 3000) {
            throw new GecersizDegerException(seriNo + " " + ad + ": " + gucWatt + " W geçersiz, aralık 1-3000");
        }
        this.seriNo = seriNo;
        this.ad = ad;
        this.oda = oda;
        this.gucWatt = gucWatt;
        this.acik = false;
        olusturulanCihazSayisi++;
    }


    public Cihaz(String seriNo, String ad, int gucWatt) {
        this(seriNo, ad, "Salon", gucWatt);
    }

    private boolean seriNoGecerliMi(String seriNo) {
        if (seriNo == null || seriNo.length() != 7 || !seriNo.startsWith("AE-")) {
            return false;
        }
        for (int i = 3; i <= 6; i++) {
            if (!Character.isDigit(seriNo.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static int getOlusturulanCihazSayisi() {
        return olusturulanCihazSayisi;
    }

    public String getSeriNo() {
        return seriNo;
    }

    public String getAd() {
        return ad;
    }

    public String getOda() {
        return oda;
    }

    public int getGucWatt() {
        return gucWatt;
    }

    public boolean isAcik() {
        return acik;
    }

    public void ac() {
        acik = true;
    }

    public void kapat() {
        acik = false;
    }

    public boolean acikMi() {
        return acik;
    }

    @Override
    public boolean equals(Object diger) {
        if (this == diger) {
            return true;
        }
        if (!(diger instanceof Cihaz)) {
            return false;
        }
        Cihaz digerCihaz = (Cihaz) diger;
        return seriNo.equals(digerCihaz.seriNo);
    }

    @Override
    public int hashCode() {
        return seriNo.hashCode();
    }

    @Override
    public int compareTo(Cihaz diger) {
        return Integer.compare(this.gucWatt, diger.gucWatt);
    }

    @Override
    public String toString() {
        return String.format("%s | %-16s | %-12s | %4d W | %s", seriNo, ad, oda, gucWatt, acik ? "AÇIK" : "kapalı");
    }
}
