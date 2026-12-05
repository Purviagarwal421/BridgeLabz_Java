/*
 * Question: Return a coupon only when the purchase meets the minimum amount.
 * Input: SAVE10, purchase 600, minimum 500
 * Output: SAVE10
 */
package Optionals;

import java.util.*;

public class FindEligibleCoupon {
    public static void main(String[] args) {
        int purchase = 600;
        Optional<String> coupon = Optional.of("SAVE10");
        // Filter out coupons for purchases below the minimum.
        System.out.println(coupon.filter(code -> purchase >= 500).orElse("No coupon"));
    }
}
