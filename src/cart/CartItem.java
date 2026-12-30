package cart;

public class CartItem {
  private Product product;
  private int quantity;

  public CartItem(Product product, int quantity){
    if (product == null) throw new IllegalArgumentException("Product cannot be null");
    if (quantity < 0) throw new IllegalArgumentException("Quantity cannot negative");
    this.product = product;
    this.quantity = quantity;
  }

  public long getSubTotal(){
    return this.product.getPrice() * this.quantity;
  }

  public Product getProduct() {
    return product;
  }

  public int getQuantity() {
    return quantity;
  }

  public void updateQuantity(int quantity){
    if (quantity < 0) throw new IllegalArgumentException("Quantity cannot negative");
    this.quantity += quantity;
  }
}
