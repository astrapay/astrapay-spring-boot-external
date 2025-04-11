package com.astrapay.exception;

import com.astrapay.enums.ErrorCode;

/**
 * Exception yang digunakan untuk menangani error terkait data Note dalam aplikasi.
 *
 * <p> Exception ini digunakan ketika:
 * <ul>
 *   <li>Note yang diminta tidak ditemukan</li>
 *   <li>Validasi data gagal</li>
 *   <li>Terjadi kesalahan akses ke database</li>
 * </ul>
 *
 * @author Riski Galang Saputra
 * @since 2025-03-16
 */
public class NoteException extends RuntimeException {
    private final ErrorCode errorCode;

    /**
     * Membuat instance NoteException dengan pesan error dan kode error tertentu.
     *
     * @param errorCode Kode error yang mendeskripsikan jenis kesalahan, misalnya {@code ErrorCode.NOTE_NOT_FOUND}
     * @param message Pesan yang menjelaskan kesalahan secara detail
     */
    public NoteException(ErrorCode errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    /**
     * Mengembalikan kode error yang terkait dengan exception ini.
     *
     * @return Kode error yang merepresentasikan jenis kesalahan.
     */
    public ErrorCode getErrorCode() {
        return errorCode;
    }
}
