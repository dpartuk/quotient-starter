package com.example.quotient.common.money;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class MoneyTest {

  @Test
  void equalityIgnoresTrailingZeros() {
    assertThat(Money.of("10.0", "USD")).isEqualTo(Money.of("10.00", "USD"));
    assertThat(Money.of("10.0", "USD")).hasSameHashCodeAs(Money.of("10.00", "USD"));
  }

  @Test
  void keepsFullPrecisionUntilRounded() {
    Money price = Money.of("49.99", "USD").times(new BigDecimal("0.95"));

    assertThat(price.amount()).isEqualByComparingTo("47.4905");
    assertThat(price.round()).isEqualTo(Money.of("47.49", "USD"));
  }

  @Test
  void refusesToMixCurrencies() {
    assertThatThrownBy(() -> Money.of("1", "USD").plus(Money.of("1", "EUR")))
        .isInstanceOf(IllegalArgumentException.class);
  }
}
