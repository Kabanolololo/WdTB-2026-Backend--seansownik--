
package pl.wsb.seansownik.rental.repository;

import java.math.BigDecimal;

public interface FilmRevenue {

    String getFilmTitle();

    long getRentalCount();

    BigDecimal getTotalRevenue();
}
