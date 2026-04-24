package TemelKavramlar.notoralamasihesap;
import java.util.Scanner;
public class notOrtalamaHesaplayici {
    public static void main(String[] args) {

        //Degiskenleri olustur
        int mat, fizik, kimya, turkce, tarih, muzik;
        double notOrtalama;

        // Scanner sinifimizi tanimladik
        Scanner inp = new Scanner(System.in);

        System.out.println("Lutfen Durumunuzu hesaplamak icin notlarinizi giriniz");

        // Kullanicidan degerleri al
        System.out.print("Matematik Notu: ");
        mat = inp.nextInt();

        System.out.print("Fizik Notu: ");
        fizik = inp.nextInt();

        System.out.print("Kimya Notu: ");
        kimya = inp.nextInt();

        System.out.print("Turkce Notu: ");
        turkce = inp.nextInt();

        System.out.print("Tarih Notu: ");
        tarih = inp.nextInt();

        System.out.print("Muzik Notu: ");
        muzik = inp.nextInt();

        notOrtalama = (mat + fizik + kimya + turkce + tarih + muzik) / 6.0 ;
        System.out.println("Ortalamaniz: "+ notOrtalama + " idir");

        // kosul ? dgoruysa : yanlissa
        String mesaj = (notOrtalama >= 60.0) ? "Sinifi Gecti" : "Sinifta Kaldi";
        System.out.println(mesaj);


    }
}
