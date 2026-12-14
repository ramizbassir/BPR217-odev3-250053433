import cihaz.*;
import hata.*;

public class Main {

    public static void main(String[] args) {
        // 1. Başlık
        System.out.println("BPR217 Ödev 3 | Ramiz Başir | 250053433");
        System.out.println();

        // 2. Cihazları oluştur ve ekle (hepsi açılırsa toplam 3500 W aşılır)
        EvYoneticisi ev = new EvYoneticisi();
        AkilliLamba salonLambasi = new AkilliLamba("AE-0001", "Salon Lambası", 60);       // kısa yapıcı → oda "Salon"
        AkilliLamba yatakOdasiLambasi = new AkilliLamba("AE-0002", "Başucu Lambası", "Yatak Odası", 40);
        Klima klima = new Klima("AE-0042", "Klima", "Yatak Odası", 1500);
        CamasirMakinesi camasirMakinesi = new CamasirMakinesi("AE-0107", "Çamaşır Makinesi", "Banyo", 2200);
        Firin firin = new Firin("AE-0215", "Fırın", "Mutfak", 2000);
        Klima salonKlimasi = new Klima("AE-0043", "Salon Kliması", "Salon", 1200);

        ev.cihazEkle(salonLambasi);
        ev.cihazEkle(yatakOdasiLambasi);
        ev.cihazEkle(klima);
        ev.cihazEkle(camasirMakinesi);
        ev.cihazEkle(firin);
        ev.cihazEkle(salonKlimasi);

        System.out.println("--- Eklenen cihazlar ---");
        ev.tumCihazlariYazdir();
        System.out.println("Oluşturulan cihaz sayısı: " + Cihaz.getOlusturulanCihazSayisi());
        System.out.println();

        // 3. Aynı seri numaralı ikinci cihaz
        System.out.println("--- Aynı seri numarası denemesi ---");
        AkilliLamba yedekLamba = new AkilliLamba("AE-0001", "Yedek Lamba", 9);
        try {
            ev.cihazEkle(yedekLamba);
        } catch (IllegalArgumentException hata) {
            System.out.println("Hata yakalandı: " + hata.getMessage());
        }
        System.out.println("salonLambasi == yedekLamba      : " + (salonLambasi == yedekLamba));
        System.out.println("salonLambasi.equals(yedekLamba) : " + salonLambasi.equals(yedekLamba));
        System.out.println("Oluşturulan cihaz sayısı: " + Cihaz.getOlusturulanCihazSayisi());
        System.out.println();

        // 4. Cihazları sırayla aç; sınır aşılınca AsiriYukException
        System.out.println("--- Cihazları açma ---");
        String[] acilacakSeriNolar = {"AE-0001", "AE-0002", "AE-0042", "AE-0107", "AE-0215", "AE-0043"};
        for (String seriNo : acilacakSeriNolar) {
            try {
                ev.cihazAc(seriNo);
                System.out.println(seriNo + " açıldı. Açık cihazların toplam gücü: " + ev.acikCihazlarinToplamGucu() + " W");
            } catch (AsiriYukException hata) {
                System.out.println("Aşırı yük! " + hata.getMessage());
            }
        }
        System.out.println();

        // 5. Kapalı klimada sıcaklık ayarı: try-catch-finally
        System.out.println("--- Klima sıcaklık ayarı (try-catch-finally) ---");
        klima.kapat();
        System.out.println("Klima kapatıldı.");
        sicaklikAyarlaVeGunlugeYaz(klima, 21);
        try {
            ev.cihazAc(klima.getSeriNo());
            System.out.println("Klima yeniden açıldı.");
        } catch (AsiriYukException hata) {
            System.out.println("Aşırı yük! " + hata.getMessage());
        }
        sicaklikAyarlaVeGunlugeYaz(klima, 21);
        System.out.println();

        // 6. Geçersiz parlaklık
        System.out.println("--- Geçersiz parlaklık denemesi ---");
        try {
            salonLambasi.setParlaklik(150);
        } catch (GecersizDegerException hata) {
            System.out.println("Hata yakalandı: " + hata.getMessage());
        }
        System.out.println();

        // 7. Arayüz tipinde dizi: klima ve fırın aynı döngüde
        System.out.println("--- SicaklikAyarlanabilir dizisi ---");
        camasirMakinesi.zamanla(90);
        System.out.println(camasirMakinesi.getAd() + ": " + camasirMakinesi.zamanlayiciDurumu());
        System.out.println(firin.getAd() + ": " + firin.zamanlayiciDurumu());
        SicaklikAyarlanabilir[] isiticilar = {klima, firin};
        int[] hedefSicakliklar = {23, 200};
        for (int i = 0; i < isiticilar.length; i++) {
            try {
                isiticilar[i].sicaklikAyarla(hedefSicakliklar[i]);
                System.out.println(((Cihaz) isiticilar[i]).getAd() + " sıcaklığı " + isiticilar[i].getSicaklik() + " °C yapıldı.");
            } catch (CihazKapaliException hata) {
                System.out.println("Hata yakalandı: " + hata.getMessage());
            }
        }
        System.out.println("Sıcaklığı ayarlanabilen cihazlar:");
        ev.sicaklikAyarlanabilenleriYazdir();
        System.out.println();

        // 8. Güce göre sıralı liste
        System.out.println("--- Güce göre sıralı cihazlar ---");
        ev.gucuneGoreSiraliYazdir();
        System.out.println("--- Eklenme sırası (asıl dizi bozulmadı) ---");
        ev.tumCihazlariYazdir();
    }

    private static void sicaklikAyarlaVeGunlugeYaz(SicaklikAyarlanabilir cihaz, int derece) {
        try {
            cihaz.sicaklikAyarla(derece);
            System.out.println("Sıcaklık " + cihaz.getSicaklik() + " °C yapıldı.");
        } catch (CihazKapaliException hata) {
            System.out.println("Hata yakalandı: " + hata.getMessage());
        } finally {
            System.out.println("İşlem günlüğe yazıldı.");
        }
    }
}
