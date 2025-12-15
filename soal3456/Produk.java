package PBO_10.soal3456;

public abstract class Produk {

    protected String judul;
    protected String penulis;

    // No 5
    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getJudul() {
        return judul;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public String getPenulis() {
        return penulis;
    }

    // No 3
    public abstract String getInfoProduk();
}
