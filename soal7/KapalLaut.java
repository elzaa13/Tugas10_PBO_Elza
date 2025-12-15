
package PBO_10.soal7;

public class KapalLaut extends Kendaraan {

    private String jenisKapal;

    public KapalLaut(String nama, String bahanBakar, String jenisKapal) {
        this.nama = nama;
        this.bahanBakar = bahanBakar;
        this.jenisKapal = jenisKapal;
    }

    @Override
    public void info() {
        System.out.println("Kapal Laut: " + nama +
                ", Bahan Bakar: " + bahanBakar +
                ", Jenis: " + jenisKapal);
    }
}
