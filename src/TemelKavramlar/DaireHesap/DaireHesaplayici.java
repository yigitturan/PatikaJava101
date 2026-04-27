package TemelKavramlar.DaireHesap;

import java.util.Scanner;

public class DaireHesaplayici {
    /*
    Dairenin Alanını ve Çevresini Hesaplayan Program

Java ile yarı çapını kullanıcıdan aldığınız dairenin alanını ve çevresini hesaplayan programı yazın.

Alan Formülü : π * r * r;

Çevre Formülü : 2 * π * r;

Ödev
Yarıçapı r, merkez açısının ölçüsü 𝛼 olan daire diliminin alanı bulan programı yazınız.

𝜋 sayısını = 3.14 alınız.

Formül : (𝜋 * (r*r) * 𝛼) / 360
     */

    public static void main(String[] args) {

        Scanner inp = new Scanner(System.in);

        // daire dilimi icin degiskenler
        double r;
        double alpha;
        double pi = 3.14;

        // degiskenlerin input alinmasi
        System.out.println("dairenin yaricapini giriiz:");
        r = inp.nextDouble();
        System.out.println("daire diliminin merkez acisi ( alpha ) yi giriniz: ");
        alpha = inp.nextDouble();

        // daire dilim alan formul ile hesap:
        double formul = (pi * (r*r) * alpha) / 360.0;

        System.out.println("Daire diliminin alani : " + formul + " idir");


    }
}
