package pl.wsb.seansownik.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.seansownik.customer.entity.Customer;
import pl.wsb.seansownik.rental.entity.RentalStatus;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    // Zwraca unikalnych klientów, którzy mają co najmniej jedno wypożyczenie w podanym statusie.
    @Query("""
            select distinct c
            from Customer c join c.rentals r
            where r.status = :status
            order by c.fullName
            """)
    List<Customer> findCustomersWithRentalStatus(@Param("status") RentalStatus status);
}
