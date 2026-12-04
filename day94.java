import java.util.Scanner;

public class day94 {
    static void cetakstrukbelanja (String nama , int harga){
        System.out.println("nama barang : " + nama + " | " + " harga barang : " + harga);
    }
public static void main(String[] args) {
    Scanner s = new Scanner (System.in);
    System.out.println("masukkan nama barang    : ");
    String nama = s.nextLine();
    System.out.println("masukkan harga barang   : ");
    int harga = s.nextInt();
    cetakstrukbelanja(nama , harga);
}
}
