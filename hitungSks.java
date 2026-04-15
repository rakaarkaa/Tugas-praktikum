import java.util.Scanner;

public class hitungSks {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        double Bindo, SIM, DAM, MATBIS, BD, PEMDAS, SISDM, PEMDIG  , totalBobot;
        double sksBindo = 2, sksSIM = 2, sksDAM = 3, sksMATBIS = 3, sksBD = 3, sksPEMDAS = 3, sksSISDM = 2, sksPEMDIG = 2;
        int totalSKS;

        System.out.println("---Menghitung IP Semester---");

        System.out.println("---Nilai Bahasa Indonesia--- :");
        Bindo = input.nextInt();

        System.out.println("---Nilai Sistem Informasi Manajemen--- :");
         SIM = input.nextInt();

         System.out.println("---Nilai Desain Antar Muka--- :");
         DAM = input.nextInt();

         System.out.println("---Nilai Matematika Bisnis--- :");
         MATBIS = input.nextInt();

         System.out.println("---Nilai Basis Data--- :");
         BD = input.nextInt();

          System.out.println("---Nilai Pemrogramman Dasar--- :");
          PEMDAS = input.nextInt();

          System.out.println("---Nilai Sistem Informasi SDM--- :");
          SISDM = input.nextInt();

          System.out.println("---Nilai Pemasaran Digital--- :");
          PEMDIG = input.nextInt();

          totalSKS = 2 + 2 + 3 + 3 + 3 + 3 + 2 + 2;

          if (Bindo >= 85) {
            Bindo = 4.0;
          } else if (Bindo >= 80) {
            Bindo = 3.5;
          } else if (Bindo >= 75) {
            Bindo = 3.0;
          } else if (Bindo >= 70) {
            Bindo = 2.5;
          } else if (Bindo >= 65) {
            Bindo = 2.0;
          } else if (Bindo >= 60) {
            Bindo = 1.5;
          } else if (Bindo >= 55) {
            Bindo = 1.0;
          } else {
            Bindo = 0.0;
          }

           if (SIM >= 85) {
            SIM = 4.0;
          } else if (SIM >= 80) {
            SIM = 3.5;
          } else if (SIM >= 75) {
            SIM = 3.0;
          } else if (SIM >= 70) {
            SIM = 2.5;
          } else if (SIM >= 65) {
            SIM = 2.0;
          } else if (SIM >= 60) {
            SIM = 1.5;
          } else if (SIM >= 55) {
            SIM = 1.0;
          } else {
            SIM = 0.0;
          }

           if (DAM >= 85) {
            DAM = 4.0;
          } else if (DAM >= 80) {
            DAM = 3.5;
          } else if (DAM >= 75) {
            DAM = 3.0;
          } else if (DAM >= 70) {
            DAM = 2.5;
          } else if (DAM >= 65) {
            DAM = 2.0;
          } else if (DAM >= 60) {
            DAM = 1.5;
          } else if (DAM >= 55) {
            DAM = 1.0;
          } else {
            DAM = 0.0;
          }

           if (MATBIS >= 85) {
            MATBIS = 4.0;
          } else if (MATBIS >= 80) {
            MATBIS = 3.5;
          } else if (MATBIS >= 75) {
            MATBIS = 3.0;
          } else if (MATBIS >= 70) {
            MATBIS = 2.5;
          } else if (MATBIS >= 65) {
            MATBIS = 2.0;
          } else if (MATBIS >= 60) {
            MATBIS = 1.5;
          } else if (MATBIS >= 55) {
            MATBIS = 1.0;
          } else {
            MATBIS = 0.0;
          }

           if (BD >= 85) {
            BD = 4.0;
          } else if (BD >= 80) {
            BD = 3.5;
          } else if (BD >= 75) {
            BD = 3.0;
          } else if (BD >= 70) {
            BD = 2.5;
          } else if (BD >= 65) {
            BD = 2.0;
          } else if (BD >= 60) {
            BD = 1.5;
          } else if (BD >= 55) {
            BD = 1.0;
          } else {
            BD = 0.0;
          }
            
           if (PEMDAS >= 85) {
            PEMDAS = 4.0;
          } else if (PEMDAS >= 80) {
            PEMDAS = 3.5;
          } else if (PEMDAS >= 75) {
            PEMDAS = 3.0;
          } else if (PEMDAS >= 70) {
            PEMDAS = 2.5;
          } else if (PEMDAS >= 65) {
            PEMDAS = 2.0;
          } else if (PEMDAS >= 60) {
            PEMDAS = 1.5;
          } else if (PEMDAS >= 55) {
            PEMDAS = 1.0;
          } else {
            PEMDAS = 0.0;
          }

           if (SISDM >= 85) {
            SISDM = 4.0;
          } else if (SISDM >= 80) {
            SISDM = 3.5;
          } else if (SISDM >= 75) {
            SISDM = 3.0;
          } else if (SISDM >= 70) {
            SISDM = 2.5;
          } else if (SISDM >= 65) {
            SISDM = 2.0;
          } else if (SISDM >= 60) {
            SISDM = 1.5;
          } else if (SISDM >= 55) {
            SISDM = 1.0;
          } else {
            SISDM = 0.0;
          }

           if (PEMDIG >= 85) {
            PEMDIG = 4.0;
          } else if (PEMDIG >= 80) {
            PEMDIG = 3.5;
          } else if (PEMDIG >= 75) {
            PEMDIG = 3.0;
          } else if (PEMDIG >= 70) {
            PEMDIG = 2.5;
          } else if (PEMDIG >= 65) {
            PEMDIG = 2.0;
          } else if (PEMDIG >= 60) {
            PEMDIG = 1.5;
          } else if (PEMDIG >= 55) {
            PEMDIG = 1.0;
          } else {
            PEMDIG = 0.0;
          }

          totalBobot =  Bindo * 2 + SIM * 2 + DAM * 3 + MATBIS * 3 + BD * 3 + PEMDAS * 3 + SISDM * 2 + PEMDIG * 2;

          double ip = totalBobot/totalSKS;

          int SKSAnda= 0;

          if (ip >= 3.5) {
            SKSAnda = 24;
          } else if (ip >= 3.0 && ip < 3.5) {
            SKSAnda = 22;
          } else if (ip >= 2.0 && ip < 3.0) {
            SKSAnda = 20;
          } else if (ip < 2.0) {
            SKSAnda = 18;
          }

          if (ip >= 3.5){
          System.out.println("Berdasarkan nilai anda maka IP Semester anda adalah : " + ip);
          System.out.println("Jumlah SKS yang Harus Dipenuhi Adalah : " + SKSAnda);
          } else if (ip >= 3.0) {
          System.out.println("Berdasarkan nilai anda maka IP Semester anda adalah : " + ip);
          System.out.println("Jumlah SKS yang Harus Dipenuhi Adalah : " + SKSAnda);
          } else if (ip >= 2.0) {
          System.out.println("Berdasarkan nilai anda maka IP Semester anda adalah : " + ip);
          System.out.println("Jumlah SKS yang Harus Dipenuhi Adalah : " + SKSAnda);
          } else if (ip >= 1.0) {
          System.out.println("Berdasarkan nilai anda maka IP Semester anda adalah : " + ip);
          System.out.println("Jumlah SKS yang Harus Dipenuhi Adalah : " + SKSAnda);
          } else {
          System.out.println("Berdasarkan nilai anda maka IP Semester anda adalah : " + ip);
          System.out.println("Jumlah SKS yang Harus Dipenuhi Adalah : " + SKSAnda);
          System.out.println("Keterangan : " + "GAGAL");
          }


          input.close();

      

    }


}

     