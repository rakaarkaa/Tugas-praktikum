import java.util.Scanner;

public class luasPersegi {
    //variabel class level = variabel yang bisa digunakan disemua blok kode 
    //keyword static
    static int pj, lb;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        

        //memanggil fungsi 
        int panjang = 0;
        int lebar = 0;

        System.out.print("Masukkan panjang (cm) : ");
        pj = sc.nextInt();
        System.out.print("Masukkan lebar (cm) : ");
        lb = sc.nextInt();
        System.out.println(); //baris kosong

        System.out.print("Luas Persegi Panjang : " + hitungLuas(pj, lb));

    }

    //membuat fungsi 
    //tipe data pada parameter sama dengan tipe data pada fungsi
    //rumus = panjang * lebar
    //static int hitungLuas(int p, int l){
        //int luas = p * l; //hasil dari rumus  yang sdihitung dari user
        //return luas; //hasil luas akan terus dikembalikan nilainya
    //}

    //overloading function : pembuatan fungsi dengan nama yang sama tapi dengan jumlah parameter yang berbeda

    //fungsi hitung luas tapi tanpa parameter
    static int hitungLuas(int pj, int lb){
        //variabel global >> class level 
        int luas = pj * lb;
        return luas;
    }
    
}
