package TemelKavramlar.HesapMakinasi;

import java.util.Scanner;

public class HesapMakinasi {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);

        System.out.println("ilk sayiyi girin: ");
        int sayi1;
        sayi1 = inp.nextInt();

        System.out.println("ikinci sayiyi girin: ");
        int sayi2;
        sayi2 = inp.nextInt();

        System.out.println("1-toplama \n 2-cikarma \n 3-carpma \n 4-bolme ");
        System.out.print("Seciminiz: ");
        int select = inp.nextInt();

        switch (select) {

            case 1:
                System.out.println(sayi1 + sayi2);
                break;

            case 2:
                System.out.println(sayi1 - sayi2);
                break;

            case 3:
                System.out.println(sayi1 * sayi2);
                break;

            case 4:
                System.out.println(sayi1 / sayi2);
                break;

            default:
                System.out.println("Gecersiz islem");
        }





    }
}
