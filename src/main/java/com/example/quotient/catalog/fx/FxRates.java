package com.example.quotient.catalog.fx;

import com.example.quotient.common.money.Money;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.Map;
import java.util.Objects;

/**
 * Exchange rates from a single base currency (USD) to other currencies.
 *
 * <p>Only conversions from the base currency are supported.
 */
public final class FxRates {

  private final Currency base;
  private final Map<Currency, BigDecimal> ratesFromBase;

  public FxRates(Currency base, Map<Currency, BigDecimal> ratesFromBase) {
    this.base = Objects.requireNonNull(base, "base");
    this.ratesFromBase = Map.copyOf(ratesFromBase);
  }

  public Currency base() {
    return base;
  }

  /** Returns how many units of {@code target} one unit of the base currency buys. */
  public BigDecimal rateFromBase(Currency target) {
    if (target.equals(base)) {
      return BigDecimal.ONE;
    }
    BigDecimal rate = ratesFromBase.get(target);
    if (rate == null) {
      throw new IllegalArgumentException("No exchange rate from " + base + " to " + target);
    }
    return rate;
  }

  /** Converts an amount in the base currency to {@code target}. The result is not rounded. */
  public Money convertFromBase(Money amount, Currency target) {
    if (!amount.currency().equals(base)) {
      throw new IllegalArgumentException(
          "Can only convert from " + base + ", got " + amount.currency());
    }
    return Money.of(amount.amount().multiply(rateFromBase(target)), target);
  }
}
