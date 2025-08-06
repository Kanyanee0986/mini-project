package Lib;

/**
 * ADT ที่เปลี่ยนแปลงได้ (Mutable) สำหรับเก็บข้อมูลสินค้า 1 รายการในตระกร้า
 */
public class CartItem {
    private final Product product;
    private int quantity;

    //Rep Invariant (RI):
    // - product is not null.
    // - quantity > 0.
    //
    //Abstrastion Function (AF):
    // - AF(product, quantity) = An item in a shopping cart for the given 'product'.
    //   with the specified 'quantity'.

    /**
     * ตรวจสอบว่า  Rep Invariant เป็นจริงหรือไม่
     */
    private void checkRep(){
        if (product == null) {
            throw new RuntimeException("RI violated: product cannot be product");          
        }
         if (quantity <= 0) {
            throw new RuntimeException("RI violated: quantity cannot be product");         
        }
    }

    /**
     * สร้างรายการสินค้าในตระกร้า 
     * @param product  อ๊อบเจกต์สินค้า 
     * @param quantity จำนวนสินค้า ต้องมากกว่า 0
     */
    
     public CartItem(Product product , int quantity) {
        this.product = product;
        this.quantity = quantity;
        checkRep();       
     }

     /**
      * @return เพิ่มจำนวนสินค้าในรายการนี้
      */
      public Product getProduct() {return product ;}

      public int getQuantity() {return quantity ;}

      /**
       * เพิ่มจำนวนสินค้าในรายการนี้
       * @param amount  จำนวนที่ต้องการเพิ่ม (ต้องเป็นค่าบวก)
       */

       public void increasesQuantity(int amount){
        if(amount > 0){
            this.quantity += amount ;
        }
        checkRep(); // ตรวจสอบหลังการเปลี่ยนแปลงสถานะ
       }

    
    
}
