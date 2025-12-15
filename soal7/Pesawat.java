
package PBO_10.soal7;

public class Pesawat extends Kendaraan {

    private int jumlahSayap;

    public Pesawat(String nama, String bahanBakar, int jumlahSayap) {
        this.nama = nama;
        this.bahanBakar = bahanBakar;
        this.jumlahSayap = jumlahSayap;
    }

    @Override
    public void info() {
        System.out.println("Pesawat: " + nama +
                ", Bahan Bakar: " + bahanBakar +
                ", Sayap: " + jumlahSayap);
    }
}
