import java.util.Scanner;

public class No2Genap {

    static int hitungJumlahGenap(int batasAwal, int batasAkhir) {
        int jumlah = 0;
        for (int i = batasAwal; i <= batasAkhir; i++) {
            if (i % 2 != 0) {
                continue;
            } //end if
            jumlah += i;
        } //end for
        return jumlah;
    } //end method hitungJumlahGenap

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan batas awal: ");
        int batasAwal = input.nextInt();

        System.out.print("Masukkan batas akhir: ");
        int batasAkhir = input.nextInt();

        int hasil = hitungJumlahGenap(batasAwal, batasAkhir);
        System.out.println("Jumlah deret bilangan genap = " + hasil);

        input.close();
    } //end method main
} //end class No2Genap