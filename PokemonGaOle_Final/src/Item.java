public abstract class Item {
   private int quantity;
   private String description;
   public Item(int quantity, String description) {
       this.quantity = quantity;
       this.description = description;
   }
   public abstract void use(Pokemon target);
   public int getQuantity() {
       return quantity;
   }
   public void setQuantity(int quantity) {
       this.quantity = quantity;
   }
   public String getDescription() {
       return description;
   }
   public void setDescription(String description) {
       this.description = description;
   }
   public void decreaseQuantity() {
       if (quantity > 0) {
           quantity--;
       } else {
           System.out.println("Item out of stock!");
       }
   }
   public String toString() {
       return description + " (Quantity: " + quantity + ")";
   }
}
