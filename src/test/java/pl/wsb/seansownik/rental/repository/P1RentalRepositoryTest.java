package pl.wsb.seansownik.rental.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.seansownik.rental.entity.Rental;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * P1 (LAB 04): historia wypożyczeń filmu o podanym tytule, od najnowszego.
 * Test @DataJpaTest uruchamia czystą bazę H2 z danymi z data.sql; dodatkowy wiersz dokłada sql/p1.sql.
 */
@DataJpaTest
class P1RentalRepositoryTest {

    @Autowired
    private RentalRepository rentals;

    @Test
    @Sql("/sql/p1.sql")
    @DisplayName("P1 Kto i kiedy wypożyczał film o podanym tytule? Wypożyczenia od najnowszego.")
    void p1RentalsOfFilmNewestFirst() {
        List<Rental> found = rentals.findByFilm_TitleOrderByRentedOnDescIdDesc("Incepcja");

        assertThat(found).extracting(Rental::getRentalNumber)
                .containsExactly("WYP-2026-101", "WYP-2026-001");
        assertThat(found).extracting(Rental::getRentedOn)
                .isSortedAccordingTo(java.util.Comparator.reverseOrder());
        assertThat(found.getFirst().getCustomer().getFullName()).isEqualTo("Jan Nowak");
        assertThat(found).extracting(rental -> rental.getFilm().getTitle())
                .containsOnly("Incepcja");
    }

    @Test
    @DisplayName("P1 Film bez wypożyczeń nie ma historii, więc wynik jest pusty")
    void p1FilmWithoutRentals() {
        assertThat(rentals.findByFilm_TitleOrderByRentedOnDescIdDesc("Nieistniejący film")).isEmpty();
    }

    @Test
    @DisplayName("P1 Wypożyczenia filmu, który wypożyczono raz, zwracają jeden wiersz z danymi klienta")
    void p1SingleRentalOfFilm() {
        List<Rental> found = rentals.findByFilm_TitleOrderByRentedOnDescIdDesc("Amelia");

        assertThat(found).hasSize(1);
        assertThat(found.getFirst().getRentedOn()).isEqualTo(LocalDate.of(2026, 10, 10));
        assertThat(found.getFirst().getCustomer().getFullName()).isEqualTo("Jan Nowak");
    }
}