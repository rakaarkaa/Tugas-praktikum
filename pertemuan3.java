import java.util.Scanner;

public class pertemuan3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        /*
        membuat program utk menghitung total SSKM berdasarkan kegiatan dan poin SSKM dari kegiatan yang diinputkan.
        Kegiatan bisa diinput hingga 5 data
        
        output :
        Bimbingan karir - 5 poin
        Seminar AI - 3 poin
        Total : 8 poin
         */

        //input - inisialisasi variabel dan nilai default
        String namaKegiatan = "";
        int poinSSKM = 0, total = 0;

        //pengulangan data 5x > for
        //shortcut for > fori + enter/tab
        for (int i = 1; i < 6; i++) {
            //logika isi input
            System.out.println("Data ke : " + i);
            System.out.println("Nama Kegiatan : ");
            namaKegiatan = sc.nextLine();
            System.out.println("Poin SSKM : ");
            poinSSKM = sc.nextInt();
            System.out.println();
            sc.nextLine();

            //hitung totalnya = xxx
            total += poinSSKM; //total + poinSSKM
                                //0 = 0 + 3
                                //3 = 3 + 5
                                //dst




        }
        //output total SSKM
        System.out.println("Total : " + total);





        sc.close();

    }
    
}
