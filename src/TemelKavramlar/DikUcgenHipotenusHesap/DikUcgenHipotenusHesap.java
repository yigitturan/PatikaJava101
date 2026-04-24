package TemelKavramlar.DikUcgenHipotenusHesap;
import java.util.Scanner;

public class DikUcgenHipotenusHesap
{
    public static void main(String[] args) {
        // DIK KENARLAR ILE HIPOTENUS HESAPLAMA
        // degiskenlerin tanimlanmasi
        int dikKenarA;
        int dikKenarB;
        // inputlarin alinmasi
        Scanner inp = new Scanner(System.in);

        System.out.println(" dik ucgenin iki kenarinin uzunluklarini sirasi ile giriniz : ");
        dikKenarA = inp.nextInt();
        dikKenarB = inp.nextInt();

        double hipotenus = Math.sqrt((dikKenarA * dikKenarA) + (dikKenarB * dikKenarB));
        System.out.println("hipotenus uzunlugu : " + hipotenus);

        System.out.println(" yeni ucgen ile alan heesabi : ");

        // ODEV UC KENAR UZUNLUGU AL , UCGEN ALAN HESAPLA

        double kenarA,kenarB,kenarC ;
        System.out.println(" sirasi ile ucgenin 3 kenarinin uzunluklarini giriniz: ");
        kenarA = inp.nextInt();
        kenarB = inp.nextInt();
        kenarC = inp.nextInt();

        // ucgenin cevresi 2u
        double u = (kenarA + kenarB + kenarC) / 2 ;

        // ucgenin alaninin karesi
        double alaninKaresi = u * (u-kenarA) * (u-kenarB) * (u-kenarC);

        // ucgeenin alani
        double alan = Math.sqrt(alaninKaresi);
        System.out.println(" ucgenin alani : " + alan );








    }
}
