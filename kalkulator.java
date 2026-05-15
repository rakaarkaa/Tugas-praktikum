import java.util.Scanner;

public class kalkulator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan angka pertama = ");
        double a = sc.nextDouble();

        System.out.print("Masukkan angka kedua = ");
        double b = sc.nextDouble();

        System.out.print("Pilih operasi : - + / * : ");
        char op = sc.next().charAt(0);

        double hasil = 0;

        switch (op) {
            case '+':
                hasil = tambah (a , b);
                break;
            case '-' : 
            hasil = kurang (a, b);
                break;
            case '*':
                hasil = kali (a, b);
                break;
            case '/' :
                hasil = bagi (a, b);
                break;
        }
        System.out.print("Hasil = " + a + " " + op + " " + b + " = " + hasil );

    }
static double tambah(double a, double b){
    double hasil = a + b;
    return hasil;
}
static double kurang(double a, double b){
    double hasil = a - b;
    return hasil;
}
static double kali(double a, double b){
    double hasil = a * b;
    return hasil;
}
static double bagi(double a, double b){
    double hasil = a / b;
    return hasil;
}
        

            
        
    
}