
package Pertemuan10;
interface InfoUniversitas {
    String NAMA_UNIVERSITAS = "Universitas Suryakancana";
    String ALAMAT = "Pasir Gede";
    String TELEPON = "08123-3210-3123";
    String PROVINSI = "Jawa Barat";
    String NEGARA = "Indonesia";

    void tampilkanData();
}

class UniversitasCianjur implements InfoUniversitas {
    @Override
    public void tampilkanData() {
        System.out.println("==========================================");
        System.out.println("          Data Universitas Cianjur        ");
        System.out.println("==========================================");
        System.out.println("Nama Universitas : " + NAMA_UNIVERSITAS);
        System.out.println("Alamat           : " + ALAMAT);
        System.out.println("Telepon          : " + TELEPON);
        System.out.println("Provinsi         : " + PROVINSI);
        System.out.println("Negara           : " + NEGARA);
        System.out.println("==========================================");
    }
}

public class Tugas2 {
    public static void main(String[] args) {
        InfoUniversitas univ = new UniversitasCianjur();
        univ.tampilkanData();
    }
}