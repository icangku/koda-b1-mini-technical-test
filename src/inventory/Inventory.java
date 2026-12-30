package inventory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Inventory {
  public Map<Integer, Integer> initialStock;

  public Inventory(Map<Integer, Integer> initialize){
    this.initialStock = initialize;
  }

  public void processOrder(List<OrderLine> orderLines){
    Map<Integer, Integer> newHashMap = new HashMap<Integer, Integer>();
    for (int i = 0; i < initialStock.size(); i++) {
//      System.out.println(i);
//      System.out.println(initialStock.size());
//      System.out.println(initialStock.get(i));
//      newHashMap.putIfAbsent(3, initialStock.get(i).intValue());
      if (i < orderLines.size()){
        OrderLine orderLine = orderLines.get(i);
        if (initialStock.containsKey(orderLine.getId())) {
          if ((orderLines.get(i).getQty() < initialStock.get(orderLine.getId()).intValue() )){
            int stockInventory = this.initialStock.get(orderLine.getId()).intValue();
            newHashMap.putIfAbsent(orderLine.getId(), stockInventory - orderLine.getQty());
          }
        }
      }
    }

    this.initialStock = newHashMap;
    System.out.println(String.valueOf(initialStock.values()));
  }
}
