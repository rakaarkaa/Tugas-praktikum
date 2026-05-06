import java.util.Scanner;

public class nilaiUts {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int jumlah = 0;
        int total = 0;

        System.out.println("---Menghitung nilai UTS---");

        do {
            System.out.print("Masukkan jumlah mahasiswa (minimal 10) : ");
            jumlah = sc.nextInt();

        } while (jumlah < 10);

        sc.nextLine();

        String[] NIM = new String[jumlah];
        String[] nama = new String[jumlah];
        int[] nilai = new int[jumlah];
        String[] grade = new String[jumlah];

        //input nilai 

        for (int i = 0; i < jumlah; i++) {
            System.out.println("\nMahasiswa ke - " + (i+1));

            System.out.print("NIM = ");
            NIM[i] = sc.nextLine();

            System.out.print("Nama = ");
            nama[i] = sc.nextLine();

            System.out.print("Masukkan nilai UTS = ");
            nilai[i] = sc.nextInt();
            sc.nextLine();

            //penentuan grade 

            if (nilai[i] >= 80 && nilai[i] >=100){
                grade[i] = "A";
            } else if (nilai[i] >= 75 && nilai[i] >= 70) {
                grade[i] = "B+";
            } else if (nilai[i] >= 74 && nilai[i] >= 65) {
                grade[i] = "B";
            } else if (nilai[i] >= 64  && nilai[i] >= 60) {
                grade[i] = "C+";
            } else {
                grade[i] = "C";
            }

            if (nilai[i] >= 80 && nilai[i] >= 100){
                System.out.println("Berdasarkan nilai anda maka anda masuk di grade - " + grade[i]);
                System.out.println("keterangan =  " + "LULUS");
            } else if (nilai[i] >= 75 && nilai[i] >= 70){
                System.out.println("Berdasarkan nilai anda maka anda masuk di grade - " + grade[i]);
                System.out.println("keterangan =  " + "LULUS");
            } else if (nilai[i] >= 74 && nilai[i] >= 65){
                System.out.println("Berdasarkan nilai anda maka anda masuk di grade - " + grade[i]);
                System.out.println("keterangan =  " + "LULUS");
            } else if (nilai[i] >= 64 && nilai[i] >= 60){
                System.out.println("Berdasarkan nilai anda maka anda masuk di grade - " + grade[i]);
                System.out.println("keterangan =  " + "LULUS");
            } else if (nilai[i] < 60){
                System.out.println("Berdasarkan nilai anda maka anda masuk di grade - " + grade[i]);
                System.out.println("keterangan =  " + "GAGAL");
            } else {
                System.out.println("Tidak Valid");
            }



            System.out.println("------");

            





            }}}


    
    

