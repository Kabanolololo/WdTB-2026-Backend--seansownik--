package pl.wsb.seansownik.rental.application;

/** Brak wypożyczenia o podanym id → ApiErrors zamieni to na 404. */
public class RentalNotFoundException extends RuntimeException {

    public RentalNotFoundException(Long id) {
        super("Wypożyczenie " + id + " nie istnieje");
    }
}