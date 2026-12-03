/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan8;

import java.util.Scanner;

class KonversiBiner {
    private int bilangan;

    public KonversiBiner(int bilangan) {
        this.bilangan = bilangan;
    }

    public String keBiner() {
        if (bilangan == 0) {
            return "0";
        }

        int temp = Math.abs(bilangan);
        StringBuilder biner = new StringBuilder();

        while (temp > 0) {
            int sisa = temp % 2;
            biner.insert(0, sisa);
            temp /= 2;
        }

        if (bilangan < 0) {
            biner.insert(0, "-");
        }
        return biner.toString();
    }
}

public class Tugas3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan bulat: ");
        int bil = input.nextInt();

        KonversiBiner konversi = new KonversiBiner(bil);
        System.out.println("Biner dari " + bil + " adalah: " + konversi.keBiner());
        input.close();
    }
}