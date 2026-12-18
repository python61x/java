public class KDVHesaplayici {

    // 1. Dışarıdan özel KDV oranı verilen genel metot:
    public static double kdvliFiyatHesapla(double hamFiyat, double kdvOrani) {
        return hamFiyat + (hamFiyat * (kdvOrani / 100.0));
    }

    // 2. Varsayılan Parametreli Metot (Varsayılan KDV = %20):
    public static double kdvliFiyatHesapla(double hamFiyat) {
        return kdvliFiyatHesapla(hamFiyat, 20.0); // %20'yi varsayılan olarak gönderir
    }
    public static void urunYaz(double urun){
        double toplam = kdvliFiyatHesapla(urun);
        System.out.println("Ürünü Fiyatı : " + urun + " TL");
        double oran3 = 20;
        System.out.println("KDV (%"+oran3+") : " + ((urun*oran3)/100) + " TL");
        System.out.println("Toplam Fiyatı : " + toplam + " TL");
    }
    public static void dolgu(){
        for(int i=0;i<40;i++){
            System.out.print("-");
        }
        System.out.println("");
    }
    public static void main(String[] args) {
        double urun1 = 500.0;
        double urun2 = 200.0;
        double urun3 = 300.0;
        dolgu();
        // Standart KDV (%20) uygulansın:
        urunYaz(urun1);
        dolgu();

        // Özel KDV (%1 temel gıda) uygulansın:
        double toplam2 = kdvliFiyatHesapla(urun2, 1.0);
        System.out.println("Gıda Ürünü (Özel %1 KDV): " + toplam2 + " TL");

        dolgu();
        // Özel KDV hesapla
        double oran3 = 12.0; // %12 KDV
        double toplam3 = kdvliFiyatHesapla(urun3, oran3);
        System.out.println("Ürünü Fiyatı : " + urun3 + " TL");
        System.out.println("KDV (%"+oran3+") : " + ((urun3*oran3)/100) + " TL");
        System.out.println("Toplam Fiyatı : " + toplam3 + " TL");
        dolgu();
    }
}