package TemelKavramlar.DongulerleCiftSayilar;

import java.util.Scanner;

public class CiftSayiHesap {
    public static void main(String[] args) {

        Scanner inp = new Scanner(System.in);

        /*
        System.out.println("Cift sayilari yazdirmak icin son Sayiyi Giriniz: ");
        int SonSayi = inp.nextInt();

        for(int i=0; i<=SonSayi; i++)
        {
            if (i%2==0 || i==0 ) {

                System.out.println(i);

            }
        }

         */

        System.out.println("Girilen sayiya kadar 3 ve 4 e tam bolunen sayilarin ortalamasi : ");
        int sonSayi = inp.nextInt();
        int j = 0;
        int toplam = 0;
        for(int i=0; i<=sonSayi; i++)
        {
            if(i%3==0 && i%4==0)
            {
                System.out.println(i);
                j++;
                toplam += i;
            }

        }
        int average = toplam / j;
        System.out.println(average);




    }
}
