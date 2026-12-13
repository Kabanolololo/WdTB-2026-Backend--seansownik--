package pl.wsb.seansownik.rental.dto;

import pl.wsb.seansownik.rental.entity.Rental;
import pl.wsb.seansownik.rental.entity.RentalStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

/** To, co widzi klient API — nie encja. Mapowanie w jednym miejscu, woła je serwis. */
public class RentalResponseDTO {

    private final Long id;
    private final String rentalNumber;
    private final String customer;
    private final String film;
    private final LocalDate rentedOn;
    private final LocalDate dueOn;
    private final BigDecimal totalPrice;
    private final RentalStatus status;

    public RentalResponseDTO(Long id, String rentalNumber, String customer, String film,
                             LocalDate rentedOn, LocalDate dueOn, BigDecimal totalPrice, RentalStatus status) {
        this.id = id;
        this.rentalNumber = rentalNumber;
        this.customer = customer;
        this.film = film;
        this.rentedOn = rentedOn;
        this.dueOn = dueOn;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    // encja → DTO; relacje customer/film są LAZY, więc wolno je czytać TYLKO w transakcji serwisu
    public static RentalResponseDTO from(Rental r) {
        return new RentalResponseDTO(r.getId(), r.getRentalNumber(),
                r.getCustomer().getFullName(), r.getFilm().getTitle(),
                r.getRentedOn(), r.getDueOn(), r.getTotalPrice(), r.getStatus());
    }

    public Long getId() { return id; }

    public String getRentalNumber() { return rentalNumber; }

    public String getCustomer() { return customer; }

    public String getFilm() { return film; }

    public LocalDate getRentedOn() { return rentedOn; }

    public LocalDate getDueOn() { return dueOn; }

    public BigDecimal getTotalPrice() { return totalPrice; }

    public RentalStatus getStatus() { return status; }
}