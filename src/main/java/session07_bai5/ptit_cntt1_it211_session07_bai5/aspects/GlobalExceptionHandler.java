package session07_bai5.ptit_cntt1_it211_session07_bai5.aspects;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import session07_bai5.ptit_cntt1_it211_session07_bai5.entity.ErrorResponse;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse>
    handleException(Exception ex) {

        ErrorResponse error = new ErrorResponse();

        error.setTimestamp(LocalDateTime.now());
        error.setStatus(400);
        error.setMessage(ex.getMessage());

        return ResponseEntity.badRequest().body(error);
    }
}