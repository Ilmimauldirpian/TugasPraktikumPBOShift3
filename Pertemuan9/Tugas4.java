
package Pertemuan9;

class Hewan{
    protected String nama, makan;

    public Hewan(String nama, String makan) {
        this.nama = nama;
        this.makan = makan;
    }
   
    
    void makan(){
        System.out.println("Hewan ini memakan : " + makan);
    }
    
    void info(){
        System.out.println("Nama Hewan : " + nama);
      
    }
}

class Harimau extends Hewan{
    
    public Harimau(String nama, String makan) {
        super(nama, makan);
    }
    
}


public class Tugas4 {
    
    public static void main(String[] args) {
        Harimau h = new Harimau("Taiger", "Daging");
        h.info();
        h.makan();
    }
    
}
