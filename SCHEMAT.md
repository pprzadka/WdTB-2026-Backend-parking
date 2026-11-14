# Schemat bazy danych

Plik generują reguły projektu (panel Maven → Lifecycle → verify). Nie edytujcie go ręcznie.

Tabele: 7 (w tym tabele łączące @ManyToMany: parking_amenity) · kolumny: 39 · relacje: 3 × @ManyToOne, 2 × @OneToMany, 1 × @OneToOne, 1 × @ManyToMany

| Tabela | Encja | Kolumny | Klucze obce |
|---|---|---|---|
| amenity | Amenity | 5 | — |
| app_user | AppUser | 7 | user_account_id |
| parking | Parking | 8 | — |
| reservation | Reservation | 7 | parking_id, vehicle_id |
| user_account | UserAccount | 5 | — |
| vehicle | Vehicle | 7 | app_user_id |

```mermaid
erDiagram
    amenity {
        Long id PK
        String description
        BigDecimal extra_fee
        Boolean is_available
        String name
    }
    app_user {
        Long id PK
        String email
        Boolean is_active
        String phone_number
        UserRole role
        Long user_account_id FK
        String username
    }
    parking {
        Long id PK
        Integer capacity
        String city
        BigDecimal hourly_rate
        Boolean is_open
        String name
        String postal_code
        String street
    }
    reservation {
        Long id PK
        LocalDateTime end_time
        Long parking_id FK
        LocalDateTime start_time
        ReservationStatus status
        BigDecimal total_price
        Long vehicle_id FK
    }
    user_account {
        Long id PK
        LocalDateTime created_at
        String display_name
        String email
        AccountRole role
    }
    vehicle {
        Long id PK
        Long app_user_id FK
        String brand
        String color
        String license_plate
        String model
        Integer production_year
    }
    app_user ||--o{ vehicle : "app_user_id"
    parking ||--o{ reservation : "parking_id"
    parking }o--o{ amenity : "parking_amenity"
    user_account |o--o| app_user : "user_account_id"
    vehicle ||--o{ reservation : "vehicle_id"
```
