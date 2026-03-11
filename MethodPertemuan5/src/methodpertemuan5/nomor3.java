package methodpertemuan5;

import java.util.Scanner;

public class nomor3 {

    // Method untuk menghitung faktorial
    public static int faktorial(int n) {
        int hasil = 1;

        for (int i = 1; i <= n; i++) {
            hasil *= i;
        }

        return hasil;
    }

    // Method untuk menampilkan proses perkalian
    public static void tampilPerkalian(int n) {
        for (int i = n; i >= 1; i--) {
            System.out.print(i);
            if (i > 1) {
                System.out.print("*");
            }
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nilai n: ");
        int n = input.nextInt();

        System.out.print(n + "! = ");

        if (n == 0) {
            System.out.println("1");
        } else {
            tampilPerkalian(n);
            System.out.println("=" + faktorial(n));
        }
    }
}
