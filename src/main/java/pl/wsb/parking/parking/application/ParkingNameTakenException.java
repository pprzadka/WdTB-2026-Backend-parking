package pl.wsb.parking.parking.application;

import pl.wsb.parking.common.application.BusinessRuleException;

/** Reguła biznesowa: nazwa parkingu musi być unikalna (ApiErrors → 409). */
public class ParkingNameTakenException extends BusinessRuleException {

    public ParkingNameTakenException(String name) {
        super("Parking o nazwie " + name + " już istnieje");
    }
}
