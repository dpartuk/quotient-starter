package com.example.quotient;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.quotient.catalog.PriceBook;
import com.example.quotient.catalog.fx.FxRates;
import java.util.Currency;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class QuotientApplicationTests {

  @Autowired private PriceBook priceBook;
  @Autowired private FxRates fxRates;

  @Test
  void loadsTheCatalog() {
    assertThat(priceBook.products()).hasSize(5);
    assertThat(fxRates.base()).isEqualTo(Currency.getInstance("USD"));
  }
}
