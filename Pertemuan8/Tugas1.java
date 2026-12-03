
package Pertemuan8;
import java.util.Scanner;

class Faktorial {
    private int angka;

    public Faktorial(int angka) {
        this.angka = angka;
    }

    public long hitungFaktorial() {
        long hasil = 1;
        for (int i = 2; i <= angka; i++) {
            hasil *= i;
        }
        return hasil;
    }
}

public class Tugas1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan bulat (>= 0): ");
        int n = input.nextInt();

        if (n < 0) {
            System.out.println("Faktorial tidak terdefinisi untuk bilangan negatif.");
        } else {
            Faktorial f = new Faktorial(n);
            System.out.println("Hasil " + n + "! = " + f.hitungFaktorial());
        }
        input.close();
    }
}