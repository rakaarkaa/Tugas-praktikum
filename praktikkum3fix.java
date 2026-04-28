import java.util.Scanner;

public class praktikkum3fix {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Bilangan Ganjil = ");
        int n = input.nextInt();

        // cek ganjil atau tidak
        if (n % 2 == 1) {

            // baris pertama
            for (int i = 1; i <= n; i++) {
                System.out.print(i);
            }
            System.out.println();

            // bagian tengah
            for (int i = 1; i <= n; i++) {
                System.out.println( " " + i);
            }

            // baris terakhir
            for (int i = 1; i <= n; i++) {
                System.out.print(i);
            }

        } else {
            System.out.println("Input harus bilangan ganjil");
        }

        input.close();
    }
}