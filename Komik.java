
package Tugas9;

//masih no 5
public class Komik  extends Produk {

    int jumlahHalaman;

    public Komik(int jumlahHalaman,
                 String judul, String penulis) {

        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        return super.getInfoProduk()
                + "\nJumlah Halaman: " + jumlahHalaman;
    }
}
