public class Arama {

    // Dizide aranan elemanın indeksini bulan metot (Bulamazsa -1 döner):
    public static int elemanAra(int[] dizi, int aranan) {
        //                       sayılar        999
        for (int i = 0; i < dizi.length; i++) {
            if (dizi[i] == aranan) {
                // Eleman bulundu! Kalan elemanlara hiç bakmadan ANINDA indeksi döndür ve çık:
                return i+1;
            }
        }
        // Döngü baştan sona bitti ve eleman bulunamadıysa buraya gelinir:
        return -1;
    }

    public static void main(String[] args) {
        int[] sayilar = {12, 45, 78, 23, 56, 89};

        int sonuc = elemanAra(sayilar, 23);
        System.out.println("23 sayısının sırası: " + sonuc); // 3
        sonuc = elemanAra(sayilar, 45);
        System.out.println("45 sayısının sırası: " + sonuc); // 3

        int bulunamayan = elemanAra(sayilar, 999);
        System.out.println("999 sayısı bulundu mu?: " + bulunamayan); // -1
    }
}