public class DiziTanimla {
    public static void main(String[] args){
        String[] isimler = {"Zafer","Yaman","Zeyd","İlter","Görkem","Nisa Gülbanu","Berkay Can"};
        System.out.println("Eleman Sayısı: " + isimler.length);
        System.out.println("--------------------------------");
        System.out.println("-------    Elemanlar     -------");
        System.out.println("--------------------------------");
        for(int i=0;i<isimler.length;i++){
            System.out.println((i+1) + ". " + isimler[i] + "(" + isimler[i].length() +")");
        }
    }
}