import java.util.Scanner;
public class TekCift {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int girilen;
        // -1 girene kadar kullanıcıdan sayı alalım
        while(true){
            System.out.print("Sayı Gir (çıkmak için -1): ");
            girilen = input.nextInt();
            if(girilen == -1){
                break;
            }
            // tek mi çift mi olduğunu bul 
            String sonuc = tekMi_ciftMi(girilen);    
        }
        public static String tekMi_ciftMi(int sayi){
            if(sayi %2 == 0){
                return "Çift";
            }
            else{
                return "Tek";
            }
        }
    }
}