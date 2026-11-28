package pl.wsb.seansownik.rental.repository;

import java.time.LocalDate;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1RentalRepositoryTest {

    @Autowired
    private RentalRepository rentals;

    @Test
    @Sql("/sql/p1.sql")
    @DisplayName("P1 Kto i kiedy wypożyczał film o podanym tytule? Wypożyczenia od najnowszego")
    void p1FilmHistory() {
        var found = rentals.findByFilm_TitleOrderByRentedOnDescIdDesc("Incepcja");

        assertThat(found).extracting(r -> r.getRentalNumber())
                .containsExactly("P1-SAME-DAY", "P1-NEWER", "WYP-2026-001", "P1-OLDER");
        assertThat(found).extracting(r -> r.getCustomer().getFullName())
                .containsExactly("Anna Kowalska", "Ewa Wiśniewska", "Anna Kowalska", "Jan Nowak");
        assertThat(found).extracting(r -> r.getRentedOn()).containsExactly(
                LocalDate.of(2026, 11, 1), LocalDate.of(2026, 11, 1),
                LocalDate.of(2026, 10, 20), LocalDate.of(2026, 10, 12));
        assertThat(found).allSatisfy(r -> assertThat(r.getFilm().getTitle()).isEqualTo("Incepcja"));
    }

    @Test
    void unknownTitleHasNoRentals() {
        assertThat(rentals.findByFilm_TitleOrderByRentedOnDescIdDesc("Nieznany film")).isEmpty();
    }
}
