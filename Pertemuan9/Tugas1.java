
package Pertemuan9;

class MacamHewan{
    String k1 = "Hewan kaki 2";
    String k2 = "Hewan kaki 4";
    String k3 = "Hewan kaki 6";
    String k4 = "Hewan kaki 8";
    
    void info(){
        
        System.out.println("Macam Hewan");
        System.out.println(k1);
        System.out.println(k2);
        System.out.println(k3);
        System.out.println(k4);
        
    }
}

class ContohHewan extends MacamHewan{
    String c1 = "Kangguru, ayam, bebek";
    String c2 = "Kucing, Harimau, Serigala";
    String c3 = "Capung, nyamuk, laba-laba";
    String c4 = "Kucing 2 ekor , ayam 4 ekor, piting";
    void info2(){
        System.out.println("Contoh hewan");
        System.out.println(k1 + " : " + c1);
        System.out.println(k2 + " : " + c2);
        System.out.println(k3 + " : " + c3);
        System.out.println(k4 + " : " + c4);
    }
    
}
    



public class Tugas1 {
    public static void main(String[] args) {
       
        ContohHewan ch = new ContohHewan();
      
        ch.info();
        System.out.println("   ");
        ch.info2();
    }
}
