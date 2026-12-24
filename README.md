# Order Management System

A desktop app to create, edit and delete clients, products and orders. It uses Java 21, JavaFX and PostgreSQL.

- An order larger than the stock is rejected.
- Placing an order reduces the stock and creates a bill.
- One generic data-access class builds the SQL for every table with reflection.

## Structure

| Package | Role |
|---|---|
| `model` | Client, product, order and bill |
| `dao` | Database access |
| `bll` | Business rules |
| `presentation` | JavaFX screens |
| `connection` | Database connection |

## Run

You need JDK 21 and PostgreSQL.

1. Create the database and load the dump:

   ```bash
   createdb -U postgres management
   pg_restore -U postgres -d management dump-management-202405311329.sql
   ```

2. Set your own database user and password in `ConnectionFactory.java`.
3. Start the app:

   ```bash
   sh mvnw javafx:run
   ```

The full write-up is in [the documentation PDF](PT2024_Documentation_Assignment3.pdf). University assignment, 2024.
