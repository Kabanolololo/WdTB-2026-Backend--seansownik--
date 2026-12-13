package pl.wsb.seansownik.rental.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.seansownik.rental.dto.NewRentalRequestDTO;
import pl.wsb.seansownik.rental.application.RentalService;
import pl.wsb.seansownik.rental.dto.FilmRevenueDTO;
import pl.wsb.seansownik.rental.dto.RentalResponseDTO;
import pl.wsb.seansownik.rental.dto.UpdateRentalStatusRequestDTO;

import java.net.URI;
import java.util.List;

/**
 * Kontroler REST wypożyczeń (warstwa web): przyjmuje żądanie HTTP, woła serwis i oddaje DTO.
 * Nie podejmuje decyzji i nie dotyka repozytorium.
 *
 * <p>Szkielet LAB 05: każda osoba dopisuje tu swoje endpointy pod wspólnym prefiksem {@code /api/rentals}.
 */
@RestController
@RequestMapping("/api/rentals")
public class RentalController {

    private final RentalService rentalService;

    public RentalController(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    @GetMapping
    public List<RentalResponseDTO> getAll() {
        return rentalService.all();
    }

    @PostMapping
    public ResponseEntity<RentalResponseDTO> create(@Valid @RequestBody NewRentalRequestDTO request) {
        RentalResponseDTO rental = rentalService.create(request);
        return ResponseEntity.created(URI.create("/api/rentals/" + rental.getId())).body(rental);
    }

    // GET /api/rentals/7 → 200 albo 404 (RentalNotFoundException obsługuje ApiErrors)
    @GetMapping("/{id}")
    public RentalResponseDTO byId(@PathVariable Long id) {
        return rentalService.byId(id);
    }

    // GET /api/rentals/revenue-by-film → raport z pytania inwestora P3 z LAB 04
    @GetMapping("/revenue-by-film")
    public List<FilmRevenueDTO> revenueByFilm() {
        return rentalService.revenueByFilm();
    }

    // PATCH /api/rentals/{id}/status → zmiana pojedynczego pola (statusu)
    @PatchMapping("/{id}/status")
    public RentalResponseDTO updateStatus(@PathVariable Long id, @Valid @RequestBody UpdateRentalStatusRequestDTO request) {
        return rentalService.updateStatus(id, request.getStatus());
    }
}