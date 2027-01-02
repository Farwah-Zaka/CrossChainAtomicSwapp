package atomicswap;

import java.util.ArrayList;

public class OrderBook {

    private ArrayList<Order> order = new ArrayList<>();
    
    private OrderHeap buyHeap = new OrderHeap(true);
    private OrderHeap sellHeap = new OrderHeap(false);
    
    private AVLTree avlTree=new AVLTree();
    private SkipList skipList=new SkipList();

    public void addOrder(Order order) {
    this.order.add(order);
    avlTree.insert(order);
    skipList.insert(order);

    if (order.getType().equalsIgnoreCase("Buy")) {
        buyHeap.insert(order);
    } else {
        sellHeap.insert(order);
    }
}
    

    public ArrayList<Order> getOrders() {
        return order;
    }

    public int getTotalOrders() {
        return order.size();
    }

    public int getBuyOrders() {
        int count = 0;

        for (Order order : order) {
            if (order.getType().equalsIgnoreCase("Buy")) {
                count++;
            }
        }

        return count;
    }

    public int getSellOrders() {
        int count = 0;

        for (Order order : order) {
            if (order.getType().equalsIgnoreCase("Sell")) {
                count++;
            }
        }

        return count;
    }
    
    public String matchOrders() {
    for (int i = 0; i < order.size(); i++) {

        Order buy = order.get(i);

        if (!buy.getType().equalsIgnoreCase("Buy")) {
            continue;
        }

        for (int j = 0; j < order.size(); j++) {

            Order sell = order.get(j);

            if (sell.getType().equalsIgnoreCase("Sell")
                && buy.getId() != sell.getId()
                && buy.getAsset().equalsIgnoreCase(sell.getAsset())
                && buy.getNetwork().equalsIgnoreCase(sell.getNetwork())
                && buy.getPrice() >= sell.getPrice()) {

                int buyId = buy.getId();
                int sellId = sell.getId();

                removeOrder(buyId);
                removeOrder(sellId);

                return "Orders Matched Successfully!";
            }
        }
    }

    return "No Matching Orders Found!";
}

    public Order searchAVL(int id) {
    return avlTree.search(id);
}

public Order searchSkipList(int id) {
    return skipList.search(id);
}

public boolean removeOrder(int id) {
    Order target = null;

    for (Order o : order) {
        if (o.getId() == id) {
            target = o;
            break;
        }
    }

    if (target == null) {
        return false;
    }

    order.remove(target);
    avlTree.delete(id);
    skipList.delete(id);

    if (target.getType().equalsIgnoreCase("Buy")) {
        buyHeap.removeById(id);
    } else {
        sellHeap.removeById(id);
    }

    return true;
}
}