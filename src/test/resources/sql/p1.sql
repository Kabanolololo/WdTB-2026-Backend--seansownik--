-- Dane tylko dla testu P1 (LAB 04). Wczytuje je @Sql("/sql/p1.sql") przy teście; data.sql zostaje bez zmian.
-- Dodatkowe wypożyczenie Incepcji, nowsze niż WYP-2026-001, żeby sprawdzić kolejność od najnowszego.
insert into rental (rental_number, rented_on, due_on, total_price, status, customer_id, film_id) values
    ('WYP-2026-101', '2026-11-15', '2026-11-22', 48.00, 'RENTED', 2, 1);