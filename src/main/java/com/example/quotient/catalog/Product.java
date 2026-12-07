package com.example.quotient.catalog;

import java.util.Objects;

/**
 * A product that can be sold on a quote.
 *
 * @param id stable product id, for example {@code PLATFORM}
 * @param name display name
 */
public record Product(String id, String name) {

  public Product {
    Objects.requireNonNull(id, "id");
    Objects.requireNonNull(name, "name");
  }
}
