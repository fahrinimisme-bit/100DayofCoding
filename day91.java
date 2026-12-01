import java.util.Scanner;

public class day91 {
    static boolean bolehnaik(int tinggi) {
        if (tinggi >= 160) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Masukkan TB : ");
        int tinggi = s.nextInt();
        boolean hasil = bolehnaik(tinggi);
        if (hasil) {
            System.out.println("diizinkan masuk tama tama");

        } else {
            System.out.println("tidak diizinkan wok tinggi mu kurang");
            System.out.println("tapi kalo mau jual sawah mu 1 hektare bisa tembus itu");
        }
    }
}
