package model;

/**
 * Class turunan dari Buku untuk jenis buku nonfiksi.
 * Menerapkan konsep Inheritance dan Polimorfisme.
 */
public class BukuNonfiksi extends Buku {

    private String bidangIlmu;

    public BukuNonfiksi(int idBuku, String judul, String pengarang, String penerbit,
                         int tahunTerbit, int stok, String bidangIlmu) {
        super(idBuku, judul, pengarang, penerbit, tahunTerbit, stok);
        this.bidangIlmu = bidangIlmu;
    }

    public String getBidangIlmu() {
        return bidangIlmu;
    }

    public void setBidangIlmu(String bidangIlmu) {
        this.bidangIlmu = bidangIlmu;
    }

    @Override
    public void tampilkanInfoBuku() {
        System.out.println("========================================");
        System.out.println("Jenis         : Buku Nonfiksi");
        System.out.println("ID Buku       : " + getIdBuku());
        System.out.println("Judul         : " + getJudul());
        System.out.println("Pengarang     : " + getPengarang());
        System.out.println("Penerbit      : " + getPenerbit());
        System.out.println("Tahun Terbit  : " + getTahunTerbit());
        System.out.println("Bidang Ilmu   : " + bidangIlmu);
        System.out.println("Stok          : " + getStok());
    }

    @Override
    public String getJenisBuku() {
        return "Nonfiksi";
    }
}
