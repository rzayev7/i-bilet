# Bilet

A concert ticketing backend — Spring Boot 4, PostgreSQL, Liquibase, Gradle.

## Run

1. Copy `.env.example` to `.env` and set `DB_PASSWORD`.
2. Start Docker Desktop.
3. Run `BiletApplication` from the IDE, or:

   ```bash
   ./gradlew bootRun
   ```

PostgreSQL starts with the app and stops with it. The API is on http://localhost:8080.

## License

MIT
