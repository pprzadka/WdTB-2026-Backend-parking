package pl.wsb.parking.reservation.application;

import pl.wsb.parking.common.application.BusinessRuleException;

import java.time.LocalDateTime;

/** Reguła biznesowa: koniec rezerwacji musi być po jej początku (ApiErrors → 409). */
public class InvalidReservationPeriodException extends BusinessRuleException {

    public InvalidReservationPeriodException(LocalDateTime start, LocalDateTime end) {
        super("Koniec rezerwacji (" + end + ") musi być po jej początku (" + start + ")");
    }
}
