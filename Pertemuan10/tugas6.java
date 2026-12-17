
package Pertemuan10;
abstract class Produk {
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

    public abstract String getInfoProduk();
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

public class tugas6 {
    public static void main(String[] args) {
        Produk k = new Komik2("Naruto", "Mashiki nakamoto", 70);
        Produk g = new Games2("Mobile legend", "Monton", 2);

        System.out.println(k.getInfoProduk());
        System.out.println();
        System.out.println(g.getInfoProduk());
    }
}