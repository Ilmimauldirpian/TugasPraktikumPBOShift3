/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan9;

class Produk{
    protected String judul,penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
    
   
}

class Komik extends Produk{
    
    public Komik(String judul, String penulis) {
        super(judul, penulis);
    }
    
    void getInfoProduk(){
            System.out.println("Judul komik " + judul);
            System.out.println("Penulis komik " + penulis);
    }
    
}
class Games extends Produk{
    
    public Games(String judul, String penulis) {
        super(judul, penulis);
    }
    
    void getInfoProduk(){
            System.out.println("Komik");
            System.out.println("Judul games" + judul);
            System.out.println("Penulis games " + penulis);
    }
    
}

public class Tugas5 {
    public static void main(String[] args) {
        System.out.println("Games");
        Komik k = new Komik("Naruto", "Mashiki nakamoto");
        Games g = new Games("Mobile legend", "Monton");
        
        g.getInfoProduk();
        System.out.println("     ");
        g.getInfoProduk();
    }
    
}
