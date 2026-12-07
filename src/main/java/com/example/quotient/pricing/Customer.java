package com.example.quotient.pricing;

import java.util.Currency;
import java.util.Objects;

/**
 * The customer a quote is for.
 *
 * @param segment the customer's size segment
 * @param region sales region, for example {@code NA} or {@code EMEA}
 * @param currency the currency the quote is priced in
 */
public record Customer(Segment segment, String region, Currency currency) {

  public Customer {
    Objects.requireNonNull(segment, "segment");
    Objects.requireNonNull(currency, "currency");
  }

  /** Customer size segments. */
  public enum Segment {
    SMB,
    MID_MARKET,
    ENTERPRISE
  }
}
