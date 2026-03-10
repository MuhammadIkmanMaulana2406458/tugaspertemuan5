import java.util.Scanner;

public class No3Genap {

    static int hitungPBT(int a, int b) {
        int x = a;
        int y = b;
        while (y != 0) {
            int sisa = x % y;
            x = y;
            y = sisa;
        } //end while
        return x;
    } //end method hitungPBT

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan a: ");
        int a = input.nextInt();

        System.out.print("Masukkan bilangan b: ");
        int b = input.nextInt();

        int hasil = hitungPBT(a, b);
        System.out.println("PBT dari " + a + " dan " + b + " = " + hasil);

        input.close();
    } //end method main
} //end class No3Genap