package pl.wsb.seansownik.rental.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.seansownik.rental.entity.Rental;

import java.util.List;

public interface RentalRepository extends JpaRepository<Rental, Long> {

    List<Rental> findByCustomer_FullName(String fullName);
    List<Rental> findByFilm_TitleOrderByRentedOnDescIdDesc(String title);
    @Query("""
        select f.title as filmTitle,
               count(r) as rentalCount,
               sum(r.totalPrice) as totalRevenue
        from Rental r
        join r.film f
        group by f.id, f.title
        order by sum(r.totalPrice) desc
        """)
    List<FilmRevenue> findFilmsByRevenue();

}
