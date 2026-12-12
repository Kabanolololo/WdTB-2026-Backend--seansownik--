package pl.wsb.seansownik.rental.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * P3 (LAB 04, na ocenę 4): zestawienie GROUP BY — które filmy zarabiają najwięcej.
 * Metoda {@link RentalRepository#revenueByFilm} zwraca projekcję {@link FilmRevenue}, nie encje.
 */
@DataJpaTest
class P3RentalRepositoryTest {

    @Autowired
    private RentalRepository rentals;

    @Test
    @DisplayName("P3 Które filmy zarabiają najwięcej? Tytuł, liczba wypożyczeń i suma przychodu, od największej sumy.")
    void p3RevenuePerFilm() {
        List<FilmRevenue> rows = rentals.revenueByFilm();

        assertThat(rows).extracting(FilmRevenue::getTitle)
                .containsExactly("Interstellar", "Incepcja", "Amelia");
        assertThat(rows).extracting(FilmRevenue::getRevenue)
                .hasSize(3);
        assertThat(rows.get(0).getRevenue()).isEqualByComparingTo("63.00");
        assertThat(rows.get(1).getRevenue()).isEqualByComparingTo("56.00");
        assertThat(rows.get(2).getRevenue()).isEqualByComparingTo("19.50");
    }

    @Test
    @Sql("/sql/p3.sql")
    @DisplayName("P3 Zestawienie liczy kilka wypożyczeń: Incepcja ma dwa, Amelia dwa")
    void p3RevenueCountsSeveralRentals() {
        List<FilmRevenue> rows = rentals.revenueByFilm();

        FilmRevenue inception = rows.stream().filter(r -> r.getTitle().equals("Incepcja")).findFirst().orElseThrow();
        assertThat(inception.getRentals()).isEqualTo(2);
        assertThat(inception.getRevenue()).isEqualByComparingTo("86.00");
        assertThat(rows.getFirst().getTitle()).isEqualTo("Incepcja");
    }

    @Test
    @DisplayName("P3 Każdy film z wypożyczeniami jest w zestawieniu dokładnie raz")
    void p3OneRowPerFilm() {
        List<FilmRevenue> rows = rentals.revenueByFilm();

        assertThat(rows).extracting(FilmRevenue::getTitle).doesNotHaveDuplicates().hasSize(3);
        assertThat(rows).allSatisfy(row -> assertThat(row.getRentals()).isPositive());
    }
}