package inventory;

public class OrderLine {
  private int id;
  private int qty;

  public OrderLine(int id, int qty){
    if (qty < 0) throw new IllegalArgumentException("Qty cannot negative");
    if (id  < 0) throw new IllegalArgumentException("ID cannot negative");
    this.id = id;
    this.qty = qty;
  }

  public int getId() {
    return id;
  }

  public int getQty() {
    return qty;
  }
}
