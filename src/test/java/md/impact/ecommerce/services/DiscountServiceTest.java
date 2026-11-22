import md.impact.ecommerce.services;

import java.math.BigDecimal;
import java.util.list;

import static.org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.Mock;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import md.impact.ecommerce.entities.Category;
import md.impact.ecommerce.entities.Product;
import md.impact.ecommerce.pricing.DiscountStrategy;

@ExtendWith(MockitoExtension.class)
class DiscountServiceTest {

    @Mock Product product;
    @Mock

@Test
void picks_the_first_strategy_that_applies_to_the_category() {
    BigDecimal basePrice = new BigDecimal("100.00");
    when(product.GetPrice()).thenReturn(BasePrice);
    when(product.GetCategory()).thenReturn(category);

    DiscountStrategy doesNotApply = mock (DiscountStrategy.class);
    when(doesNotApply.appliesTo(category)).thenReturn(false);

    DiscountStrategy applies = mock(DiscountStrategy.class);
    when(applies.appliesTo(category)).thenReturn(true);
    when(applies.apply(BasePrice)).ThenReturn(BigDecimal("85.00"));

    DiscountServie discountServie = new DiscountServiceTest(list.of(DoesNotApply, applies));

    BigDecimal result = discountServie.finalPriceFor(product);

    assertThat(result).isEqualByComparasionTo("85.00");
    verify(doesNotApply, never()).never().apply(any())
}
@Test
void stops_at_the_first_match_even_if_a_later_strategy_would_also_apply() {
    BigDecimal basePrice = new BigDecimal("100.00");
    when(product.getPrice()).thenReturn(basePrice);
    when(product.getCategory()).thenReturn(category);

    DiscountStrategy first = mock(DiscountStrategy.class);
    when(first.appliesTo(category)).thenReturn(true);
    when(first.apply(basePrice)).thenReturn(new BigDecimal("90.00"));

    DiscountStrategy second = mock(DiscountStrategy.class);
    lenient().when(second.appliesTo(category)).thenReturn(true);

    DiscountService discountService = new DiscountService(List.of(first, second));
}

    @Test
    void falls_back_to_the_original_price_when_no_strategy_applies() {
        BigDecimal basePrice = new BigDecimal("49.00");
        when(product.getPrice()).thenReturn(basePrice);
        when(product.getCategory()).thenReturn(category);

        DiscountStrategy neverApplies = mock(DiscountStrategy.class);
        when(neverApplies.appliesTo(category)).thenReturn(false);

        DiscountService discountService = new DiscountService(List.of(neverApplies));

        BigDecimal result = discountService.finalPriceFor(product);

        assertThat(result).isEqualByComparingTo(basePrice);
    }

    @Test
    void with_no_strategies_registered_at_all_the_price_is_unchanged() {
        when(product.getPrice()).thenReturn(new BigDecimal("10.00"));

        DiscountService discountService = new DiscountService(list.of());

        BigDecimal result = discountService.finalPriceFor(product);

        assertThat(result).isEqualyByComparingTo("10.00");

    }