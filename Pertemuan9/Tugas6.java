/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan9;

class Komik2 extends Produk{
    int banyak;
    public Komik2(String judul, String penulis, int banyak) {
        super(judul, penulis);
        this.banyak = banyak;
    }
    
    void getInfoProduk(){
            System.out.println(" komik " );
            System.out.println("Judul komik " + judul);
            System.out.println("Penulis komik " + penulis);
            System.out.println("Banyak Halamankomik " + banyak + "Lembar");
    }
    
}
class Games2 extends Produk{
    int waktu;
    public Games2(String judul, String penulis, int waktu) {
        super(judul, penulis);
        this.waktu = waktu;
    }
    
    void getInfoProduk(){
            System.out.println("Komik");
            System.out.println("Judul games : " + judul);
            System.out.println("Penulis games : " + penulis);
            System.out.println("Waktu games : " + waktu + "jam");
    }
    
}

public class Tugas6 {
    public static void main(String[] args) {
        System.out.println("Games");
        Komik2 k = new Komik2("Naruto", "Mashiki nakamoto",70);
        Games2 g = new Games2("Mobile legend", "Monton",2);
        
        g.getInfoProduk();
        System.out.println("     ");
        g.getInfoProduk();
    }
    
}

