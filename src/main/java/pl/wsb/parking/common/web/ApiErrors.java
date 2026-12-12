package pl.wsb.parking.common.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.parking.common.application.BusinessRuleException;
import pl.wsb.parking.common.application.NotFoundException;

/**
 * LAB 05: wspólna obsługa błędów wszystkich kontrolerów. Serwis rzuca wyjątek,
 * a ta klasa zamienia go na odpowiedź w standardowym formacie ProblemDetail (pola status, title, detail).
 */
@RestControllerAdvice
public class ApiErrors {

    // brak elementu (np. GET /api/parkings/99): 404
    @ExceptionHandler(NotFoundException.class)
    public ProblemDetail notFound(NotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    // złamana reguła biznesowa (np. rezerwacja na zamkniętym parkingu): 409
    @ExceptionHandler(BusinessRuleException.class)
    public ProblemDetail businessRule(BusinessRuleException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }
}
