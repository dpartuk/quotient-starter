package com.example.quotient.pricing;

import com.example.quotient.common.money.Money;
import java.util.List;

/**
 * The result of pricing a quote. Extend this as needed.
 *
 * @param status whether the quote can go out as priced
 * @param lines the priced lines, in the same order as the quote's lines
 * @param promoDiscount the amount taken off the total by a promo code (zero if none)
 * @param total the amount the customer pays
 */
public record PricedQuote(
    QuoteStatus status, List<PricedLine> lines, Money promoDiscount, Money total) {

  public PricedQuote {
    lines = List.copyOf(lines);
  }

  /**
   * One priced line. Extend this as needed.
   *
   * @param productId the product's id
   * @param quantity how many units
   * @param net the line's price after line-level discounts
   */
  public record PricedLine(String productId, int quantity, Money net) {}

  /** Whether a priced quote can be sent as is. */
  public enum QuoteStatus {
    PRICED,
    REQUIRES_APPROVAL
  }
}
