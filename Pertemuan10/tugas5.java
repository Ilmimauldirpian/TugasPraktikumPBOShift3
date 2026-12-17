/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan10;
class Produk {
    protected String judul, penulis;

    public Produk() {}

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public String getInfoProduk() {
        return "Judul: " + judul + ", Penulis: " + penulis;
    }
}

class Komik2 extends Produk {
    int banyak;

    public Komik2(String judul, String penulis, int banyak) {
        super(judul, penulis);
        this.banyak = banyak;
    }

    @Override
    public String getInfoProduk() {
        return "Komik\n"
                + "Judul komik : " + getJudul() + "\n"
                + "Penulis komik : " + getPenulis() + "\n"
                + "Banyak Halaman komik : " + banyak + " Lembar";
    }
}

class Games2 extends Produk {
    int waktu;

    public Games2(String judul, String penulis, int waktu) {
        super(judul, penulis);
        this.waktu = waktu;
    }

    @Override
    public String getInfoProduk() {
        return "Games\n"
                + "Judul games : " + getJudul() + "\n"
                + "Penulis games : " + getPenulis() + "\n"
                + "Waktu games : " + waktu + " jam";
    }
}

public class tugas5 {
    public static void main(String[] args) {
        Komik2 k = new Komik2("Naruto", "Mashiki nakamoto", 70);
        Games2 g = new Games2("Mobile legend", "Monton", 2);

        g.setPenulis("Moonton");

        System.out.println(k.getInfoProduk());
        System.out.println();
        System.out.println(g.getInfoProduk());
    }
}