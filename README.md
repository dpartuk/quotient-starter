# quotient-starter

Starter project for the Quotient pricing engine POC.

## Requirements

- Java 17
- Maven 3.8 or later

## Run the service

```bash
mvn spring-boot:run
```

The service starts on http://localhost:8080.

## Run the tests

```bash
mvn test
```

`PricingFixturesTest` checks the sample quotes in `src/test/resources/quotes/`. It is disabled
until a `PricingEngine` implementation exists; remove the `@Disabled` annotation to run it.

## Layout

| Path | What it holds |
|---|---|
| `src/main/java/com/example/quotient/catalog` | `Product`, `PriceBook` and the code that loads them |
| `src/main/java/com/example/quotient/catalog/fx` | `FxRates` |
| `src/main/java/com/example/quotient/common/money` | `Money` |
| `src/main/java/com/example/quotient/common/time` | `Clock` abstraction |
| `src/main/java/com/example/quotient/pricing` | Quote input and output types, and the `PricingEngine` interface |
| `src/main/resources/catalog` | `price-book.json` and `fx-rates.json` |
| `src/main/resources/pricing/rules.json` | Current discount rules |
| `src/test/resources/quotes` | Five sample quotes with expected results |

See `CONTRIBUTING.md` for team conventions.
