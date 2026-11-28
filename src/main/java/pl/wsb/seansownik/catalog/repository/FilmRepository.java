package pl.wsb.seansownik.catalog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.seansownik.catalog.entity.Film;

public interface FilmRepository extends JpaRepository<Film, Long> {
}
