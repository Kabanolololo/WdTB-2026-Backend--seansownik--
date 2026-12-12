
package pl.wsb.seansownik.rental.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pl.wsb.seansownik.catalog.entity.Film;
import pl.wsb.seansownik.catalog.repository.FilmRepository;
import pl.wsb.seansownik.customer.entity.Customer;
import pl.wsb.seansownik.customer.repository.CustomerRepository;
import pl.wsb.seansownik.rental.dto.NewRentalRequestDTO;
import pl.wsb.seansownik.rental.dto.RentalResponseDTO;
import pl.wsb.seansownik.rental.entity.Rental;
import pl.wsb.seansownik.rental.entity.RentalStatus;
import pl.wsb.seansownik.rental.repository.RentalRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class RentalService {

    private final RentalRepository rentals;
    private final CustomerRepository customers;
    private final FilmRepository films;

    public RentalService(
            RentalRepository rentals,
            CustomerRepository customers,
            FilmRepository films
    ) {
        this.rentals = rentals;
        this.customers = customers;
        this.films = films;
    }

    // GET - pobieranie wszystkich wypożyczeń
    public List<RentalResponseDTO> all() {
        return rentals.findAll()
                .stream()
                .map(RentalResponseDTO::from)
                .toList();
    }

    // POST - tworzenie nowego wypożyczenia
    @Transactional
    public RentalResponseDTO create(NewRentalRequestDTO request) {

        Customer customer = customers.findById(request.getCustomerId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Nie znaleziono klienta."));

        Film film = films.findById(request.getFilmId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Nie znaleziono filmu."));

        if (!film.hasAvailableCopy()) {
            throw new IllegalStateException("Brak dostępnych kopii filmu.");
        }

        LocalDate rentedOn = LocalDate.now();

        long days = ChronoUnit.DAYS.between(
                rentedOn,
                request.getDueOn()
        );

        String rentalNumber = "WYP-" + rentedOn.getYear() + "-"
                + String.format("%04d", rentals.count() + 1);

        BigDecimal totalPrice = film.getDailyRate()
                .multiply(BigDecimal.valueOf(days));

        film.takeCopy();

        Rental rental = new Rental(
                rentalNumber,
                rentedOn,
                request.getDueOn(),
                totalPrice,
                RentalStatus.RENTED,
                customer,
                film
        );

        Rental savedRental = rentals.save(rental);

        return RentalResponseDTO.from(savedRental);
    }
}
