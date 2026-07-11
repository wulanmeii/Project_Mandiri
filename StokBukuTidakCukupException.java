package exception;

/**
 * Exception ini dilempar ketika buku yang ingin dipinjam
 * sudah tidak memiliki stok yang cukup (stok = 0).
 */
public class StokBukuTidakCukupException extends Exception {

    public StokBukuTidakCukupException(String message) {
        super(message);
    }
}
