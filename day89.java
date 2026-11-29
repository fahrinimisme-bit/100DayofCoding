import java.util.Scanner;

public class day89 {
    static int hitungtotal(int harga, int jumlah) {
        int hasil = harga * jumlah;
        return hasil;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Masukkan harga barang   : ");
        int h = s.nextInt();
        System.out.print("Masukkan jumlah barang  : ");
        int j = s.nextInt();

        int total = hitungtotal(h, j);

        System.out.println("total bayarnya  :Rp " + total);
    }
}
