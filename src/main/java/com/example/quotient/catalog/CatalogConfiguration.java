package com.example.quotient.catalog;

import com.example.quotient.catalog.fx.FxRates;
import com.example.quotient.common.money.Money;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Currency;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

/** Loads the price book and exchange rates from {@code src/main/resources/catalog}. */
@Configuration
public class CatalogConfiguration {

  private static final Logger log = LoggerFactory.getLogger(CatalogConfiguration.class);

  @Bean
  PriceBook priceBook(ObjectMapper objectMapper) throws IOException {
    PriceBookFile file = read(objectMapper, "catalog/price-book.json", PriceBookFile.class);
    List<Product> products = new ArrayList<>();
    Map<String, Map<Currency, Money>> listPrices = new LinkedHashMap<>();
    for (ProductEntry entry : file.products()) {
      products.add(new Product(entry.id(), entry.name()));
      Map<Currency, Money> prices = new LinkedHashMap<>();
      entry
          .prices()
          .forEach(
              (code, amount) -> {
                Currency currency = Currency.getInstance(code);
                prices.put(currency, Money.of(amount, currency));
              });
      listPrices.put(entry.id(), prices);
    }
    log.info("Loaded price book with {} products", products.size());
    return new PriceBook(products, listPrices);
  }

  @Bean
  FxRates fxRates(ObjectMapper objectMapper) throws IOException {
    FxRatesFile file = read(objectMapper, "catalog/fx-rates.json", FxRatesFile.class);
    Map<Currency, BigDecimal> rates = new LinkedHashMap<>();
    file.rates().forEach((code, rate) -> rates.put(Currency.getInstance(code), new BigDecimal(rate)));
    log.info("Loaded {} exchange rates from {}", rates.size(), file.base());
    return new FxRates(Currency.getInstance(file.base()), rates);
  }

  private static <T> T read(ObjectMapper objectMapper, String path, Class<T> type)
      throws IOException {
    try (InputStream in = new ClassPathResource(path).getInputStream()) {
      return objectMapper.readValue(in, type);
    }
  }

  record PriceBookFile(List<ProductEntry> products) {}

  record ProductEntry(String id, String name, Map<String, String> prices) {}

  record FxRatesFile(String base, String asOf, Map<String, String> rates) {}
}
