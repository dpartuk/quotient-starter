package com.example.quotient.pricing;

import java.util.Objects;

/**
 * One line of a quote.
 *
 * @param productId the product's id in the price book
 * @param quantity how many units, at least 1
 */
public record QuoteLine(String productId, int quantity) {

  public QuoteLine {
    Objects.requireNonNull(productId, "productId");
    if (quantity < 1) {
      throw new IllegalArgumentException("quantity must be at least 1: " + quantity);
    }
  }
}
