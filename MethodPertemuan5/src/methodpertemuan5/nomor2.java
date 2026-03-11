package methodpertemuan5;

import java.util.Scanner;

public class nomor2 {

    // Method untuk menghitung jumlah bilangan ganjil
    public static int hitungGanjil(int awal, int akhir) {
        int jumlah = 0;

        for (int i = awal; i <= akhir; i++) {
            if (i % 2 != 0) { // cek bilangan ganjil
                jumlah++;
            }
        }

        return jumlah;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan batas awal: ");
        int batasAwal = input.nextInt();

        System.out.print("Masukkan batas akhir: ");
        int batasAkhir = input.nextInt();

        int hasil = hitungGanjil(batasAwal, batasAkhir);

        System.out.println("Jumlah bilangan ganjil = " + hasil);
    }
}