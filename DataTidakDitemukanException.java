package exception;

/**
 * Exception ini dilempar ketika data buku, anggota, atau peminjaman
 * yang dicari tidak ditemukan di database.
 */
public class DataTidakDitemukanException extends Exception {

    public DataTidakDitemukanException(String message) {
        super(message);
    }
}
