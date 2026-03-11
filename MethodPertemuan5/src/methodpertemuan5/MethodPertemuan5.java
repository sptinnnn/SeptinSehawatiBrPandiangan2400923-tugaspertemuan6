package methodpertemuan5;

import java.util.Scanner;

public class MethodPertemuan5 {

    // Method untuk menghitung jumlah deret
    public static int hitungJumlah(int n) {
        int jumlah = 0;
        for (int i = 1; i <= n; i++) {
            jumlah += i;
        }
        return jumlah;
    }

    // Method untuk menampilkan deret
    public static void tampilDeret(int n) {
        for (int i = 1; i <= n; i++) {
            System.out.print(i);
            if (i < n) {
                System.out.print("+");
            }
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nilai N: ");
        int N = input.nextInt();

        tampilDeret(N);
        System.out.println("=" + hitungJumlah(N));
    }
}