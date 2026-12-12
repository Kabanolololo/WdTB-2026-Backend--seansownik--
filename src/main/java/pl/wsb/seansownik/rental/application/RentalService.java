package pl.wsb.seansownik.rental.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.seansownik.rental.repository.RentalRepository;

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

    // zależność przez konstruktor: pole final, bez @Autowired (R5.02)
    public RentalService(RentalRepository rentals) {
        this.rentals = rentals;
    }
}