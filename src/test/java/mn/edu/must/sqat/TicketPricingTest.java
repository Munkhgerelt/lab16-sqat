package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TicketPricingTest {
    private final TicketPricing tp = new TicketPricing();

    @Test
    @DisplayName("base price boundary values")
    void basePriceBoundaries() {
        int[] ages = {0, 5, 6, 17, 18, 64, 65, 120};
        int[] prices = {0, 0, 5000, 5000, 10000, 10000, 4000, 4000};
        for (int i = 0; i < ages.length; i++) {
            assertEquals(prices[i], tp.basePrice(ages[i]));
        }
    }

    @Test
    void negativeAgeThrows() {
        assertThrows(IllegalArgumentException.class, () -> tp.basePrice(-1));
    }

    @Test
    void ageAboveMaximumThrows() {
        assertThrows(IllegalArgumentException.class, () -> tp.basePrice(121));
    }

    @Test
    void weekendSurchargeIsTwentyPercent() {
        assertEquals(12000, tp.finalPrice(30, true, 1));
    }

    @Test
    void groupDiscountStartsAtTen() {
        assertEquals(10000, tp.finalPrice(30, false, 9));
        assertEquals(8500, tp.finalPrice(30, false, 10));
    }

    @Test
    void groupDiscountFollowsWeekendSurcharge() {
        assertEquals(10200, tp.finalPrice(30, true, 10));
    }

    @Test
    void groupSizeMustBePositive() {
        assertThrows(IllegalArgumentException.class,
                () -> tp.finalPrice(30, false, 0));
    }
}
