import java.util.Scanner;

public class day92 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Masukkan TB  (dengan bil. desimal) : ");
        double TB = s.nextDouble();
        System.out.println("jika dipaskan keatas   : " + Math.ceil(TB));
        System.out.println("jika dipaskan kebawah    : " + Math.floor(TB));
        System.out.println("jika digenapkan    : " + Math.round(TB));
    }
}
