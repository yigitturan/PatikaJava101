package TemelKavramlar.KdvTutarHesap;
import java.net.SocketOption;
import java.util.Scanner;

public class KdvTutarHesaplayici {
    public static void main(String[] args) {


        Scanner inp = new Scanner(System.in);

        // Degiskenlerin tanimlanmasi
        double fiyat;
        double kdvTutar;
        double kdvDahilFiyat;
        double kdvOran;

        //ham fiyat
        System.out.println("KDV dahil fiyati hesaplamak icin ham fiyati giriniz: ");
        fiyat = inp.nextDouble();

        System.out.println(" fiyat : " + fiyat);

        // kdv orani hesap
        kdvTutar = (fiyat > 1000) ?  fiyat * 0.18 : fiyat * 0.8 ;
        kdvOran = (fiyat > 1000) ?  0.18 : 0.8 ;

        System.out.println(" kdv orani : " + kdvOran );

        System.out.println(" kdv tutari  : " + kdvTutar);

        kdvDahilFiyat = fiyat + kdvTutar;

        System.out.println(" kdv dahil fiyat tutari  : " + kdvDahilFiyat);








    }
}
