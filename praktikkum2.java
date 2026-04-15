import java.util.Scanner;
public class praktikkum2 {
    public static void main(String[] args) {

        //membuat vaariabel
        int nominal;
        int duapuluhribu, vduapuluhribu;
        int sepuluhribu, vsepuluhribu;
        int seribu, vseribu;
        int limaratus, vlimaratus;
        int duaratus, vduaratus;

    

        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan uang nominal = ");
        nominal = sc.nextInt();

        duapuluhribu = nominal/20000;
        vduapuluhribu = nominal%20000;

        sepuluhribu = vduapuluhribu/10000;
        vsepuluhribu = vduapuluhribu%10000;

        seribu = vsepuluhribu/1000;
        vseribu = vsepuluhribu%1000;

        limaratus = vseribu/500;
        vlimaratus = vseribu%500;

        duaratus = vlimaratus/200;
        vduaratus = vlimaratus%200;


        System.out.println("Pecahan 20.000 = " + duapuluhribu);
        System.out.println("Pecahan 10.000 = " + sepuluhribu);
        System.out.println("Pecahan 1.000 = " + seribu);
        System.out.println("Pecahan 500 = "+ limaratus);
        System.out.println("Pecahan 200 = "+ duaratus);



    }
    
}
