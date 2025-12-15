
package PBO_10.soal1;

public class Main {
    public static void main(String[] args) {

        Bentuk[] bentuk = new Bentuk[4];

        bentuk[0] = new PersegiPanjang(10, 5);
        bentuk[1] = new BujurSangkar(6);
        bentuk[2] = new Segitiga(8, 4);
        bentuk[3] = new Lingkaran(7);

        for (Bentuk b : bentuk) {
            System.out.println(
                b.getClass().getSimpleName() +
                " → Luas = " + b.luas()
            );
        }
    }
}
