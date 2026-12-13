package pl.wsb.seansownik.rental.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.seansownik.catalog.entity.Film;
import pl.wsb.seansownik.catalog.repository.FilmRepository;
import pl.wsb.seansownik.customer.entity.Customer;
import pl.wsb.seansownik.customer.repository.CustomerRepository;
import pl.wsb.seansownik.rental.dto.NewRentalRequestDTO;
import pl.wsb.seansownik.rental.dto.FilmRevenueDTO;
import pl.wsb.seansownik.rental.dto.RentalResponseDTO;
import pl.wsb.seansownik.rental.entity.RentalStatus;
import pl.wsb.seansownik.rental.entity.Rental;
import pl.wsb.seansownik.rental.repository.RentalRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

/**
 * Serwis wypożyczeń (warstwa application): tu są decyzje i reguły biznesowe.
 * Kontroler woła tylko serwis, serwis woła repozytorium. Encje mapuje na DTO, więc nie wychodzą poza tę klasę.
 *
 * <p>Szkielet LAB 05: każda osoba dopisuje tu swoje metody (lista, POST, po id, raport P3).
 */
@Service
@Transactional(readOnly = true)
public class RentalService {

    private final RentalRepository rentals;
    private final CustomerRepository customers;
    private final FilmRepository films;

    // zależność przez konstruktor: pole final, bez @Autowired (R5.02)
    public RentalService(RentalRepository rentals, CustomerRepository customers, FilmRepository films) {
        this.rentals = rentals;
        this.customers = customers;
        this.films = films;
    }

    public List<RentalResponseDTO> all() {
        return rentals.findAll().stream().map(RentalResponseDTO::from).toList();
    }

    @Transactional
    public RentalResponseDTO create(NewRentalRequestDTO request) {
        Customer customer = customers.findById(request.getCustomerId())
                .orElseThrow(() -> new IllegalArgumentException("Nie znaleziono klienta."));

        Film film = films.findById(request.getFilmId())
                .orElseThrow(() -> new IllegalArgumentException("Nie znaleziono filmu."));

        if (!film.hasAvailableCopy()) {
            throw new IllegalStateException("Brak dostępnych kopii filmu.");
        }

        LocalDate rentedOn = LocalDate.now();
        long days = ChronoUnit.DAYS.between(rentedOn, request.getDueOn());

        String rentalNumber = "WYP-" + rentedOn.getYear() + "-" + String.format("%04d", rentals.count() + 1);
        BigDecimal totalPrice = film.getDailyRate().multiply(BigDecimal.valueOf(days));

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

        return RentalResponseDTO.from(rentals.save(rental));
    }

    // GET /api/rentals/{id}: jedno wypożyczenie; brak elementu → RentalNotFoundException (ApiErrors zamieni na 404)
    public RentalResponseDTO byId(Long id) {
        return RentalResponseDTO.from(find(id));
    }

    // GET /api/rentals/revenue-by-film: raport z pytania inwestora P3 z LAB 04 (GROUP BY)
    public List<FilmRevenueDTO> revenueByFilm() {
        return rentals.revenueByFilm().stream().map(FilmRevenueDTO::from).toList();
    }

    @Transactional
    public RentalResponseDTO updateStatus(Long id, RentalStatus status) {
        Rental rental = find(id);
        rental.changeStatus(status);
        return RentalResponseDTO.from(rental);
    }

    // pomocnicza: encja do użytku wewnątrz serwisu; brak elementu → 404
    private Rental find(Long id) {
        return rentals.findById(id)
                .orElseThrow(() -> new RentalNotFoundException(id));
    }
}