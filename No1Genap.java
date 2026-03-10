import java.util.Scanner;

public class No1Genap {

    static void cetakTeks(int N) {
        for (int i = 1; i <= N; i++) {
            System.out.println("Saya senang belajar bahasa Java");
        } //end for
    } //end method cetakTeks

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nilai N: ");
        int N = input.nextInt();

        cetakTeks(N);

        input.close();
    } //end method main
} //end class No1Genap