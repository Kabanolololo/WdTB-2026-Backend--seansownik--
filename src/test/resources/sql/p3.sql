-- Dane tylko dla testu P3 (LAB 04). Wczytuje je @Sql("/sql/p3.sql") przy teście; data.sql zostaje bez zmian.
-- Po tych wierszach przychód: Incepcja 86.00 (2 wypożyczenia), Interstellar 63.00 (1), Amelia 30.00 (2).
insert into rental (rental_number, rented_on, due_on, total_price, status, customer_id, film_id) values
    ('WYP-2026-104', '2026-11-01', '2026-11-08', 30.00, 'RETURNED', 1, 1),
    ('WYP-2026-105', '2026-11-02', '2026-11-09', 10.50, 'RETURNED', 2, 2);