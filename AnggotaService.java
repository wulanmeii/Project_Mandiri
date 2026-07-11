package service;

import model.Anggota;
import util.KoneksiDatabase;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Menangani proses tambah dan lihat data anggota perpustakaan.
 */
public class AnggotaService {

    public void tambahAnggota(String nama, String alamat, String noTelepon) throws SQLException {
        String sql = "INSERT INTO anggota (nama, alamat, no_telepon) VALUES (?, ?, ?)";

        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nama);
            ps.setString(2, alamat);
            ps.setString(3, noTelepon);
            ps.executeUpdate();
            System.out.println("Anggota berhasil ditambahkan.");
        }
    }

    public List<Anggota> tampilkanDaftarAnggota() throws SQLException {
        List<Anggota> daftarAnggota = new ArrayList<>();
        String sql = "SELECT * FROM anggota ORDER BY id_anggota";

        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Anggota anggota = new Anggota(
                        rs.getInt("id_anggota"),
                        rs.getString("nama"),
                        rs.getString("alamat"),
                        rs.getString("no_telepon")
                );
                daftarAnggota.add(anggota);
            }
        }

        if (daftarAnggota.isEmpty()) {
            System.out.println("Belum ada data anggota.");
        } else {
            for (Anggota anggota : daftarAnggota) {
                anggota.tampilkanInfoAnggota();
            }
        }
        return daftarAnggota;
    }
}
