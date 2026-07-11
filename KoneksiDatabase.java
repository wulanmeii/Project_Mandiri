package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Class utilitas untuk membuka koneksi ke database MySQL
 * menggunakan JDBC.
 *
 * Catatan: sesuaikan URL, USERNAME, dan PASSWORD dengan
 * konfigurasi MySQL di komputer masing-masing, dan pastikan
 * driver mysql-connector-j sudah ditambahkan ke classpath project.
 */
public class KoneksiDatabase {

    private static final String URL = "jdbc:mysql://localhost:3306/perpustakaan_db?useSSL=false&serverTimezone=Asia/Jakarta";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}
