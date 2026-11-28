-- P3: druga rezerwacja na Parkingu Centrum (parking 2), żeby test sprawdził grupowanie (2 rezerwacje, suma 10 + 40)
insert into reservation (vehicle_id, parking_id, start_time, end_time, status, total_price) values (3, 2, '2026-11-24 09:00:00', '2026-11-24 17:00:00', 'CONFIRMED', 40.00);
