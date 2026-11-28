package pl.wsb.seansownik.catalog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.seansownik.catalog.entity.Genre;

public interface GenreRepository extends JpaRepository<Genre, Long> {
}
