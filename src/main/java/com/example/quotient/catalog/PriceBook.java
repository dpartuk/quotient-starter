package com.example.quotient.catalog;

import com.example.quotient.common.money.Money;
import java.util.Collection;
import java.util.Currency;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * List prices of every product, per currency.
 *
 * <p>Not every product has a price in every currency.
 */
public final class PriceBook {

  private final Map<String, Product> products = new LinkedHashMap<>();
  private final Map<String, Map<Currency, Money>> listPrices = new LinkedHashMap<>();

  public PriceBook(Collection<Product> products, Map<String, Map<Currency, Money>> listPrices) {
    for (Product product : products) {
      this.products.put(product.id(), product);
    }
    listPrices.forEach((productId, prices) -> this.listPrices.put(productId, Map.copyOf(prices)));
  }

  public List<Product> products() {
    return List.copyOf(products.values());
  }

  public Optional<Product> product(String productId) {
    return Optional.ofNullable(products.get(productId));
  }

  /** Returns the unit list price in the given currency, if the price book has one. */
  public Optional<Money> listPrice(String productId, Currency currency) {
    return Optional.ofNullable(listPrices.getOrDefault(productId, Map.of()).get(currency));
  }
}
