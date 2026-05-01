package TemelKavramlar.BitirmeMayinTarlasi;

import java.util.Scanner;

public class MineSweeper {

    Scanner inp = new Scanner(System.in);

     void run() {
        //degiskenlerin tanimi


        // programin acilisi ve kullanicidan matris istenmesi

         System.out.println("MAYIN TARLASI OYUNUNA HOS GELDIN , BASLAMAK ICIN LUTFEN ZORLUK SAYISINI GIR : ");
         int satir = inp.nextInt();
         int sutun = inp.nextInt();

         String[][] matris = new String[satir][sutun];

         // matrisi doldur
         for (int i=0; i< satir; i++){
             for(int j=0; j<sutun; j++) {
                 matris[i][j] = "-";
             }
         }

         //matrisi yazdir
         printMatris(matris);


         // mayinlarin hesaplanmasi ve eklenmesi

            // rastgele eleman secme
            int[] konum = SelectFromMatris(matris);

             int mayinX = konum[0];
             int mayinY = konum[1];






         System.out.println("Random mayin konumu :" + mayinX + " " + mayinY);
            System.out.println("Deger : " + matris[mayinX][mayinY]);

            // rastgele secilen elemanin degeri degistirme (mayin yapma)
            matris[mayinX][mayinY] = "*";
            System.out.println("Deger : " + matris[mayinX][mayinY]);


             //matrisi yazdir ( yeniden yazdiriyoruz ama bu sefer mayinlar yerini aliyor)
             printMatris(matris);

         int[] konum = SelectFromMatris(matris);

         int mayinX = konum[0];
         int mayinY = konum[1];

         System.out.println("Random mayin konumu :" + mayinX + " " + mayinY);
         System.out.println("Deger : " + matris[mayinX][mayinY]);

         // rastgele secilen elemanin degeri degistirme (mayin yapma)
         matris[mayinX][mayinY] = "*";
         System.out.println("Deger : " + matris[mayinX][mayinY]);


         //matrisi yazdir ( yeniden yazdiriyoruz ama bu sefer mayinlar yerini aliyor)
         printMatris(matris);




        // mayin tarlasi



        // oyuncuya saklanarak mayinlarin gosterilmesi


        //-----------------------OYNANIS------------------


        // kullanicidan kutucuk alma

        // mayin  secildi ise patlat - LOSE


        // mayin yok ise etraftaki mayinlara gore tepki ver - CONTINUE


        // mayin kalmadi ise oyunu kazan - WIN

    }

    // matrisi yazdirma
    void printMatris(String[][] matris){
        for (String[] row : matris) {
            for (String cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
    }

    // matristen rastgele eleman secme
    int[] SelectFromMatris(String[][] matris) {
        int mayinX = (int) (Math.random() * matris.length);
        int mayinY = (int) (Math.random() * matris[mayinX].length);

        return new int[]{mayinX, mayinY};
    }





}
