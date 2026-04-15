import java.util.Scanner;


public class transportasi {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //BUS = 50
        //MINI BUS = 15
        // MOBIL = 7
        //TOTAL = 278

        int bus, vbus, miniBus, vminiBus, mobil, vmobil, total, sisa;
        System.out.print("Masukkan total penumpang");
        total = sc.nextInt();

        bus = total/50;
        vbus = total%50;

        miniBus = vbus/15;
        vminiBus = vbus%15;

        mobil = vminiBus/7;
        vmobil = vminiBus%7;

        sisa = mobil;

        if (sisa != 0) {
            mobil++;

        }

        System.out.println("Junlah bus = " + bus);
        System.out.println("Jumlah Mini bus = " + miniBus);
        System.out.println("Jumlah mobil = " + mobil);
        System.out.println("Tambahan 1 mobil diisi dengan sisa penumpang yang berisi = " + sisa + " orang");
        sc.close();



    



    

        





        
        
    }
}