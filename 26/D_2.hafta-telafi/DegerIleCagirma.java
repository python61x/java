public class DegerIleCagirma {

    public static void sayiyiDegistir(int x) {
        x = x + 50; // Sadece metodun kendi kopyası değişir
        System.out.println("Metodun içindeki x: " + x);
    }

    public static void main(String[] args) {
        int asilSayi = 10;
        System.out.println("Metot çağrılmadan önce asilSayi: " + asilSayi); // 10

        sayiyiDegistir(asilSayi); // 10 değeri kopyalanarak gönderildi

        System.out.println("Metot çağrıldıktan sonra asilSayi: " + asilSayi); // HALA 10!
    }
}