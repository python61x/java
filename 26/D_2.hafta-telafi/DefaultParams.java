public class DefaultParams {

    // 1. TAM METOT: Tüm parametreleri alır
    public static void kullaniciSelamla(String unvan, String isim) {
        System.out.println("Hoş geldiniz, " + unvan + " " + isim + "!");
    }

    // 2. AŞIRI YÜKLENMİŞ METOT (Varsayılan Unvan: "Sayın"):
    // Eğer unvan belirtilmezse otomatik olarak "Sayın" kabul edilir:
    public static void kullaniciSelamla(String isim) {
        kullaniciSelamla("Sayın", isim); // Tam metoda varsayılan değerle paslar
    }

    // 3. AŞIRI YÜKLENMİŞ METOT (Varsayılan İsim ve Unvan):
    // Hiçbir parametre verilmezse "Sayın Misafir" kabul edilir:
    public static void kullaniciSelamla() {
        kullaniciSelamla("Sayın", "Misafir");
    }
    public static void dolgu(){
        for(int i=0;i<40;i++){
            System.out.print("-");
        }
        System.out.println("");
    }
    public static void main(String[] args) {
        dolgu();
        // Durum 1: İki parametre de verildi
        kullaniciSelamla( "Prof. Dr.", "Ahmet Yılmaz");
        dolgu();
        // Durum 2: Sadece isim verildi (Unvan varsayılan "Sayın" oldu)
        kullaniciSelamla("Mehmet");
        dolgu();

        // Durum 3: Hiçbir şey verilmedi (Varsayılan "Sayın Misafir" oldu)
        kullaniciSelamla();
        dolgu();
    }
}