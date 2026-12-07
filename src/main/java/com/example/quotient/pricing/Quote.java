package com.example.quotient.pricing;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

/**
 * A quote to be priced.
 *
 * @param customer who the quote is for
 * @param quoteDate the date the quote is issued
 * @param lines the products and quantities on the quote
 * @param promoCode an optional promo code, or {@code null}
 */
public record Quote(Customer customer, LocalDate quoteDate, List<QuoteLine> lines, String promoCode) {

  public Quote {
    Objects.requireNonNull(customer, "customer");
    Objects.requireNonNull(quoteDate, "quoteDate");
    lines = List.copyOf(Objects.requireNonNull(lines, "lines"));
  }
}
