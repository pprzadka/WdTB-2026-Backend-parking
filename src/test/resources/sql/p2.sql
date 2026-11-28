-- P2: druga nieanulowana rezerwacja na Galerii Mokotów (parking 1) w tym samym okresie, żeby test sprawdził distinct
insert into reservation (vehicle_id, parking_id, start_time, end_time, status, total_price) values (2, 1, '2026-11-21 14:00:00', '2026-11-21 16:00:00', 'CONFIRMED', 13.00);
