package mn.edu.must.sqat;

/**
 * Cinema ticket pricing for a single customer.
 *
 * <p>{@code basePrice(age)} determines the price in tögrög:
 * <ul>
 *   <li>Ages outside 0–120 throw {@link IllegalArgumentException}.</li>
 *   <li>Ages 0–5 are free.</li>
 *   <li>Ages 6–17 cost 5000.</li>
 *   <li>Ages 18–64 cost 10000.</li>
 *   <li>Ages 65–120 cost 4000.</li>
 * </ul>
 *
 * <p>{@code finalPrice(age, weekend, groupSize)} requires a group size of at least
 * one and otherwise throws {@link IllegalArgumentException}. It starts from
 * {@code basePrice(age)}, adds a 20% surcharge on weekends, then applies a 15%
 * discount to that price for groups of at least 10. All calculations use {@code int}.
 */
public final class TicketPricing {
    /**
     * Calculates the base ticket price from the age bands above.
     *
     * @param age the customer's age in years
     * @return the base ticket price in tögrög
     * @throws IllegalArgumentException if the age is outside 0–120
     */
    public int basePrice(int age) {
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException("age must be 0-120");
        }
        if (age <= 5) {
            return 0;
        }
        if (age <= 17) {
            return 5000;
        }
        if (age <= 64) {
            return 10000;
        }
        return 4000;
    }

    /**
     * Calculates the price after the weekend surcharge and group discount.
     *
     * @param age the customer's age in years
     * @param weekend whether the visit is on a weekend
     * @param groupSize the number of customers in the group
     * @return the final price per customer in tögrög
     * @throws IllegalArgumentException if the age is outside 0–120 or the group size is below one
     */
    public int finalPrice(int age, boolean weekend, int groupSize) {
        if (groupSize < 1) {
            throw new IllegalArgumentException("groupSize must be at least 1");
        }
        int price = basePrice(age);
        if (weekend) {
            price = price * 120 / 100;
        }
        if (groupSize >= 10) {
            price = price * 85 / 100;
        }
        return price;
    }
}
