package model;

/**
 * Class turunan dari Buku untuk jenis buku fiksi.
 * Menerapkan konsep Inheritance dan Polimorfisme.
 */
public class BukuFiksi extends Buku {

    private String genre;

    public BukuFiksi(int idBuku, String judul, String pengarang, String penerbit,
                      int tahunTerbit, int stok, String genre) {
        super(idBuku, judul, pengarang, penerbit, tahunTerbit, stok);
        this.genre = genre;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    @Override
    public void tampilkanInfoBuku() {
        System.out.println("========================================");
        System.out.println("Jenis         : Buku Fiksi");
        System.out.println("ID Buku       : " + getIdBuku());
        System.out.println("Judul         : " + getJudul());
        System.out.println("Pengarang     : " + getPengarang());
        System.out.println("Penerbit      : " + getPenerbit());
        System.out.println("Tahun Terbit  : " + getTahunTerbit());
        System.out.println("Genre         : " + genre);
        System.out.println("Stok          : " + getStok());
    }

    @Override
    public String getJenisBuku() {
        return "Fiksi";
    }
}
