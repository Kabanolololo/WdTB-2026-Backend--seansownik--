
package pl.wsb.seansownik.rental.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import pl.wsb.seansownik.rental.application.RentalService;
import pl.wsb.seansownik.rental.dto.NewRentalRequestDTO;
import pl.wsb.seansownik.rental.dto.RentalResponseDTO;

import java.net.URI;
import java.util.List;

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
    public ResponseEntity<RentalResponseDTO> create(
            @Valid @RequestBody NewRentalRequestDTO request
    ) {
        RentalResponseDTO rental = rentalService.create(request);

        return ResponseEntity
                .created(URI.create("/api/rentals/" + rental.getId()))
                .body(rental);
    }
}
