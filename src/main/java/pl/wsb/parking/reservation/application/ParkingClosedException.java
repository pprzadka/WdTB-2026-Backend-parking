package pl.wsb.parking.reservation.application;

import pl.wsb.parking.common.application.BusinessRuleException;

/** Reguła biznesowa: nie można zarezerwować miejsca na zamkniętym parkingu (ApiErrors → 409). */
public class ParkingClosedException extends BusinessRuleException {

    public ParkingClosedException(String parkingName) {
        super("Parking " + parkingName + " jest zamknięty, nie można na nim rezerwować");
    }
}
