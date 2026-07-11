package model;

/**
 * Class Peminjaman untuk merepresentasikan data transaksi peminjaman buku.
 */
public class Peminjaman {

    private int idPeminjaman;
    private int idBuku;
    private int idAnggota;
    private String judulBuku;
    private String namaAnggota;
    private String tanggalPinjam;
    private String tanggalJatuhTempo;
    private String tanggalKembali;
    private String status;

    public Peminjaman(int idPeminjaman, int idBuku, int idAnggota, String judulBuku, String namaAnggota,
                       String tanggalPinjam, String tanggalJatuhTempo, String tanggalKembali, String status) {
        this.idPeminjaman = idPeminjaman;
        this.idBuku = idBuku;
        this.idAnggota = idAnggota;
        this.judulBuku = judulBuku;
        this.namaAnggota = namaAnggota;
        this.tanggalPinjam = tanggalPinjam;
        this.tanggalJatuhTempo = tanggalJatuhTempo;
        this.tanggalKembali = tanggalKembali;
        this.status = status;
    }

    public int getIdPeminjaman() {
        return idPeminjaman;
    }

    public int getIdBuku() {
        return idBuku;
    }

    public int getIdAnggota() {
        return idAnggota;
    }

    public String getJudulBuku() {
        return judulBuku;
    }

    public String getNamaAnggota() {
        return namaAnggota;
    }

    public String getTanggalPinjam() {
        return tanggalPinjam;
    }

    public String getTanggalJatuhTempo() {
        return tanggalJatuhTempo;
    }

    public String getTanggalKembali() {
        return tanggalKembali;
    }

    public String getStatus() {
        return status;
    }

    public void tampilkanInfoPeminjaman() {
        System.out.println("========================================");
        System.out.println("ID Peminjaman     : " + idPeminjaman);
        System.out.println("Judul Buku        : " + judulBuku);
        System.out.println("Nama Anggota      : " + namaAnggota);
        System.out.println("Tanggal Pinjam    : " + tanggalPinjam);
        System.out.println("Tanggal Tempo     : " + tanggalJatuhTempo);
        System.out.println("Tanggal Kembali   : " + (tanggalKembali == null ? "-" : tanggalKembali));
        System.out.println("Status            : " + status);
    }
}
