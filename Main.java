package main;

import exception.DataTidakDitemukanException;
import exception.StokBukuTidakCukupException;
import java.sql.SQLException;
import java.util.Scanner;
import service.AnggotaService;
import service.BukuService;
import service.LaporanService;
import service.PeminjamanService;

/**
 * Class utama yang menjalankan aplikasi CLI Sistem Pengelolaan Perpustakaan.
 *
 * Struktur menu:
 * 1. Kelola Data   -> 1. Tambah Buku, 2. Tambah Anggota, 3. Kembali
 * 2. Transaksi     -> 1. Peminjaman,  2. Pengembalian,   3. Kembali
 * 3. Laporan       -> 1. Laporan Buku,2. Buku Terlambat, 3. Kembali
 * 4. Keluar
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final BukuService bukuService = new BukuService();
    private static final AnggotaService anggotaService = new AnggotaService();
    private static final PeminjamanService peminjamanService = new PeminjamanService();
    private static final LaporanService laporanService = new LaporanService();

    public static void main(String[] args) {
        try (scanner) {
            boolean berjalan = true;
            
            while (berjalan) {
                System.out.println("\n========= SISTEM PENGELOLAAN PERPUSTAKAAN =========");
                System.out.println("1. Kelola Data");
                System.out.println("2. Transaksi");
                System.out.println("3. Laporan");
                System.out.println("4. Keluar");
                System.out.print("Pilih menu: ");
                
                int pilihan = bacaPilihan();
                
                switch (pilihan) {
                    case 1 -> menuKelolaData();
                    case 2 -> menuTransaksi();
                    case 3 -> menuLaporan();
                    case 4 -> {
                        berjalan = false;
                        System.out.println("Terima kasih telah menggunakan aplikasi.");
                    }
                    default -> System.out.println("Pilihan tidak valid.");
                }
            }
        }
    }

    private static void menuKelolaData() {
        boolean kembali = false;
        while (!kembali) {
            System.out.println("\n----- KELOLA DATA -----");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Tambah Anggota");
            System.out.println("3. Kembali ke Menu Utama");
            System.out.print("Pilih menu: ");

            int pilihan = bacaPilihan();
            switch (pilihan) {
                case 1 -> tambahBuku();
                case 2 -> tambahAnggota();
                case 3 -> kembali = true;
                default -> System.out.println("Pilihan tidak valid.");
            }
        }
    }

    private static void menuTransaksi() {
        boolean kembali = false;
        while (!kembali) {
            System.out.println("\n----- TRANSAKSI -----");
            System.out.println("1. Peminjaman");
            System.out.println("2. Pengembalian");
            System.out.println("3. Kembali ke Menu Utama");
            System.out.print("Pilih menu: ");

            int pilihan = bacaPilihan();
            switch (pilihan) {
                case 1 -> prosesPeminjaman();
                case 2 -> prosesPengembalian();
                case 3 -> kembali = true;
                default -> System.out.println("Pilihan tidak valid.");
            }
        }
    }

    private static void menuLaporan() {
        boolean kembali = false;
        while (!kembali) {
            System.out.println("\n----- LAPORAN -----");
            System.out.println("1. Laporan Buku");
            System.out.println("2. Buku Terlambat");
            System.out.println("3. Kembali ke Menu Utama");
            System.out.print("Pilih menu: ");

            int pilihan = bacaPilihan();
            switch (pilihan) {
                case 1 -> {
                    try {
                        laporanService.laporanBuku();
                        laporanService.laporanBukuSedangDipinjam();
                    } catch (SQLException e) {
                        System.out.println("Terjadi kesalahan database: " + e.getMessage());
                    }
                }
                case 2 -> {
                    try {
                        laporanService.laporanBukuTerlambat();
                    } catch (SQLException e) {
                        System.out.println("Terjadi kesalahan database: " + e.getMessage());
                    }
                }
                case 3 -> kembali = true;
                default -> System.out.println("Pilihan tidak valid.");
            }
        }
    }

    private static void tambahBuku() {
        try {
            System.out.print("Jenis buku (Fiksi/Nonfiksi): ");
            String jenis = scanner.nextLine();
            System.out.print("Judul: ");
            String judul = scanner.nextLine();
            System.out.print("Pengarang: ");
            String pengarang = scanner.nextLine();
            System.out.print("Penerbit: ");
            String penerbit = scanner.nextLine();
            System.out.print("Tahun terbit: ");
            int tahun = Integer.parseInt(scanner.nextLine());
            System.out.print("Stok: ");
            int stok = Integer.parseInt(scanner.nextLine());

            String keterangan;
            if ("Fiksi".equalsIgnoreCase(jenis)) {
                System.out.print("Genre: ");
                keterangan = scanner.nextLine();
            } else {
                jenis = "Nonfiksi";
                System.out.print("Bidang Ilmu: ");
                keterangan = scanner.nextLine();
            }

            bukuService.tambahBuku(jenis, judul, pengarang, penerbit, tahun, stok, keterangan);
        } catch (NumberFormatException e) {
            System.out.println("Input tahun/stok harus berupa angka.");
        } catch (SQLException e) {
            System.out.println("Terjadi kesalahan database: " + e.getMessage());
        }
    }

    private static void tambahAnggota() {
        try {
            System.out.print("Nama: ");
            String nama = scanner.nextLine();
            System.out.print("Alamat: ");
            String alamat = scanner.nextLine();
            System.out.print("No. Telepon: ");
            String noTelepon = scanner.nextLine();

            anggotaService.tambahAnggota(nama, alamat, noTelepon);
        } catch (SQLException e) {
            System.out.println("Terjadi kesalahan database: " + e.getMessage());
        }
    }

    private static void prosesPeminjaman() {
        try {
            System.out.print("ID Buku: ");
            int idBuku = Integer.parseInt(scanner.nextLine());
            System.out.print("ID Anggota: ");
            int idAnggota = Integer.parseInt(scanner.nextLine());

            peminjamanService.prosesPeminjaman(idBuku, idAnggota);
        } catch (NumberFormatException e) {
            System.out.println("Input ID harus berupa angka.");
        } catch (StokBukuTidakCukupException | DataTidakDitemukanException e) {
            System.out.println(e.getMessage());
        } catch (SQLException e) {
            System.out.println("Terjadi kesalahan database: " + e.getMessage());
        }
    }

    private static void prosesPengembalian() {
        try {
            System.out.print("ID Peminjaman: ");
            int idPeminjaman = Integer.parseInt(scanner.nextLine());

            peminjamanService.prosesPengembalian(idPeminjaman);
        } catch (NumberFormatException e) {
            System.out.println("Input ID harus berupa angka.");
        } catch (DataTidakDitemukanException e) {
            System.out.println(e.getMessage());
        } catch (SQLException e) {
            System.out.println("Terjadi kesalahan database: " + e.getMessage());
        }
    }

    private static int bacaPilihan() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
