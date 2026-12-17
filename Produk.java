
package Tugas9;

//no5 dan 6
public class Produk {

    String judul;
    String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public String getInfoProduk() {
        return "Judul: " + judul
                + "\nPenulis: " + penulis;
    }
}


