package TemelKavramlar.ManavKasaProgrami;

import java.util.Scanner;

public class ManavKasaProgram {
    /*
    Manav Kasa Programı

        Java ile kullanıcıların manavdan almış oldukları ürünlerin kilogram değerlerine göre toplam tutarını ekrana yazdıran programı yazın.

        Meyveler ve KG Fiyatları

        Armut : 2,14 TL
        Elma : 3,67 TL
        Domates : 1,11 TL
        Muz: 0,95 TL
        Patlıcan : 5,00 TL
        Örnek Çıktı;

        Armut Kaç Kilo ? :0
        Elma Kaç Kilo ? :1
        Domates Kaç Kilo ? :1
        Muz Kaç Kilo ? :2
        Patlıcan Kaç Kilo ? :3
        Toplam Tutar : 21.68 TL

     */

    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);

        // fiyat arsivi

        double Armut = 2.14;
        double Elma = 3.67;
        double Domates = 1.11;
        double Muz = 0.95;
        double Patlican = 5.00;

        double miktar;

        System.out.println("Armut kac kilo ?");
        miktar = inp.nextDouble();
        System.out.println("Aldiginiz armutun fiyati:"  + miktar*Armut);

        double fiyat1 = miktar*Armut;

        System.out.println("Elma kac kilo ?");
        miktar = inp.nextDouble();
        System.out.println("Aldiginiz elmanin fiyati:"  + miktar*Elma);
        double fiyat2 = miktar*Elma;

        System.out.println("Domates kac kilo ?");
        miktar = inp.nextDouble();
        System.out.println("Aldiginiz dometes fiyati:"  + miktar*Domates);
        double fiyat3 = miktar*Domates;

        System.out.println("Muz kac kilo ?");
        miktar = inp.nextDouble();
        System.out.println("Aldiginiz Muz fiyati:"  + miktar*Muz );
        double fiyat4 = miktar*Muz;

        System.out.println("Patlican kac kilo ?");
        miktar = inp.nextDouble();
        System.out.println("Aldiginiz Patlican fiyati:"  + miktar*Patlican);
        double fiyat5 = miktar*Patlican;

        double Toplam = fiyat1 + fiyat2 + fiyat3 + fiyat4 + fiyat5;
        System.out.println("Toplam Tutar: " + Toplam);










    }


}
