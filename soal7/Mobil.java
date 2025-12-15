
package PBO_10.soal7;

public class Mobil extends Kendaraan {

    private int jumlahRoda;

    public Mobil(String nama, String bahanBakar, int jumlahRoda) {
        this.nama = nama;
        this.bahanBakar = bahanBakar;
        this.jumlahRoda = jumlahRoda;
    }

    @Override
    public void info() {
        System.out.println("Mobil: " + nama +
                ", Bahan Bakar: " + bahanBakar +
                ", Roda: " + jumlahRoda);
    }
} 

