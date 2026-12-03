import java.util.Scanner;

public class day93 {
    static void cetak(String teks, int jumlah) {
        for (int i = 0; i <= jumlah; i++) {
            System.out.println(i + ". " + teks);
        }
}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

         System.out.print("Masukkan teks: ");
        String teks = sc.nextLine();
        System.out.print("Berapa kali dicetak: ");
        int jumlah = sc.nextInt();

        cetak(teks, jumlah);

    }

    }


