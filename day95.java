import java.util.Scanner;

public class day95 {
    static int penjumlahan(int a, int b) {
        return a + b;
    }

    static int pengurangan(int a, int b) {
        return a - b;
    }

    static int perkalian(int a, int b) {
        return a * b;
    }

    static int pembagian(int a, int b) {
        return a / b;
    }

    static int modulusbagi(int a, int b) {
        return a % b;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Masukkan bilangan pertama   : ");
        int a = s.nextInt();
        System.out.print("Masukkan bilangan kedua   : ");
        int b = s.nextInt();

        System.out.println("+  : " + penjumlahan(a, b));
        System.out.println("-  : " + pengurangan(a, b));
        System.out.println("*  : " + perkalian(a, b));
        System.out.println("/  : " + pembagian(a, b));
        System.out.println("%  : " + modulusbagi(a, b));

    }

}

