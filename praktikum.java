import java.util.Scanner;
public class praktikum {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //input nom uang
        System.out.print("Masukkan Nominal = ");
        int nominal = input.nextInt();
        System.out.println("------------------------------");

        int sisa = nominal;

        //menghitung duapuluhribu
        int duaPuluhRibu = sisa / 20000;
        sisa =  sisa % 20000;

        //menghitung sepuluhribu
        int sepuluhRibu = sisa / 10000;
        sisa = sisa % 10000;

        //mennghitung seribuan
        int seribu = sisa / 1000;
        sisa = sisa % 1000;

        //menghitung limaratusan
        int limaRatusan = sisa / 500;
        sisa = sisa % 500;

        //menghitung duaratusan 
        int duaRatusan = sisa / 200;
        sisa = sisa % 200;

        //menghitung seratusan 
        int seRatusan = sisa / 100;
        sisa = sisa % 100;

        System.out.println("Dua puluh ribuan = " + duaPuluhRibu);
        System.out.println("Sepuluh ribuan = " + sepuluhRibu);
        System.out.println("Seribuan = " + seribu);
        System.out.println("Lima ratusan = " + limaRatusan);
        System.out.println("Dua ratusan = " + duaRatusan);
        System.out.println("Seratusan = " + seRatusan);
        



    

        

    }

}