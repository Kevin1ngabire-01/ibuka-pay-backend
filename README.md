# IbukaPay Backend

- **Student:** Ingabire Kevin
- **Student ID:** 27780
- **Project:** IbukaPay
- **Course:** INSY 8322 Web Technology and Internet (AUCA), Mid-Term Examination 2026-2027 (1)
- **Lecturer:** Patrick DUSHIMIMANA

IbukaPay reminds subscribers about recurring bills so that no payment deadline is missed.
Built with Spring Boot, Spring Data JPA and PostgreSQL.

## Steps to run the API

1. Install Java 17+, Maven and PostgreSQL.
2. Create the database:
   ```sql
   CREATE DATABASE ibuka_pay;
   ```
3. Check `src/main/resources/application.properties` and set your PostgreSQL username and password
   (default: `postgres` / `postgres`, url `jdbc:postgresql://localhost:5432/ibuka_pay`).
4. Run the application:
   ```bash
   mvn spring-boot:run
   ```
5. The API is available at `http://localhost:8080`. The tables are created automatically
   (`spring.jpa.hibernate.ddl-auto=update`) and every SQL query is printed in the console
   (`spring.jpa.show-sql=true`).
6. Enter the Step 0 seed data through the `POST /api/{path}/save` endpoints in this order:
   bill-categories, pay-codes, billers, subscribers, bills (then payments).
   Postman collection: `ibuka-pay-midterm.postman_collection.json`.

## Packages

`model` (entities + `BillStatus`), `repository`, `service`, `controller`.

## Endpoints

| Path | Endpoints |
|---|---|
| `/api/bill-categories` | `save`, `all`, `{id}`, `update/{id}`, `delete/{id}`, `unused` (C3) |
| `/api/pay-codes` | `save`, `all`, `{id}`, `update/{id}`, `delete/{id}`, `free` (C2) |
| `/api/billers` | CRUD, `by-bill-category?name=` (C1), `PUT {billerId}/bill-categories/{billCategoryId}` (D3), `PATCH {billerId}/pay-code?codeNumber=` (D4) |
| `/api/subscribers` | CRUD, `by-last-name?lastName=` (B1), `of-biller/{billerId}` (C4) |
| `/api/bills` | CRUD (D1, E3), `by-status` (B2), `between` (B3), `PATCH {id}/status` (D2), `stats/by-status` (F1), `PATCH cancel-day` (F2), `page` (bonus) |
| `/api/payments` | `save?billId=` (E1), `subscriber/{phone}` (E2), `all`, `{id}`, `delete/{id}` (E3) |
| `/api/dashboard` | `summary` (bonus) |
