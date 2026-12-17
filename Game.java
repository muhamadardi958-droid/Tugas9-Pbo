
package Tugas9;

//masih no5
public class Game extends Produk {

    String waktuMain;

    public Game(String waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public String getInfoProduk() {
        return super.getInfoProduk() + "\nWaktu Main: " + waktuMain;
    }
}

