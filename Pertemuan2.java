import java.util.Scanner;
public class Pertemuan2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //input : nama pesanan, no meja,total,
        //jumlahpesan, jenis pesan 
        String namaPesanan = "";
        String noMeja = "", jenisPesanan = "";
        int jumlahPesan = 0, total = 0, harga = 0;

        System.out.println("Nama Pemesanan : ");
        namaPesanan = scanner.nextLine();
        //input nama pesanan
        System.out.println("---Menu Mie Wacoan---");
        System.out.println("1. Mie Gacoan"); //duplicate : alt+shift+panahbawah
         System.out.println("2. Mie Hompimpa"); 
          System.out.println("3. Mie Suit"); 
           System.out.println("4. Dimsum"); 
            System.out.println("5. Menu Minuman"); 
            System.out.print("Pilih Menu : ");
            int pilih = scanner.nextInt();
            
            //cek kondisi dengan integer
            if (pilih == 1 || pilih == 2) {
                System.out.println("Pilih level (1-8):");
                String level = scanner.nextLine();
                scanner.nextLine();
                harga = 13000;
                System.out.println("Jumlah Pesan : ");
                jumlahPesan = scanner.nextInt();
                


                
            } else {
                System.out.println("Nama Pesanan : ");
                String pesanan = scanner.nextLine();
                
            }




        namaPesanan = scanner.nextLine();
        System.out.println("Jenis Pesanan : \n 1. Dine in \n 2. Take away  "); //\n = enter baris
        jenisPesanan = scanner.nextLine();

        //cek string (equals / equalsIgnoreCase)
        //equals = case sensitive (memperhatikan besar/kecil huruf)
        //equalIgnoreCase = case non sennsitive (kebalikan dari equals)
        if (jenisPesanan.equalsIgnoreCase("Dine in")) {
            System.out.println("No meja : ");
            noMeja = scanner.nextLine();
            total = harga * jumlahPesan;
            System.out.println("Total : " + total);
            


        } else {
            System.out.println("---Take away---");
            total = (harga * jumlahPesan) + 2000;
            System.out.println("Total : " + total);
            



        }




        


        

        scanner.close();
    }
}


