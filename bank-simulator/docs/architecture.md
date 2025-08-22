# Architecture (High Level)

- **Controller**: Accepts input (CLI in `Main` for now) and orchestrates calls.
- **Service**: Business logic contracts (`AccountService`).
- **Service Impl**: JDBC-based implementation (`AccountServiceImpl`).
- **Storage**: DB connection factory (`DBConnection`).
- **Model**: Domain objects (`Account`).
- **Exception**: Domain-specific exceptions (e.g., `BankException`).

Flow: `Main` → `AccountController` → `AccountService` → `AccountServiceImpl` → JDBC → MySQL
