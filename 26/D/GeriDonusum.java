/**
 * Amaç: Geri Dönüşüm Hesabı
 * Adım 1: karşılama mesajı yazın, 
 */
import java.util.Scanner;
public class GeriDonusum{
    public static void main(String[] args){
        Scanner klavye = new Scanner(System.in);
        String giris;
        karsilamaMesaji();
        System.out.println("Karşılama Mesajı yazıldı");
        while(true){
            menu();
            giris = klavye.next();
            if (giris.equals("q")){
                break;
            }
        }
        vedaMesaji();
    }
    public static void karsilamaMesaji(){
        versiyonYaz();
        System.out.println("Hoşgeldiniz....");
    }
    public static void vedaMesaji(){
        System.out.println("Güle Güle");
        versiyonYaz();
    }
    public static void versiyonYaz(){
        System.out.println("=============================================");
        System.out.println("===== Geri Dönüşüm Programı (ver.1.3) =======");
        System.out.println("=============================================");
    }
    public static void menu(){
        System.out.println("1. Geri Dönüşüm türü ve katsayısı gir");
        System.out.println("2. Atık türü ve miktarı gir");
        System.out.println("3. Toplam gerikazanım fiyatı hesapla");
        System.out.println("q. Çıkış");
    }
}