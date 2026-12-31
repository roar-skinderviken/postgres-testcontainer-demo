# postgres-testcontainer-demo
Micronaut 5 Kotlin app using PostgreSQL Testcontainers with Kotest.

Requires JDK 25 and Docker.

### Run tests
```shell
./mvnw clean verify
```

### Misc
If you're adding your own `@Entity` annotated classes, don't forget to create tables in resources/db.migration/V01__create_tables.sql
