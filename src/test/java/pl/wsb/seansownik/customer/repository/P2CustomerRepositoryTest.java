package pl.wsb.seansownik.customer.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.seansownik.rental.entity.RentalStatus;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2CustomerRepositoryTest {

    @Autowired
    private CustomerRepository customers;

    @Test
    @Sql("/sql/p2.sql")
    @DisplayName("P2 Ktorzy klienci maja co najmniej jedno wypozyczenie o podanym statusie? Kazdy klient tylko raz")
    void p2CustomersByRentalStatus() {
        var found = customers.findCustomersWithRentalStatus(RentalStatus.RENTED);

        assertThat(found).extracting(c -> c.getFullName())
                .containsExactly("Anna Kowalska", "Jan Nowak");
    }

    @Test
    @DisplayName("P2 Klienci dla statusu OVERDUE")
    void p2OverdueCustomers() {
        var found = customers.findCustomersWithRentalStatus(RentalStatus.OVERDUE);

        assertThat(found).extracting(c -> c.getFullName())
                .containsExactly("Ewa Wiśniewska");
    }
}
