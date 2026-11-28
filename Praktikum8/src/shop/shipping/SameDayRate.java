package shop.shipping;

public class SameDayRate implements ShippingRate {

    @Override
    public long costFor(int grams) {
        if (grams <= 0) return 0;
        if (grams <= 3000) return 25000;

        int extraKg = (grams - 3000 + 999) / 1000;
        return 25000 + (extraKg * 10000L);
    }
}