
package PBO_10.soal7;

public class Main {
    public static void main(String[] args) {

        Kendaraan k1 = new Mobil("Avanza", "Bensin", 4);
        Kendaraan k2 = new Pesawat("Boeing 737", "Avtur", 2);
        Kendaraan k3 = new KapalLaut("KM Kelud", "Solar", "Penumpang");

        k1.info();
        k2.info();
        k3.info();
    }
}
