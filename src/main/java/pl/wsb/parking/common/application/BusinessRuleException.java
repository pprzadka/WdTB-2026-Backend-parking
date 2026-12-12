package pl.wsb.parking.common.application;

/**
 * LAB 05: baza dla wyjątków „łamie regułę biznesową”. Każda osoba dziedziczy po niej swój wyjątek
 * (np. ParkingClosedException), a {@link pl.wsb.parking.common.web.ApiErrors} zamienia każdy z nich na 409.
 * Dzięki temu nikt nie musi dopisywać nowej metody do ApiErrors i gałęzie nie mają konfliktów.
 */
public abstract class BusinessRuleException extends RuntimeException {

    protected BusinessRuleException(String message) {
        super(message);
    }
}
