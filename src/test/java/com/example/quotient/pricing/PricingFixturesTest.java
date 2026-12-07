package com.example.quotient.pricing;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.quotient.common.money.Money;
import com.example.quotient.pricing.PricedQuote.QuoteStatus;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Currency;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;

/** Prices every sample quote in {@code src/test/resources/quotes} and checks the results. */
@Disabled("Enable once a PricingEngine implementation exists")
@SpringBootTest
class PricingFixturesTest {

  @Autowired private PricingEngine pricingEngine;

  private final ObjectMapper objectMapper = new ObjectMapper();

  static Stream<String> fixtures() {
    return Stream.of(
        "quote-01.json", "quote-02.json", "quote-03.json", "quote-04.json", "quote-05.json");
  }

  @ParameterizedTest
  @MethodSource("fixtures")
  void pricesSampleQuote(String fileName) throws IOException {
    JsonNode fixture = read(fileName);
    Quote quote = toQuote(fixture.get("quote"));
    Currency currency = quote.customer().currency();
    JsonNode expected = fixture.get("expected");

    PricedQuote priced = pricingEngine.price(quote);

    assertThat(priced.status()).isEqualTo(QuoteStatus.valueOf(expected.get("status").asText()));
    List<PricedQuote.PricedLine> lines = priced.lines();
    JsonNode expectedLines = expected.get("lines");
    assertThat(lines).hasSize(expectedLines.size());
    for (int i = 0; i < lines.size(); i++) {
      JsonNode expectedLine = expectedLines.get(i);
      assertThat(lines.get(i).productId()).isEqualTo(expectedLine.get("productId").asText());
      assertThat(lines.get(i).net())
          .isEqualTo(Money.of(expectedLine.get("net").asText(), currency));
    }
    assertThat(priced.promoDiscount())
        .isEqualTo(Money.of(expected.get("promoDiscount").asText(), currency));
    assertThat(priced.total()).isEqualTo(Money.of(expected.get("total").asText(), currency));
  }

  private JsonNode read(String fileName) throws IOException {
    try (InputStream in = new ClassPathResource("quotes/" + fileName).getInputStream()) {
      return objectMapper.readTree(in);
    }
  }

  private static Quote toQuote(JsonNode node) {
    JsonNode customer = node.get("customer");
    List<QuoteLine> lines = new ArrayList<>();
    for (JsonNode line : node.get("lines")) {
      lines.add(new QuoteLine(line.get("productId").asText(), line.get("quantity").asInt()));
    }
    JsonNode promo = node.get("promoCode");
    return new Quote(
        new Customer(
            Customer.Segment.valueOf(customer.get("segment").asText()),
            customer.get("region").asText(),
            Currency.getInstance(customer.get("currency").asText())),
        LocalDate.parse(node.get("quoteDate").asText()),
        lines,
        promo == null || promo.isNull() ? null : promo.asText());
  }
}
