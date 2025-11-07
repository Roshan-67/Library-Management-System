# Library Management System (Java Swing + MySQL JDBC)

GUI matches your screenshot: table (ID, Book Name, Status) and bottom controls (Book ID, Book Name, Add, Issue, Return).

## Tech
- Java 17 (Swing)
- MySQL + JDBC
- Maven + Shade (runnable JAR)

## Setup

1. Install Java 17, Maven, MySQL.
2. Create DB and sample rows:
   ```bash
   mysql -u Roshan -p < sql/schema.sql
   ```
3. Update `src/main/resources/application.properties` if your MySQL host/port/db are different.

## Build & Run

```bash
mvn clean package
java -jar target/lms-1.0.0-shaded.jar
```

## Notes
- Add requires Book ID (int) and Book Name.
- Issue/Return use only Book ID.
