package com.astrapay.controller.advice;

import com.astrapay.dto.BaseResponse;
import com.astrapay.enums.ErrorCode;
import com.astrapay.exception.NoteException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.validation.ConstraintViolationException;
import java.util.Map;

/**
 * Global Exception Advice untuk menangani berbagai jenis exception dalam aplikasi.
 *
 * <p> Class ini secara otomatis menangkap exception yang terjadi dalam controller
 * dan mengembalikan response yang sesuai dengan standar {@link BaseResponse}.
 *
 * <p> Jenis error yang ditangani:
 * <ul>
 *   <li>{@link NoteException} - Exception khusus untuk error terkait Note</li>
 *   <li>{@link DataAccessException} - Exception dari Spring Data (misalnya error database)</li>
 *   <li>{@link MethodArgumentNotValidException} - Validasi request body gagal</li>
 *   <li>{@link ConstraintViolationException} - Validasi parameter request gagal</li>
 *   <li>{@link Exception} - Exception umum untuk error tak terduga</li>
 * </ul>
 *
 * @author Riski Galang Saputra
 * @since 2025-03-16
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionAdvice {

    /**
     * Peta yang menghubungkan {@link ErrorCode} dengan {@link HttpStatus}.
     */
    private static final Map<ErrorCode, HttpStatus> ERROR_STATUS_MAP = Map.of(
            ErrorCode.NOTE_NOT_FOUND, HttpStatus.NOT_FOUND,
            ErrorCode.INVALID_NOTE, HttpStatus.BAD_REQUEST,
            ErrorCode.DATABASE_ERROR, HttpStatus.INTERNAL_SERVER_ERROR
    );

    /**
     * Menangani {@link NoteException} yang terjadi dalam aplikasi.
     *
     * @param ex Exception yang dilemparkan
     * @return Response dengan status HTTP yang sesuai berdasarkan {@link ErrorCode}
     */
    @ExceptionHandler(NoteException.class)
    public ResponseEntity<BaseResponse<Void>> handleNoteException(NoteException ex) {
        HttpStatus status = ERROR_STATUS_MAP.getOrDefault(ex.getErrorCode(), HttpStatus.INTERNAL_SERVER_ERROR);
        log.error("NoteException occurred: {}, Status: {}", ex.getMessage(), status);
        return ResponseEntity.status(status).body(BaseResponse.error(ex.getMessage(), null));
    }

    /**
     * Menangani error yang berhubungan dengan database, misalnya kegagalan query.
     *
     * @param ex Exception dari Spring Data
     * @return Response dengan status HTTP 500 (Internal Server Error)
     */
    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<BaseResponse<Void>> handleDatabaseException(DataAccessException ex) {
        log.error("Database error occurred: {}", ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(BaseResponse.error("Database error, please try again later.", null));
    }

    /**
     * Menangani error validasi yang terjadi saat request body tidak valid.
     *
     * @param ex Exception dari validasi @Valid pada request body
     * @return Response dengan status HTTP 400 (Bad Request)
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<BaseResponse<Void>> handleValidationException(MethodArgumentNotValidException ex) {
        String errorMessage = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .findFirst()
                .orElse("Validation error");
        log.warn("Validation failed: {}", errorMessage);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(BaseResponse.error(errorMessage, null));
    }

    /**
     * Menangani error validasi parameter request seperti @RequestParam dan @PathVariable.
     *
     * @param ex Exception dari validasi constraint
     * @return Response dengan status HTTP 400 (Bad Request)
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<BaseResponse<Void>> handleConstraintViolationException(ConstraintViolationException ex) {
        String errorMessage = ex.getConstraintViolations().stream()
                .map(violation -> violation.getPropertyPath() + ": " + violation.getMessage())
                .findFirst()
                .orElse("Invalid input");
        log.warn("Constraint violation: {}", errorMessage);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(BaseResponse.error(errorMessage, null));
    }

    /**
     * Menangani error tak terduga yang tidak termasuk dalam kategori lain.
     *
     * @param ex Exception yang tidak teridentifikasi sebelumnya
     * @return Response dengan status HTTP 500 (Internal Server Error)
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<BaseResponse<Void>> handleGenericException(Exception ex) {
        log.error("Unexpected error occurred: {}", ex.getMessage(), ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(BaseResponse.error("An unexpected error occurred, please try again later.", null));
    }
}
