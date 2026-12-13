package pl.wsb.seansownik.rental.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import pl.wsb.seansownik.catalog.entity.Film;
import pl.wsb.seansownik.customer.entity.Customer;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "rental")
public class Rental {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "film_id", nullable = false)
    private Film film;

    @Column(name = "rental_number", nullable = false, unique = true, length = 30)
    private String rentalNumber;

    @Column(name = "rented_on", nullable = false)
    private LocalDate rentedOn;

    @Column(name = "due_on", nullable = false)
    private LocalDate dueOn;

    @Column(name = "total_price", nullable = false, precision = 8, scale = 2)
    private BigDecimal totalPrice;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private RentalStatus status;

    protected Rental() {
    }

    public Rental(String rentalNumber, LocalDate rentedOn, LocalDate dueOn, BigDecimal totalPrice, RentalStatus status) {
        this.rentalNumber = rentalNumber;
        this.rentedOn = rentedOn;
        this.dueOn = dueOn;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    public Rental(String rentalNumber, LocalDate rentedOn, LocalDate dueOn, BigDecimal totalPrice, RentalStatus status,
                 Customer customer, Film film) {
        this(rentalNumber, rentedOn, dueOn, totalPrice, status);
        this.customer = customer;
        this.film = film;
    }

    public Long getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Film getFilm() {
        return film;
    }

    public String getRentalNumber() {
        return rentalNumber;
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

    public void changeStatus(RentalStatus status) {
        this.status = status;
    }

}
