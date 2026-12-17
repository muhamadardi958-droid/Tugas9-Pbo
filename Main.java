
package Tugas9;
//no1 nya disini
class HewanKaki {

    public void tampilkan() {
        System.out.println("Macam-macam hewan:");
    }
}

class DuaKaki extends Hewan {

    public void tampilkanHewan() {
        System.out.println("- Hewan berkaki dua");
        System.out.println("  Kangguru, ayam, bebek, dll");
    }
}

class EnamKaki extends Hewan {

    public void tampilkanHewan() {
        System.out.println("- Hewan berkaki enam");
        System.out.println("  Capung, nyamuk, kupu-kupu, dll");
    }
}

class EmpatKaki extends Hewan {

    public void tampilkanHewan() {
        System.out.println("- Hewan berkaki empat");
        System.out.println("  Kucing, anjing, kuda, dll");
    }
}

class DelapanKaki extends Hewan {

    public void tampilkanHewan() {
        System.out.println("- Hewan berkaki delapan");
        System.out.println("  Kepiting, belalang, laba-laba, dll");
    }
}

public class Main {

    public static void main(String[] args) {

        // NO1 Hewanberkaki
        System.out.println("===== NOMOR 1 =====");

        HewanKaki h = new HewanKaki();
        DuaKaki a = new DuaKaki();
        EnamKaki b = new EnamKaki();
        EmpatKaki c = new EmpatKaki();
        DelapanKaki d = new DelapanKaki();

        h.tampilkan();
        a.tampilkanHewan();
        b.tampilkanHewan();
        c.tampilkanHewan();
        d.tampilkanHewan();

       
        // NO2 Segitiga      
        System.out.println("\n===== NOMOR 2 =====");
        Segitiga s = new Segitiga(10, 8);
        System.out.println("Alas: 10");
        System.out.println("Tinggi: 8");
        System.out.println("Luas Segitiga: " + s.hitungLuas());

        
        // NO3 Kubus     
        System.out.println("\n===== NOMOR 3 =====");
        Kubus k = new Kubus();
        k.setSisi(5);
        System.out.println("Sisi Kubus: 5");
        System.out.println("Volume Kubus: " + k.getVolume());

        
        // NO4 Kucing
        System.out.println("\n===== NOMOR 4 =====");
        Kucing kg = new Kucing();
        kg.nama = "Kitty";
        System.out.println("Nama Hewan: " + kg.display());
        kg.makan();

        
        // NO5 Produk
        System.out.println("\n===== NOMOR 5 =====");
        Komik km = new Komik(120, "One Piece", "Eiichiro Oda");
        Game gm = new Game( "2 Jam", "Mobile Legends", "Moonton");
        
        System.out.println("Data Komik:");
        System.out.println(km.getInfoProduk());
        System.out.println("\nData Games:");
        System.out.println(gm.getInfoProduk());

       
        // NO6 Poduk Tambahan
        System.out.println("\n===== NOMOR 6 =====");

        System.out.println("Informasi Komik:");
        System.out.println(km.getInfoProduk());

        System.out.println("\nInformasi Games:");
        System.out.println(gm.getInfoProduk());
    }
}
