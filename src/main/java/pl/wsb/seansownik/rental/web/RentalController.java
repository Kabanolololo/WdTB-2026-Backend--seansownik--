package pl.wsb.seansownik.rental.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.seansownik.rental.application.RentalService;

/**
 * Kontroler REST wypożyczeń (warstwa web): przyjmuje żądanie HTTP, woła serwis i oddaje DTO.
 * Nie podejmuje decyzji i nie dotyka repozytorium.
 *
 * <p>Szkielet LAB 05: każda osoba dopisuje tu swoje endpointy pod wspólnym prefiksem {@code /api/rentals}.
 */
@RestController
@RequestMapping("/api/rentals")
public class RentalController {

    private final RentalService service;

    public RentalController(RentalService service) {
        this.service = service;
    }
}