import java.util.Scanner;

public class PemeriksaanPasien {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int jumlahPasien = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.println("Periksa Pasien ke - " + i);

            jumlahPasien++;

            System.out.println("Apakah masih ada waktu? (ya/tdk)");
            String waktu = input.next();

            if (waktu.equalsIgnoreCase("tdk"))
                break;

            System.out.println("Total pasien yang diperiksa : " + jumlahPasien);


            
        }
            
        }

        

    
    }



