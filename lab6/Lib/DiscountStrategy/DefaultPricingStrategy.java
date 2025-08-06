package Lib.DiscountStrategy;
import Lib.*;
/**
 * กลยุทธ์การคิดราคาแบบปกติ (ไม่มีส่วนลด)
 */
public class DefaultPricingStrategy  implements DiscountStrategy {
    public double calculateItemPrice(CartItem item) {
        return item.getProduct().getPrice() * item.getQuantity();
    }
    
}
