package com.example.quotient.pricing;

/** Prices a quote. */
public interface PricingEngine {

  PricedQuote price(Quote quote);
}
