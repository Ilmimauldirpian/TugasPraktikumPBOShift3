
package Pertemuan9;

class BangunDatar{
    protected double alas,tinggi;
    private double sisi;
    
    //ini mah untuk tugas 3
     public BangunDatar(double sisi) {
        this.sisi = sisi;
    }
    
    void setSisi(double sisi){
        this.sisi = sisi;
    }
    double getSisi(){
        return sisi;
    }
    
    double hitungVolume(){
        return sisi*sisi*sisi;
    }
    
    
    
    //konstruktor tugas sekarang
    BangunDatar(double alas, double tinggi){
        this.tinggi = tinggi;
        this.alas   = alas;
    }
    
    double hitungLuasSegitiga(){
        return 0.5*alas*tinggi;
    }
    
}

class Segitiga extends BangunDatar{

    public Segitiga(double alas, double tinggi) {
        super(alas, tinggi);
    }   
    
    void tampil(){
        
        System.out.println("Alas Segitiga : " + alas);
        System.out.println("Tinggi Segitiga : " + tinggi);
        System.out.println("Luas Segitiga : " + super.hitungLuasSegitiga());
    }
    
    
    
    
    
}
public class Tugas2 {
    public static void main(String[] args) {
        
    Segitiga s = new Segitiga(5,6);
    s.tampil();
    }
    
}
