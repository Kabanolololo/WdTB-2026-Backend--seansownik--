package pl.wsb.seansownik.rental.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.seansownik.customer.entity.Customer;
import pl.wsb.seansownik.rental.entity.Rental;
import pl.wsb.seansownik.rental.entity.RentalStatus;

import java.util.List;

/**
 * Repozytorium wypożyczeń. Od LAB 04 odpowiada na pytania inwestora:
 * P1 — {@link #findByFilm_TitleOrderByRentedOnDescIdDesc} (zapytanie pochodne przez relację),
 * P3 — {@link #revenueByFilm} (zestawienie GROUP BY z projekcją {@link FilmRevenue}).
 */
public interface RentalRepository extends JpaRepository<Rental, Long> {

    List<Rental> findByCustomer_FullName(String fullName);

    /** P1: kto i kiedy wypożyczał film o podanym tytule — od najnowszego wypożyczenia. */
    List<Rental> findByFilm_TitleOrderByRentedOnDescIdDesc(String title);

    List<Rental> findByStatus(RentalStatus status);

    long countByCustomer(Customer customer);

    /** P3: które filmy zarabiają najwięcej — tytuł, liczba wypożyczeń, suma przychodu, od największej sumy. */
    @Query("""
            select f.title as title, count(r) as rentals, sum(r.totalPrice) as revenue
            from Rental r join r.film f
            group by f.id, f.title
            order by sum(r.totalPrice) desc
            """)
    List<FilmRevenue> revenueByFilm();
}