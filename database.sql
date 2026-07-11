-- =========================================================
-- DATABASE: perpustakaan_db
-- Sistem Pengelolaan Perpustakaan - Project PBO
-- =========================================================

DROP DATABASE IF EXISTS perpustakaan_db;
CREATE DATABASE perpustakaan_db;
USE perpustakaan_db;

-- =========================================================
-- 1. TABEL
-- =========================================================

CREATE TABLE buku (
    id_buku INT AUTO_INCREMENT PRIMARY KEY,
    judul VARCHAR(150) NOT NULL,
    pengarang VARCHAR(100) NOT NULL,
    penerbit VARCHAR(100) NOT NULL,
    tahun_terbit INT NOT NULL,
    stok INT NOT NULL DEFAULT 0,
    jenis_buku ENUM('Fiksi', 'Nonfiksi') NOT NULL,
    keterangan_jenis VARCHAR(100) -- genre (jika fiksi) atau bidang ilmu (jika nonfiksi)
);

CREATE TABLE anggota (
    id_anggota INT AUTO_INCREMENT PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    alamat VARCHAR(200),
    no_telepon VARCHAR(20)
);

CREATE TABLE peminjaman (
    id_peminjaman INT AUTO_INCREMENT PRIMARY KEY,
    id_buku INT NOT NULL,
    id_anggota INT NOT NULL,
    tanggal_pinjam DATE NOT NULL,
    tanggal_jatuh_tempo DATE NOT NULL,
    tanggal_kembali DATE NULL,
    status ENUM('Dipinjam', 'Dikembalikan') NOT NULL DEFAULT 'Dipinjam',
    FOREIGN KEY (id_buku) REFERENCES buku(id_buku),
    FOREIGN KEY (id_anggota) REFERENCES anggota(id_anggota)
);

-- =========================================================
-- 2. FUNCTION
-- Menghitung jumlah buku yang tersedia (stok) berdasarkan id_buku
-- =========================================================

DELIMITER //

CREATE FUNCTION fn_jumlah_buku_tersedia(p_id_buku INT)
RETURNS INT
DETERMINISTIC
BEGIN
    DECLARE v_stok INT;

    SELECT stok INTO v_stok
    FROM buku
    WHERE id_buku = p_id_buku;

    RETURN v_stok;
END //

DELIMITER ;

-- =========================================================
-- 3. PROCEDURE
-- Memproses transaksi peminjaman buku:
-- - Mengecek stok terlebih dahulu
-- - Menyisipkan data ke tabel peminjaman
-- (Pengurangan stok dilakukan otomatis oleh trigger di bawah)
-- =========================================================

DELIMITER //

CREATE PROCEDURE sp_pinjam_buku(
    IN p_id_buku INT,
    IN p_id_anggota INT
)
BEGIN
    DECLARE v_stok INT;

    SELECT stok INTO v_stok FROM buku WHERE id_buku = p_id_buku;

    IF v_stok IS NULL THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Buku tidak ditemukan.';
    ELSEIF v_stok <= 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Stok buku tidak mencukupi.';
    ELSE
        INSERT INTO peminjaman (id_buku, id_anggota, tanggal_pinjam, tanggal_jatuh_tempo, status)
        VALUES (p_id_buku, p_id_anggota, CURDATE(), DATE_ADD(CURDATE(), INTERVAL 7 DAY), 'Dipinjam');
    END IF;
END //

DELIMITER ;

-- =========================================================
-- 4. TRIGGER
-- Mengurangi stok buku secara otomatis setiap kali ada
-- data baru masuk ke tabel peminjaman (buku baru dipinjam)
-- =========================================================

DELIMITER //

CREATE TRIGGER trg_kurangi_stok
AFTER INSERT ON peminjaman
FOR EACH ROW
BEGIN
    UPDATE buku
    SET stok = stok - 1
    WHERE id_buku = NEW.id_buku;
END //

DELIMITER ;

-- =========================================================
-- 5. VIEW
-- Menampilkan daftar buku yang sedang dipinjam (belum dikembalikan)
-- =========================================================

CREATE VIEW v_buku_dipinjam AS
SELECT
    p.id_peminjaman,
    b.judul,
    a.nama,
    p.tanggal_pinjam,
    p.tanggal_jatuh_tempo
FROM peminjaman p
JOIN buku b ON p.id_buku = b.id_buku
JOIN anggota a ON p.id_anggota = a.id_anggota
WHERE p.status = 'Dipinjam';

-- =========================================================
-- 6. DATA CONTOH (opsional, untuk uji coba)
-- =========================================================

INSERT INTO buku (judul, pengarang, penerbit, tahun_terbit, stok, jenis_buku, keterangan_jenis) VALUES
('Laskar Pelangi', 'Andrea Hirata', 'Bentang Pustaka', 2005, 5, 'Fiksi', 'Drama'),
('Bumi Manusia', 'Pramoedya Ananta Toer', 'Hasta Mitra', 1980, 3, 'Fiksi', 'Sejarah'),
('Sapiens', 'Yuval Noah Harari', 'Pantheon Books', 2011, 4, 'Nonfiksi', 'Sejarah Manusia'),
('Clean Code', 'Robert C. Martin', 'Prentice Hall', 2008, 2, 'Nonfiksi', 'Ilmu Komputer');

INSERT INTO anggota (nama, alamat, no_telepon) VALUES
('Ahmad Fadli', 'Jl. Merdeka No. 10', '081234567890'),
('Siti Rahma', 'Jl. Sudirman No. 5', '081298765432');

-- Contoh pemanggilan procedure peminjaman (uji coba manual):
-- CALL sp_pinjam_buku(1, 1);

-- Contoh pemanggilan function (uji coba manual):
-- SELECT fn_jumlah_buku_tersedia(1);

-- Contoh melihat isi view (uji coba manual):
-- SELECT * FROM v_buku_dipinjam;
