package in_.apcfss.in.exceptionsHandlers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<String> handleHttpMessageNotReadableException(HttpMessageNotReadableException ex) {
        String message = "Invalid payment type. Accepted values are: UPI, CREDIT_CARD, INTERNET.";
        if (ex.getMessage().contains("empty String")) {
            message = "Payment type cannot be empty.";
        }
        return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
    }
}