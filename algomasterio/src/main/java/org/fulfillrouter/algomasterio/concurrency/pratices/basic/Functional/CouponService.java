package org.fulfillrouter.algomasterio.concurrency.pratices.basic.Functional;

import java.util.function.Predicate;
import java.util.function.Consumer;

public class CouponService {

    public boolean useCoupon(
            double discount,
            Predicate<Double> validator,
            Consumer<Double> onSuccess) {

        // Ask the caller whether the discount is valid.
        if (!validator.test(discount)) {
            return false;
        }

        // Execute the action provided by the caller.
        onSuccess.accept(discount);

        return true;
    }

    public static void main(String[] args) {
        CouponService service = new CouponService();

        boolean result1 = service.useCoupon(
                20.0,

                // Validation rule: discount must be greater than 0.
                discount -> discount > 0,

                // Action: print the discount amount.
                discount -> System.out.println(
                        "Coupon applied: " + discount
                )
        );

        System.out.println("Result: " + result1);

        boolean result2 = service.useCoupon(
                40.0,

                // Validation rule: discount cannot exceed 50.
                discount -> discount <= 50,

                // Action: record coupon usage.
                discount -> System.out.println(
                        "Recording coupon usage: " + discount
                )
        );

        System.out.println("Result: " + result2);
    }
}