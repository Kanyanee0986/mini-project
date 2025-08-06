package Lib.DiscountStrategy;
import Lib.CartItem;
/**
 * Interface สำหรับกลยุทธ์การคำนวณราคาสินค้า
 */

public interface DiscountStrategy {
    /**
     * คำนวณราตาสุทธิสำหรับสินค้า 1 รายการ
     * @param item รายการสินค้าในตระกร้า
     * @return ราคาสุทธิหลังใช้โปรโมชั่น
     */
    double calculateItemPrice(CartItem item);
    
}
