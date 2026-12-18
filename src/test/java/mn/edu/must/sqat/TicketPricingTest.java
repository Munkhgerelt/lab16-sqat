package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class TicketPricingTest {
    private final TicketPricing tp = new TicketPricing();

    // Starter regression tests remain unchanged.
    @Test
    @DisplayName("basePrice: toddlers are free")
    void toddlerFree() {
        assertEquals(0, tp.basePrice(3));
    }

    @Test
    @DisplayName("basePrice: child")
    void childPrice() {
        assertEquals(5000, tp.basePrice(12));
    }

    @Test
    @DisplayName("basePrice: adult")
    void adultPrice() {
        assertEquals(10000, tp.basePrice(30));
    }

    @Test
    @DisplayName("basePrice: senior")
    void seniorPrice() {
        assertEquals(4000, tp.basePrice(70));
    }

    @Test
    @DisplayName("basePrice: negative age throws")
    void negativeAgeThrows() {
        assertThrows(IllegalArgumentException.class, () -> tp.basePrice(-1));
    }

    @Test
    @DisplayName("finalPrice: zero group throws")
    void zeroGroupThrows() {
        assertThrows(IllegalArgumentException.class, () -> tp.finalPrice(30, false, 0));
    }

    @Test
    @DisplayName("finalPrice: negative group throws")
    void negativeGroupThrows() {
        assertThrows(IllegalArgumentException.class, () -> tp.finalPrice(30, false, -1));
    }

    @Test
    @DisplayName("finalPrice: weekend is more than weekday")
    void weekendCostsMore() {
        assertTrue(tp.finalPrice(30, true, 1) > tp.finalPrice(30, false, 1));
    }

    @Test
    @DisplayName("finalPrice: ten-person discount")
    void groupDiscountWeekday() {
        assertEquals(8500, tp.finalPrice(30, false, 10));
    }

    @ParameterizedTest
    @CsvSource({"0, 0", "1, 0", "4, 0", "5, 0", "6, 5000", "16, 5000", "17, 5000",
            "18, 10000", "63, 10000", "64, 10000", "65, 4000", "119, 4000", "120, 4000"})
    @DisplayName("basePrice: specification boundary values")
    void basePriceBoundaries(int age, int expected) {
        assertEquals(expected, tp.basePrice(age));
    }

    @Test
    @DisplayName("basePrice: upper invalid age throws")
    void ageAboveMaximumThrows() {
        assertThrows(IllegalArgumentException.class, () -> tp.basePrice(121));
    }

    @Test
    @DisplayName("finalPrice: weekend surcharge is exactly twenty percent")
    void weekendSurchargeIsTwentyPercent() {
        assertEquals(12000, tp.finalPrice(30, true, 1));
    }

    @ParameterizedTest
    @CsvSource({"1, 10000", "2, 10000", "9, 10000", "10, 8500", "11, 8500"})
    @DisplayName("finalPrice: group size boundary values")
    void groupSizeBoundaries(int groupSize, int expected) {
        assertEquals(expected, tp.finalPrice(30, false, groupSize));
    }

    @Test
    @DisplayName("finalPrice: discount follows weekend surcharge")
    void groupDiscountFollowsWeekendSurcharge() {
        assertEquals(10200, tp.finalPrice(30, true, 10));
        assertEquals(4080, tp.finalPrice(70, true, 10));
    }
}
