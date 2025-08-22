# Bank Simulator (Basics)

A minimal, working skeleton for a Bank Simulation project using **Java 21**, **Maven**, **JDBC (MySQL)**, and **Log4j2**.
Open in IntelliJ IDEA, configure your DB, run `Main` and start extending.

## Structure
```
bank-simulator/
├─ README.md
├─ docs/
│  ├─ architecture.md
│  └─ milestones.md
├─ reports/               # generated .txt/.csv at runtime
├─ db/
│  └─ schema.sql
├─ src/
│  ├─ main/java/com/example/bank/
│  │  ├─ model/
│  │  ├─ service/
│  │  ├─ service/impl/
│  │  ├─ storage/
│  │  ├─ controller/
│  │  ├─ exception/
│  │  ├─ alert/           # placeholders
│  │  ├─ report/          # placeholders
│  │  └─ app/
│  └─ main/resources/
│     ├─ application.properties
│     └─ log4j2.xml
│  └─ test/java/com/example/bank/
└─ pom.xml
```

## Quick Start
1. Create database and tables:
   ```sql
   SOURCE db/schema.sql;
   ```
2. Update `src/main/resources/application.properties` with your MySQL credentials.
3. Build:
   ```bash
   mvn clean package
   ```
4. Run `Main` from IntelliJ (or):
   ```bash
   mvn -q -DskipTests exec:java
   ```
   (You can also run directly from your IDE).

## Notes
- Logging configured with Log4j2 to console and `logs/bank-simulator.log` (daily rolling, 7 days).
- JDBC code is simple and safe enough to extend; wrap new features with proper transactions as needed.
