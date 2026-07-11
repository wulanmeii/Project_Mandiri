package service;

import exception.DataTidakDitemukanException;
import exception.StokBukuTidakCukupException;
import util.KoneksiDatabase;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Menangani proses transaksi peminjaman dan pengembalian buku.
 * Peminjaman memanfaatkan function fn_jumlah_buku_tersedia untuk
 * mengecek stok, dan procedure sp_pinjam_buku untuk memproses
 * transaksi peminjaman. Trigger trg_kurangi_stok pada database
 * akan otomatis mengurangi stok saat data peminjaman baru dibuat.
 */
public class PeminjamanService {

    /**
     * Mengecek jumlah buku yang tersedia menggunakan function
     * fn_jumlah_buku_tersedia yang ada di database.
     */
    public int cekJumlahBukuTersedia(int idBuku) throws SQLException, DataTidakDitemukanException {
        String sql = "SELECT fn_jumlah_buku_tersedia(?) AS jumlah";

        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idBuku);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Object nilai = rs.getObject("jumlah");
                    if (nilai == null) {
                        throw new DataTidakDitemukanException("Buku dengan ID " + idBuku + " tidak ditemukan.");
                    }
                    return rs.getInt("jumlah");
                }
                throw new DataTidakDitemukanException("Buku dengan ID " + idBuku + " tidak ditemukan.");
            }
        }
    }

    /**
     * Memproses peminjaman buku dengan memanggil stored procedure
     * sp_pinjam_buku. Sebelum memanggil procedure, jumlah stok
     * dicek terlebih dahulu melalui function agar aplikasi bisa
     * menampilkan pesan yang jelas ketika stok tidak mencukupi.
     */
    public void prosesPeminjaman(int idBuku, int idAnggota)
            throws SQLException, StokBukuTidakCukupException, DataTidakDitemukanException {

        int stokTersedia = cekJumlahBukuTersedia(idBuku);
        if (stokTersedia <= 0) {
            throw new StokBukuTidakCukupException("Stok buku dengan ID " + idBuku + " sedang tidak tersedia.");
        }

        String sql = "{CALL sp_pinjam_buku(?, ?)}";
        try (Connection conn = KoneksiDatabase.getConnection();
             CallableStatement cs = conn.prepareCall(sql)) {
            cs.setInt(1, idBuku);
            cs.setInt(2, idAnggota);
            cs.execute();
            System.out.println("Peminjaman berhasil diproses. Stok buku otomatis berkurang melalui trigger.");
        }
    }

    /**
     * Memproses pengembalian buku dengan mengubah status peminjaman
     * menjadi 'Dikembalikan' dan mencatat tanggal pengembalian.
     */
    public void prosesPengembalian(int idPeminjaman) throws SQLException, DataTidakDitemukanException {
        String cekSql = "SELECT id_peminjaman FROM peminjaman WHERE id_peminjaman = ? AND status = 'Dipinjam'";
        String updateSql = "UPDATE peminjaman SET status = 'Dikembalikan', tanggal_kembali = CURDATE() "
                + "WHERE id_peminjaman = ?";

        try (Connection conn = KoneksiDatabase.getConnection()) {
            try (PreparedStatement cekPs = conn.prepareStatement(cekSql)) {
                cekPs.setInt(1, idPeminjaman);
                try (ResultSet rs = cekPs.executeQuery()) {
                    if (!rs.next()) {
                        throw new DataTidakDitemukanException(
                                "Data peminjaman aktif dengan ID " + idPeminjaman + " tidak ditemukan.");
                    }
                }
            }

            try (PreparedStatement updatePs = conn.prepareStatement(updateSql)) {
                updatePs.setInt(1, idPeminjaman);
                updatePs.executeUpdate();
                System.out.println("Pengembalian berhasil diproses.");
            }
        }
    }

    public void tampilkanRiwayatPeminjaman() throws SQLException {
        String sql = "SELECT p.id_peminjaman, b.judul, a.nama, p.tanggal_pinjam, "
                + "p.tanggal_jatuh_tempo, p.tanggal_kembali, p.status "
                + "FROM peminjaman p "
                + "JOIN buku b ON p.id_buku = b.id_buku "
                + "JOIN anggota a ON p.id_anggota = a.id_anggota "
                + "ORDER BY p.id_peminjaman";

        try (Connection conn = KoneksiDatabase.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            boolean adaData = false;
            while (rs.next()) {
                adaData = true;
                System.out.println("========================================");
                System.out.println("ID Peminjaman   : " + rs.getInt("id_peminjaman"));
                System.out.println("Judul Buku      : " + rs.getString("judul"));
                System.out.println("Nama Anggota    : " + rs.getString("nama"));
                System.out.println("Tanggal Pinjam  : " + rs.getDate("tanggal_pinjam"));
                System.out.println("Tanggal Tempo   : " + rs.getDate("tanggal_jatuh_tempo"));
                System.out.println("Tanggal Kembali : "
                        + (rs.getDate("tanggal_kembali") == null ? "-" : rs.getDate("tanggal_kembali")));
                System.out.println("Status          : " + rs.getString("status"));
            }
            if (!adaData) {
                System.out.println("Belum ada data peminjaman.");
            }
        }
    }
}
