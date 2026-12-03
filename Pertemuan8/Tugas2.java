/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan8;
import java.util.Scanner;

class Pangkat {
    private double basis;
    private int eksponen;

    public Pangkat(double basis, int eksponen) {
        this.basis = basis;
        this.eksponen = eksponen;
    }

    public double hitungPangkat() {
        double hasil = 1;
        int absEksponen = Math.abs(eksponen);

        for (int i = 0; i < absEksponen; i++) {
            hasil *= basis;
        }

        if (eksponen < 0) {
            return 1.0 / hasil;
        }
        return hasil;
    }
}

public class Tugas2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan basis: ");
        double basis = input.nextDouble();
        System.out.print("Masukkan pangkat (eksponen): ");
        int eksponen = input.nextInt();

        Pangkat p = new Pangkat(basis, eksponen);
        System.out.println("Hasil " + basis + " ^ " + eksponen + " = " + p.hitungPangkat());
        input.close();
    }
}

