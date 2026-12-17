
package Pertemuan10;

class Bentuk{

    float luas(){
        return 0;
    }
    
    void info(){
        System.out.println("Luas bentuk");
        
    }
    
}

class PersegiPanjang extends Bentuk{
    public float panjang, lebar;

     PersegiPanjang(float panjang, float lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }
    
    @Override
    float luas(){
        return panjang*lebar;
    }

    @Override
    void info(){
        System.out.println("Luas Persegi panjang");
        System.out.println("");
        System.out.println("Panjang  : " + panjang);
        System.out.println("Lebar : " + lebar);
        System.out.println("Luas Persegi panjang : " + luas());
    }
    
}   
    
class BujurSangkar extends Bentuk{
    public float sisi;

     BujurSangkar(float sisi ) {
        this.sisi = sisi;
    }
    
    @Override
    float luas(){
        return sisi * sisi;
    }

    @Override
    void info(){
        System.out.println("Luas Bujur Sangkar");
        System.out.println("");
        System.out.println("Sisi  : " + sisi);
        System.out.println("Luas Bujur Sangkar : " + luas());
    }
    
}    
    
class Segitiga extends Bentuk{
    public float alas, tinggi;

    public Segitiga(float alas, float tinggi) {
                this.alas = alas;
                this.tinggi = tinggi;
    }

   
    
    @Override
    float luas(){
        return (float) (0.5*alas * tinggi);
    }

    @Override
    void info(){
        System.out.println("Luas Segitiga");
        System.out.println("");
        System.out.println("Alas  : " + tinggi);
        System.out.println("Luas segitiga : " + luas());
    }
    

 
    
}

class Lingkaran extends Bentuk{
    public float pi = (float) 3.12, jari;

            public Lingkaran(float jari) {
                this.jari = jari;
            }

   
   
    
    @Override
    float luas(){
        return pi * jari * jari;
    }

    @Override
    void info(){
        System.out.println("Luas Lingkaran");
        System.out.println("");
        System.out.println("jari jari : " + jari);
        System.out.println("Luas Lingkaran: " + luas());
    }
    

 
    
}


public class Tugas1 {
     public static void main(String[] args) {
        PersegiPanjang p = new PersegiPanjang(60,40);
        p.info();
        
         System.out.println("================================");
         
         BujurSangkar b = new BujurSangkar(54);
         b.info();
         System.out.println("================================");
         
         Segitiga s = new Segitiga(75,98);
         s.info();
         System.out.println("================================");
         
         Lingkaran l = new Lingkaran(93);
         l.info();
         System.out.println("================================");
    }
}  

