package mn.edu.must.sqat;

/** Ticket pricing calculated from the documented lab specification. */
public final class TicketPricing {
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
