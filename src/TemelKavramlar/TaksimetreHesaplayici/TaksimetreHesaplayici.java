package TemelKavramlar.TaksimetreHesaplayici;

import java.util.Scanner;

public class TaksimetreHesaplayici {

    public static void main(String[] args) {



    /*Taksimetre Programı

Java ile gidilen mesafeye (KM) göre taksimetre tutarını ekrana yazdıran programı yazın.

Taksimetre KM başına 2.20 TL tutmaktadır.
Minimum ödenecek tutar 20 TL'dir. 20 TL altında ki ücretlerde yine 20 TL alınacaktır.
Taksimetre açılış ücreti 10 TL'dir.
*/
        Scanner inp = new Scanner(System.in);
        double taksimetre;
        double kmTutarDeger = 2.20;

        double minTutar = 20.0;
        double gidilenYol;

        System.out.println("Taksimetre hesaplayiciya hosgeldiniz, 20 tl altindaki tutarlar acilis ucreti olarak otomatik sekilde 20 tl ye sabitlenmistir.");

        System.out.println("gidilen yolu giriniz: ");
        gidilenYol = inp.nextDouble();


        taksimetre = (gidilenYol * kmTutarDeger);


        if (taksimetre < minTutar) {
            taksimetre = minTutar;
        }
        System.out.println("gidilen mesafe :" + gidilenYol + " km ye gore"+ " odeyeceginiz taksimetre tutari : " + taksimetre + " TL idir");

    }
}
