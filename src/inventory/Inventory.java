package inventory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Inventory {
  public final Map<Integer, Integer> stock;

  public Inventory(Map<Integer, Integer> initialStock)
  {
    this.stock = new HashMap<>(initialStock != null ? initialStock : Map.of());
  }

  public boolean processOrder(List<OrderLine> items){
    if (items == null || items.isEmpty()){
      return false;
    }

    Map<Integer, Integer> aggregatedOrders = new HashMap<>();
    for (OrderLine item: items){
      if (item == null || item.getQty() <= 0){
        return false;
      }

      int productId = item.getId();
      if(!stock.containsKey(productId)){
        return false;
      }
      aggregatedOrders.merge(productId, item.getQty(), Integer::sum);
    }

    for (Map.Entry<Integer, Integer> entry : aggregatedOrders.entrySet()){
      int productId = entry.getKey();
      int requiredQty = entry.getValue();
      if (stock.get(productId) < requiredQty){
        return false;
      }
    }

    for (Map.Entry<Integer, Integer> entry : aggregatedOrders.entrySet()){
      int productId = entry.getKey();
      int requiredQty = entry.getValue();
      stock.put(productId, stock.get(productId) - requiredQty);
    }

    return true;
  }

  public int getStock(int productId){
    return stock.getOrDefault(productId, 0);
  }
}
