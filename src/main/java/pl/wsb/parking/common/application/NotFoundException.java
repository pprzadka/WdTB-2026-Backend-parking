package pl.wsb.parking.common.application;

/**
 * LAB 05: wspólny wyjątek „nie ma takiego elementu”. Rzuca go serwis (np. brak pojazdu o podanym id),
 * a {@link pl.wsb.parking.common.web.ApiErrors} zamienia go na odpowiedź 404.
 */
public class NotFoundException extends RuntimeException {

    public NotFoundException(String what, Object id) {
        super(what + " o id " + id + " nie istnieje");
    }
}
