package Lib.DiscountStrategy;

import Lib.CartItem;

public class BulkDiscountStrategy  implements DiscountStrategy{
    
    private final int minimumQuantity;
    private final double discountPercentage;

    public BulkDiscountStrategy(int minimumQuantity, double discountPercentage) {
        this.minimumQuantity = minimumQuantity;
        this.discountPercentage = discountPercentage;
    }

    @Override
    public double calculateItemPrice(CartItem item) {
        if (item.getQuantity() >= minimumQuantity) {
            double originalPrice = item.getProduct().getPrice() * item.getQuantity();
            return originalPrice * (1.0 - discountPercentage);
        } else {
            return item.getProduct().getPrice() * item.getQuantity();
        }
    }

}
