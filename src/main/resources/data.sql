-- Dane startowe aplikacji. Tabele tworzy Hibernate z encji, a ten plik Spring Boot uruchamia zaraz potem.
-- LAB 01: dopiszcie tu konta wszystkich osób z zespołu (reguła R1.03).

insert into user_account (email, display_name, role, created_at) values
    ('ola@student.merito.pl',   'Ola',   'USER',    current_timestamp),
    ('kuba@student.merito.pl',  'Kuba',  'USER',    current_timestamp),
    ('firma@example.com',       'Firma', 'PARTNER', current_timestamp),
    ('admin@example.com',       'Admin', 'ADMIN',   current_timestamp),
    ('piotr.przadka@student.merito.pl',  'Piotr',  'USER',    current_timestamp),
    ('mateusz.sierakowski@student.merito.pl',  'Mateusz',  'USER',    current_timestamp),
    ('grzegorz.pisowicz@student.merito.pl',  'Grzegorz',  'USER',    current_timestamp);



-- LAB 02: dopiszcie dane do swoich tabel (kolejność: najpierw tabele, na które wskazują klucze obce)

-- ===== LAB 02 · parking =====
INSERT INTO parking (name, capacity, hourly_rate, is_open, street, city, postal_code) VALUES ('Galeria Mokotów', 200, 6.50, true, 'Wołoska 12', 'Warszawa', '02-675');
INSERT INTO parking (name, capacity, hourly_rate, is_open, street, city, postal_code) VALUES ('Parking Centrum', 80, 5.00, true, 'Piotrkowska 45', 'Łódź', '90-425');
INSERT INTO parking (name, capacity, hourly_rate, is_open, street, city, postal_code) VALUES ('Stadion Narodowy', 500, 4.00, false, 'Księcia Józefa Poniatowskiego 1', 'Warszawa', '03-901');

-- ===== LAB 02 · app_user =====   (LAB 03: user_account_id -> 5 = Piotr, 6 = Mateusz, 7 = Grzegorz)
INSERT INTO app_user (username, email, phone_number, is_active, role, user_account_id) VALUES ('jan_kowalski', 'jan@example.com', '500600700', true, 'DRIVER', 5);
INSERT INTO app_user (username, email, phone_number, is_active, role, user_account_id) VALUES ('anna_nowak', 'anna@example.com', '600700800', true, 'OWNER', 6);
INSERT INTO app_user (username, email, phone_number, is_active, role, user_account_id) VALUES ('admin_root', 'admin@parking.com', NULL, true, 'ADMIN', 7);

-- ===== LAB 02 · vehicle =====   (LAB 03: app_user_id -> właściciel z sekcji app_user)
INSERT INTO vehicle (license_plate, brand, model, production_year, color, app_user_id) VALUES ('WA12345', 'Skoda', 'Octavia', 2020, 'Czarny', 1);
INSERT INTO vehicle (license_plate, brand, model, production_year, color, app_user_id) VALUES ('PO98765', 'Volkswagen', 'Golf', 2018, 'Srebrny', 1);
INSERT INTO vehicle (license_plate, brand, model, production_year, color, app_user_id) VALUES ('KR11122', 'Tesla', 'Model 3', 2023, 'Biały', 2);

-- ===== LAB 03 · amenity =====
INSERT INTO amenity (name, description, extra_fee, is_available) VALUES ('Ładowarka EV', 'Stanowisko ładowania samochodów elektrycznych 22 kW', 10.00, true);
INSERT INTO amenity (name, description, extra_fee, is_available) VALUES ('Monitoring', 'Całodobowy monitoring wizyjny', 0.00, true);
INSERT INTO amenity (name, description, extra_fee, is_available) VALUES ('Zadaszenie', 'Miejsca w hali lub pod wiatą', 2.00, true);

-- ===== LAB 03 · parking_amenity =====   (parking_id -> parking, amenity_id -> amenity)
INSERT INTO parking_amenity (parking_id, amenity_id) VALUES (1, 1);
INSERT INTO parking_amenity (parking_id, amenity_id) VALUES (1, 2);
INSERT INTO parking_amenity (parking_id, amenity_id) VALUES (1, 3);
INSERT INTO parking_amenity (parking_id, amenity_id) VALUES (2, 2);
INSERT INTO parking_amenity (parking_id, amenity_id) VALUES (3, 2);

-- ===== LAB 03 · reservation =====   (vehicle_id -> vehicle, parking_id -> parking)
INSERT INTO reservation (vehicle_id, parking_id, start_time, end_time, status, total_price) VALUES (1, 1, '2026-11-20 08:00:00', '2026-11-20 16:00:00', 'CONFIRMED', 52.00);
INSERT INTO reservation (vehicle_id, parking_id, start_time, end_time, status, total_price) VALUES (2, 2, '2026-11-21 10:00:00', '2026-11-21 12:00:00', 'NEW', 10.00);
INSERT INTO reservation (vehicle_id, parking_id, start_time, end_time, status, total_price) VALUES (3, 1, '2026-11-22 18:00:00', '2026-11-22 21:00:00', 'CANCELLED', NULL);
