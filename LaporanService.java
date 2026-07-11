package service;

import util.KoneksiDatabase;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Menangani laporan buku dan buku terlambat.
 * Laporan buku sedang dipinjam memanfaatkan view v_buku_dipinjam,
 * sedangkan buku terlambat dihitung dari tabel peminjaman.
 */
public class LaporanService {

    public void laporanBuku() throws SQLException {
        String sql = "SELECT * FROM buku ORDER BY id_buku";

        try (Connection conn = KoneksiDatabase.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("================ LAPORAN DATA BUKU ================");
            boolean adaData = false;
            while (rs.next()) {
                adaData = true;
                System.out.println("ID: " + rs.getInt("id_buku")
                        + " | Judul: " + rs.getString("judul")
                        + " | Jenis: " + rs.getString("jenis_buku")
                        + " | Stok: " + rs.getInt("stok"));
            }
            if (!adaData) {
                System.out.println("Belum ada data buku.");
            }
        }
    }

    /**
     * Menampilkan daftar buku yang sedang dipinjam melalui view v_buku_dipinjam.
     */
    public void laporanBukuSedangDipinjam() throws SQLException {
        String sql = "SELECT * FROM v_buku_dipinjam";

        try (Connection conn = KoneksiDatabase.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("============ BUKU YANG SEDANG DIPINJAM ============");
            boolean adaData = false;
            while (rs.next()) {
                adaData = true;
                System.out.println("Judul: " + rs.getString("judul")
                        + " | Peminjam: " + rs.getString("nama")
                        + " | Tanggal Pinjam: " + rs.getDate("tanggal_pinjam"));
            }
            if (!adaData) {
                System.out.println("Tidak ada buku yang sedang dipinjam saat ini.");
            }
        }
    }

    public void laporanBukuTerlambat() throws SQLException {
        String sql = "SELECT b.judul, a.nama, p.tanggal_jatuh_tempo "
                + "FROM peminjaman p "
                + "JOIN buku b ON p.id_buku = b.id_buku "
                + "JOIN anggota a ON p.id_anggota = a.id_anggota "
                + "WHERE p.status = 'Dipinjam' AND p.tanggal_jatuh_tempo < CURDATE()";

        try (Connection conn = KoneksiDatabase.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("================ BUKU TERLAMBAT ================");
            boolean adaData = false;
            while (rs.next()) {
                adaData = true;
                System.out.println("Judul: " + rs.getString("judul")
                        + " | Peminjam: " + rs.getString("nama")
                        + " | Jatuh Tempo: " + rs.getDate("tanggal_jatuh_tempo"));
            }
            if (!adaData) {
                System.out.println("Tidak ada buku yang terlambat dikembalikan.");
            }
        }
    }
}
