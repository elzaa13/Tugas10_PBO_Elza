package PBO_10.soal3456;

public class Komik extends Produk {

    private int jumlahHalaman;

    public Komik(String judul, String penulis, int jumlahHalaman) {
        setJudul(judul);
        setPenulis(penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        return "Komik -> Judul: " + getJudul()
                + ", Penulis: " + getPenulis()
                + ", Jumlah Halaman: " + jumlahHalaman;
    }
}