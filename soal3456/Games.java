package PBO_10.soal3456;

public class Games extends Produk {

    private int waktuMain;

    public Games(String judul, String penulis, int waktuMain) {
        setJudul(judul);
        setPenulis(penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public String getInfoProduk() {
        return "Games -> Judul: " + getJudul()
                + ", Penulis: " + getPenulis()
                + ", Waktu Main: " + waktuMain + " jam";
    }
}