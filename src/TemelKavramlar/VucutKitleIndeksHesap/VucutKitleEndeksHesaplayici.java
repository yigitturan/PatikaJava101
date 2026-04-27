package TemelKavramlar.VucutKitleIndeksHesap;

import java.util.Scanner;

public class VucutKitleEndeksHesaplayici {
    /*
    Vücut Kitle İndeksi Hesaplama

    Java ile kullanıcıdan boy ve kilo değerlerini alıp bir değişkene atayın. Aşağıdaki formüle göre kullanıcının "Vücut Kitle İndeks" değerini hesaplayıp ekrana yazdırın.

    Formül
    Kilo (kg) / Boy(m) * Boy(m)

    Çıktısı
    Lütfen boyunuzu (metre cinsinde) giriniz : 1,72
    Lütfen kilonuzu giriniz : 105
    Vücut Kitle İndeksiniz : 35.49215792320173
     */

    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);

        // degiskenler
        double kilo;
        double boy;
        double indeksSonuc;

        System.out.println(" lutfen boyunuzu (metre cinsinden) giriniz:");
        boy = inp.nextDouble();
        System.out.println(" lutfen kilonuzu (kg cinsinden) giriniz:");
        kilo = inp.nextDouble();
        indeksSonuc = kilo / (boy * boy);

        System.out.println(" Vucut kitle endeksiniz: " + indeksSonuc);






    }
}
