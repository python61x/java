public class FonkGiris {
    public static void main(String[] x){
        selamla();
        selamla();
        selamla2("Zafer"); // isim="Zafer"
        selamla();
        selamla2(); // argüman göndermedik, göndermeyince parametre almayan metod çağrılacak
        System.out.println("Kare Fonksiyon Çıktısı: " + kareAl(3.14));
    }

    // parametre almayan void metod
    public static void selamla(){
        System.out.print("Merhaba ");
        System.out.println("Avrasya!");
    }

    // parametre alan void metod
    public static void selamla2(String isim){ 
        System.out.println("Merhaba " + isim);
    }
    public static void selamla2(){ 
        System.out.println("Merhaba Ahmet");
    }

    // parametre alan double metod
    public static double kareAl(double x){
        double kare = x*x;
        return kare;
    }
}