package Lib;
/**
 * ADT ที่ไม่เปลี่ยนรูป (Immutable) สำหรับเก็บข้อมูลสินค้า
 * คลาสนี้เป็น fina เพื่อป้องกันการสืบทอดและรับประกัน Immytability
 */
public  final class Product {
    private final String productId;
    private final String productName;
    private final double price;


    //Rep Invariant (RI):
    // - productId and productName are not null or blank.
    // - price >= 0.
    //
    // Abstraction Function (AF):
    // - AF(productId,productName,price) = A product with the given ID, name, and price.

    /**
     * ตรวจสอบว่า Rep Invariant จริงหรือไม่
     */
    private void checkRep() {
        if (productId == null || productId.isEmpty()) {
            throw new IllegalStateException("RI violated: productId cannot be empty."); 
        }
        if (productName == null || productName.isEmpty()) {
            throw new IllegalStateException("RI violated: productName cannot be empty."); 
        }
        if (price < 0) {
            throw new IllegalStateException("RI violated: price cannot be negative."); 
        }
    }
    /**
     * สร้างอ๊อบเจกต์ Product
     * @param productId รหัสสินค้า  ห้ามเป็นค่าว่าง
     * @param productName ชื่อสินค้า ห้ามเป็นสินค้า
     * @param price ราคา ต้องไม่ติดลบ
     */

    public Product(String productId, String productName, double price){
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        checkRep(); //ตรวจสอบความถูกต้องทุกครั้งที่สร้าง
    }

    public String getProductId() { return productId; }

    public String getProductName() { return productName; }

     public double getPrice() { return price; }

    /**
     * เปรียบเทียบ Product สองชิ้นโดยใช้ productId
     * @param obj อ๊อบเจกต์ที่ต้องการเปรียบเทียบ
     * @return ture หาก productId เหมือนกัน
     */
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Product)) return false;
        Product other = (Product) obj;
        return productId.equals(other.productId);
    }
}
