package pl.wsb.seansownik.rental.dto;

import pl.wsb.seansownik.rental.repository.FilmRevenue;

import java.math.BigDecimal;

/** Jeden wiersz raportu P3. Wejściem jest projekcja z repozytorium, nie encja. */
public class FilmRevenueDTO {

    private final String title;
    private final long rentals;
    private final BigDecimal revenue;

    public FilmRevenueDTO(String title, long rentals, BigDecimal revenue) {
        this.title = title;
        this.rentals = rentals;
        this.revenue = revenue;
    }

    // projekcja zapytania → DTO; aliasy "as title / as rentals / as revenue" pasują do getterów FilmRevenue
    public static FilmRevenueDTO from(FilmRevenue row) {
        return new FilmRevenueDTO(row.getTitle(), row.getRentals(), row.getRevenue());
    }

    public String getTitle() { return title; }

    public long getRentals() { return rentals; }

    public BigDecimal getRevenue() { return revenue; }
}