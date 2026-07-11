package model;

/**
 * Class induk (abstract) untuk seluruh jenis buku.
 * Menerapkan konsep: Class, Object, Inheritance, Enkapsulasi, Polimorfisme (method abstract).
 */
public abstract class Buku {

    private int idBuku;
    private String judul;
    private String pengarang;
    private String penerbit;
    private int tahunTerbit;
    private int stok;

    public Buku(int idBuku, String judul, String pengarang, String penerbit, int tahunTerbit, int stok) {
        this.idBuku = idBuku;
        this.judul = judul;
        this.pengarang = pengarang;
        this.penerbit = penerbit;
        this.tahunTerbit = tahunTerbit;
        this.stok = stok;
    }

    // Getter & Setter (Enkapsulasi)
    public int getIdBuku() {
        return idBuku;
    }

    public void setIdBuku(int idBuku) {
        this.idBuku = idBuku;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getPengarang() {
        return pengarang;
    }

    public void setPengarang(String pengarang) {
        this.pengarang = pengarang;
    }

    public String getPenerbit() {
        return penerbit;
    }

    public void setPenerbit(String penerbit) {
        this.penerbit = penerbit;
    }

    public int getTahunTerbit() {
        return tahunTerbit;
    }

    public void setTahunTerbit(int tahunTerbit) {
        this.tahunTerbit = tahunTerbit;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    /**
     * Method abstract yang akan diimplementasikan berbeda-beda
     * oleh setiap class turunan (Polimorfisme).
     */
    public abstract void tampilkanInfoBuku();

    /**
     * Mengembalikan nama jenis buku, dioverride oleh class turunan.
     */
    public abstract String getJenisBuku();
}
