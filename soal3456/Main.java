package PBO_10.soal3456;

public class Main {
    public static void main(String[] args) {

        Produk p1 = new Komik("One Piece", "Eiichiro Oda", 120);
        Produk p2 = new Games("The Witcher 3", "CD Projekt Red", 40);

        System.out.println(p1.getInfoProduk());
        System.out.println(p2.getInfoProduk());
    }
}