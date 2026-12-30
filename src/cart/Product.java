package cart;

public class Product {
  private int id;
  private String name;
  private long price;

  public Product(int id, String name, long price){
    if (price < 0 ) throw new IllegalArgumentException("Price cannot negative");
    this.id = id;
    this.name = name;
    this.price = price;
  }

  public int getId() {
    return id;
  }

  public long getPrice() {
    return price;
  }

  public String getName() {
    return name;
  }
}
