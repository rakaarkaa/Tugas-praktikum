import java.util.Scanner;

public class tiketSurabayaZoo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] kategori = null;
        int[] harga = null;
        int menu = 0;
        int jumlahData = 0;
        int total = 0;
        int jumlahTiket = 0;

        do {
            System.out.print(" ");
            System.out.println("----Pemesanan Tiket Surabaya Zoo----");
            System.out.println("1.) Input Kategori dan Harga ");
            System.out.println("2.) Input Jumlah Beli ");
            System.out.println("3.) Hitung Total ");
            System.out.println("4.) Keluar Program ");
            System.out.print("Pilih Menu : ");
            menu = sc.nextInt();

            switch (menu) {
                case 1:
                    System.out.print("Masukkan jumlah kategori : ");
                    jumlahData = sc.nextInt();

                    kategori = new String[jumlahData];
                    harga = new int[jumlahData];

                    for (int i = 0; i < jumlahData; i++) {
                        System.out.print("Masukkan Kategori " + (i+1) + " : ");
                        kategori[i] = sc.next(); //jangan gunakan spasi

                        System.out.print("Masukkan Harga : ");
                        harga[i] = sc.nextInt();
                    }
                    break;

                case 2:
                    if (jumlahData == 0) {
                        System.out.print("Silahkan Input Kategori dan Harga Terlebih Dahulu. ");

                    } else {
                        
                        for (int i = 0; i < jumlahData; i++) {
                            System.out.print("Jumlah Beli untuk " + kategori[i] + " : ");
                            int jumlahBeli = sc.nextInt();
                            total += jumlahBeli*harga[i];
                        }
                    }
                    break;

                case 3:
                    System.out.println("Total belanja kamu : " + total);

                case 4:
                    // keluar program

                    System.out.println("---------------------------------------------");
                    System.out.println("Terimakasih telah mengggunakan layanan kami");
                    System.exit(0);

                    // jika user memasukkan menu yang salah maka muncul :
                    System.out.print("Mohon maaf menu yang anda masukkan tidak valid");
            }
        } while (true);

    }

}
