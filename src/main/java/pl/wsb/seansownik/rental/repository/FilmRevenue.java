package pl.wsb.seansownik.rental.repository;

import java.math.BigDecimal;

/**
 * Projekcja zestawienia P3 (LAB 04): wiersz wyniku „ile zarabia film”.
 * To nie encja, tylko widok zapytania; Spring Data wypełnia gettery kolumnami o tych samych aliasach
 * ({@code as title}, {@code as rentals}, {@code as revenue}).
 */
public interface FilmRevenue {

    String getTitle();

    long getRentals();

    BigDecimal getRevenue();
}
