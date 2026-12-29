package atomicswap;

import java.util.ArrayList;

public class OrderHeap {

    private ArrayList<Order> heap = new ArrayList<>();
    private boolean isMaxHeap;

    public OrderHeap(boolean isMaxHeap) {
        this.isMaxHeap = isMaxHeap;
    }

    private boolean hasPriority(Order a, Order b) {
        if (isMaxHeap) {
            return a.getPrice() > b.getPrice();
        }
        return a.getPrice() < b.getPrice();
    }

    public void insert(Order order) {
        heap.add(order);
        int index = heap.size() - 1;

        while (index > 0) {
            int parent = (index - 1) / 2;

            if (hasPriority(heap.get(index), heap.get(parent))) {
                Order temp = heap.get(index);
                heap.set(index, heap.get(parent));
                heap.set(parent, temp);
                index = parent;
            } else {
                break;
            }
        }
    }

    public Order peek() {
        if (heap.isEmpty()) return null;
        return heap.get(0);
    }

    public int size() {
        return heap.size();
    }
}