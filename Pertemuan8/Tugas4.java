/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan8;

class Kasir {
    private double hargaBarang;
    private int jumlahBarang;
    private double diskonPersen;

    // 1. Hanya harga barang saja (jumlah = 1, diskon = 0%)
    public Kasir(double hargaBarang) {
        this(hargaBarang, 1, 0.0);
    }

    // 2. Harga barang dan jumlah barang saja (diskon = 0%)
    public Kasir(double hargaBarang, int jumlahBarang) {
        this(hargaBarang, jumlahBarang, 0.0);
    }

    // 3. Data keseluruhan diisi lengkap (harga, jumlah, diskon %)
    public Kasir(double hargaBarang, int jumlahBarang, double diskonPersen) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskonPersen = diskonPersen;
    }

    public double hitungTotalHarga() {
        double subtotal = hargaBarang * jumlahBarang;
        double potongan = subtotal * (diskonPersen / 100.0);
        return subtotal - potongan;
    }

    public void tampilkanStruk() {
        System.out.println("Harga Barang : Rp" + hargaBarang);
        System.out.println("Jumlah Barang: " + jumlahBarang);
        System.out.println("Diskon       : " + diskonPersen + "%");
        System.out.println("Total Bayar  : Rp" + hitungTotalHarga());
        System.out.println("------------------------------------");
    }
}

public class Tugas4 {
    public static void main(String[] args) {
        Kasir transaksi1 = new Kasir(15000);
        Kasir transaksi2 = new Kasir(15000, 3);
        Kasir transaksi3 = new Kasir(15000, 3, 10);

        System.out.println("=== Transaksi 1 (Harga saja) ===");
        transaksi1.tampilkanStruk();

        System.out.println("=== Transaksi 2 (Harga & Jumlah) ===");
        transaksi2.tampilkanStruk();

        System.out.println("=== Transaksi 3 (Harga, Jumlah & Diskon) ===");
        transaksi3.tampilkanStruk();
    }
}