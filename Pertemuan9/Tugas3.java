
package Pertemuan9;



class Kubus extends BangunDatar{
    Kubus(double sisi){
        super(sisi);
    }
    
    void info(){
        System.out.println("Volume Kubus");
        System.out.println("");
        System.out.println("Sisi Kubus : " + super.getSisi());
        System.out.println("Volume Kubus : " + super.hitungVolume());
    }
}

public class Tugas3 {
    public static void main(String[] args) {
        Kubus k = new Kubus (12);
        
        k.info();
        
    }

}
