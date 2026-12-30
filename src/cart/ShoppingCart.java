package cart;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
  private List<CartItem> cartItems = new ArrayList<>();
  public ShoppingCart(){

  }

  public void addItem(Product product, int quantity){
    int searchIndex = productFound(product);
    if (searchIndex != -1){
      this.cartItems.get(searchIndex).updateQuantity(quantity);
    }else {
      CartItem cartItem = new CartItem(product, quantity);
      this.cartItems.add(cartItem);
    }
  }

  public int productFound(Product product){
    for (int i = 0; i < this.cartItems.size(); i++) {
      if (product.getId() == cartItems.get(i).getProduct().getId()){
        return i;
      }
    }
    return -1;
  }

  public long getTotalPrice(){
    long totalPrice = 0;
    for (int i = 0; i < this.cartItems.size(); i++) {
      totalPrice += this.cartItems.get(i).getSubTotal();
    }

    return totalPrice;
  }

  public void removeItem(int i){
    if (i < 0 || i > this.cartItems.size()) throw new IllegalArgumentException("Index not found");
    this.cartItems.remove(i-1);
  }

}
