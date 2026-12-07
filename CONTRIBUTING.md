# Contributing

## Code style

- Java 17. Follow the Google Java Style Guide; `.editorconfig` holds the formatting settings.
- Package by feature (`catalog`, `pricing`, ...), not by layer.

## Money

- All monetary amounts go through `common.money.Money` (or `BigDecimal` inside it).
- Never use `double` or `float` for money, and never call `new BigDecimal(double)`.
- `Money` does not round by itself. Call `round()` explicitly where the business rules say so.

## Time

- Always get the current time from the injected `common.time.Clock`.
- Never call `Instant.now()`, `LocalDate.now()`, `LocalDateTime.now()` or
  `System.currentTimeMillis()` in production code. `SystemClock` is the only exception.
- In tests, use `FakeClock`.

## Logging

- Use SLF4J.
- `DEBUG`: routine, per-item logging (per request, per quote, per line).
- `INFO`: rare lifecycle events only, such as startup or configuration loaded.
- `WARN`: something went wrong but the system recovers by itself.
- `ERROR`: failures that need someone's attention.
- Never log secrets or customer personal data.

## Tests

- JUnit 5 and AssertJ.
- Core logic gets unit tests. Prefer fast tests that don't start Spring.
