import java.util.Scanner;

public class day90 {
static void anjay (String teddy){
System.out.println("halo ges nama saya " + teddy + " saya dari ngawi");
}   public static void main(String[] args) {
    Scanner s = new Scanner (System.in);
    System.out.println("Masukkan nama : ");
    String teddy = s.nextLine();

    anjay(teddy);
}
}
