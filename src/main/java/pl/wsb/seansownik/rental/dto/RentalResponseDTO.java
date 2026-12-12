
package pl.wsb.seansownik.rental.dto;

import pl.wsb.seansownik.rental.entity.Rental;
import pl.wsb.seansownik.rental.entity.RentalStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

public class RentalResponseDTO {

    private Long id;
    private String rentalNumber;
    private String customer;
    private String film;
    private LocalDate rentedOn;
    private LocalDate dueOn;
    private BigDecimal totalPrice;
    private RentalStatus status;

    public RentalResponseDTO(
            Long id,
            String rentalNumber,
            String customer,
            String film,
            LocalDate rentedOn,
            LocalDate dueOn,
            BigDecimal totalPrice,
            RentalStatus status
    ) {
        this.id = id;
        this.rentalNumber = rentalNumber;
        this.customer = customer;
        this.film = film;
        this.rentedOn = rentedOn;
        this.dueOn = dueOn;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    public static RentalResponseDTO from(Rental rental) {
        return new RentalResponseDTO(
                rental.getId(),
                rental.getRentalNumber(),
                rental.getCustomer().getFullName(),
                rental.getFilm().getTitle(),
                rental.getRentedOn(),
                rental.getDueOn(),
                rental.getTotalPrice(),
                rental.getStatus()
        );
    }

    public Long getId() {
        return id;
    }

    public String getRentalNumber() {
        return rentalNumber;
    }

    public String getCustomer() {
        return customer;
    }

    public String getFilm() {
        return film;
    }

    public LocalDate getRentedOn() {
        return rentedOn;
    }

    public LocalDate getDueOn() {
        return dueOn;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public RentalStatus getStatus() {
        return status;
    }
}
