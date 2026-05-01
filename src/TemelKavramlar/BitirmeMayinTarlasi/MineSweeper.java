package TemelKavramlar.BitirmeMayinTarlasi;

import java.util.Scanner;

public class MineSweeper {

    Scanner inp = new Scanner(System.in);

     void run() {
        //degiskenlerin tanimi
        boolean oyunDevam = true;

        // programin acilisi ve kullanicidan matris istenmesi

         System.out.println("MAYIN TARLASI OYUNUNA HOS GELDIN , BASLAMAK ICIN LUTFEN ZORLUK SAYISINI GIR : ");
         int satir = inp.nextInt();
         int sutun = inp.nextInt();

         int hucreSayisi = satir *sutun;

         int mayinSayisi = hucreSayisi/4;
         int hucreMayinBilgi = 0;

         String[][] mayinliMatris = new String[satir][sutun]; // gerçek mayınlar burada
         String[][] oyunMatris = new String[satir][sutun];    // oyuncunun gördüğü alan

         // matrisi doldur
         for (int i=0; i< satir; i++){
             for(int j=0; j<sutun; j++) {
                 mayinliMatris[i][j] = "-";
                 oyunMatris[i][j] = "-";

             }
         }



         //matrisi yazdir
          printMatris(oyunMatris);


         // mayinlarin hesaplanmasi ve eklenmesi

            // rastgele eleman secme
                // loop ile mayin sayisini hesaplama
                for(int i=0; i< mayinSayisi; i++){

                    int[] konum = SelectFromMatris(mayinliMatris);

                    int mayinX = konum[0];
                    int mayinY = konum[1];

                   // System.out.println("Random mayin konumu :" + mayinX + " " + mayinY);
                   //  System.out.println("Deger : " + matris[mayinX][mayinY]);

                    // rastgele secilen elemanin degeri degistirme (mayin yapma)
                    mayinliMatris[mayinX][mayinY] = "*";
                }



        // oyuncuya saklanarak mayinlarin gosterilmesi
         //--  bunu saglamak icin ustteki mayinli tarla bastirilmaz ilk olan bastirilir--




        //-----------------------OYNANIS------------------


        // kullanicidan kutucuk alma
         System.out.println("Lutfen kutucuk seciniz  (X,Y) : ");
         satir = inp.nextInt();
         sutun = inp.nextInt();


        // mayin  secildi ise patlat - LOSE
         while(oyunDevam) {
             if (mayinliMatris[satir][sutun].equals("*")) {
                 System.out.println("MAYINA BASTINIZ");
                 System.out.println("GAME OVER");
                 printMatris(mayinliMatris);
                 oyunDevam = false;
             } else {


                 for(int i = satir-1; i<= satir+1; i++  ){
                     for(int j=sutun-1; j<= sutun+1; j++){

                         //eger hucre disinda ise zaten mayin olamaz bozulmadan pas gec
                         if (i < 0 || i >= mayinliMatris.length || j < 0 || j >= mayinliMatris[0].length) {
                             continue;
                         }
                         if(mayinliMatris[i][j].equals("*")){

                             hucreMayinBilgi++;
                         }


                     }
                     oyunMatris[satir][sutun] = String.valueOf(hucreMayinBilgi);
                 }
                 printMatris(oyunMatris);
                 System.out.println("Lutfen kutucuk seciniz  (X,Y) : ");
                 satir = inp.nextInt();
                 sutun = inp.nextInt();



             }

         }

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
