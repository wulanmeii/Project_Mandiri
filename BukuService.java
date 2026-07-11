package service;

import exception.DataTidakDitemukanException;
import model.Buku;
import model.BukuFiksi;
import model.BukuNonfiksi;
import util.KoneksiDatabase;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Menangani proses tambah dan lihat data buku.
 */
public class BukuService {

    public void tambahBuku(String jenis, String judul, String pengarang, String penerbit,
                            int tahunTerbit, int stok, String genreAtauBidangIlmu) throws SQLException {
        String sql = "INSERT INTO buku (judul, pengarang, penerbit, tahun_terbit, stok, jenis_buku, keterangan_jenis) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, judul);
            ps.setString(2, pengarang);
            ps.setString(3, penerbit);
            ps.setInt(4, tahunTerbit);
            ps.setInt(5, stok);
            ps.setString(6, jenis);
            ps.setString(7, genreAtauBidangIlmu);
            ps.executeUpdate();
            System.out.println("Buku berhasil ditambahkan.");
        }
    }

    /**
     * Mengambil seluruh data buku dari database dan membentuk object
     * BukuFiksi atau BukuNonfiksi sesuai jenisnya (Polimorfisme).
     */
    public List<Buku> tampilkanDaftarBuku() throws SQLException {
        List<Buku> daftarBuku = new ArrayList<>();
        String sql = "SELECT * FROM buku ORDER BY id_buku";

        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Buku buku = buatObjekBuku(rs);
                daftarBuku.add(buku);
            }
        }

        if (daftarBuku.isEmpty()) {
            System.out.println("Belum ada data buku.");
        } else {
            for (Buku buku : daftarBuku) {
                buku.tampilkanInfoBuku();
            }
        }
        return daftarBuku;
    }

    public Buku cariBukuById(int idBuku) throws SQLException, DataTidakDitemukanException {
        String sql = "SELECT * FROM buku WHERE id_buku = ?";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idBuku);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return buatObjekBuku(rs);
                } else {
                    throw new DataTidakDitemukanException("Buku dengan ID " + idBuku + " tidak ditemukan.");
                }
            }
        }
    }

    private Buku buatObjekBuku(ResultSet rs) throws SQLException {
        int id = rs.getInt("id_buku");
        String judul = rs.getString("judul");
        String pengarang = rs.getString("pengarang");
        String penerbit = rs.getString("penerbit");
        int tahun = rs.getInt("tahun_terbit");
        int stok = rs.getInt("stok");
        String jenis = rs.getString("jenis_buku");
        String keterangan = rs.getString("keterangan_jenis");

        if ("Fiksi".equalsIgnoreCase(jenis)) {
            return new BukuFiksi(id, judul, pengarang, penerbit, tahun, stok, keterangan);
        } else {
            return new BukuNonfiksi(id, judul, pengarang, penerbit, tahun, stok, keterangan);
        }
    }
}
