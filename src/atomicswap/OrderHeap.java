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
    
    public Order extractRoot() {
    if (heap.isEmpty()) {
        return null;
    }

    Order root = heap.get(0);
    Order last = heap.remove(heap.size() - 1);

    if (!heap.isEmpty()) {
        heap.set(0, last);
        heapifyDown(0);
    }

    return root;
}

private void heapifyDown(int index) {
    int size = heap.size();

    while (true) {
        int left = 2 * index + 1;
        int right = 2 * index + 2;
        int priorityIndex = index;

        if (left < size &&
                hasPriority(heap.get(left), heap.get(priorityIndex))) {
            priorityIndex = left;
        }

        if (right < size &&
                hasPriority(heap.get(right), heap.get(priorityIndex))) {
            priorityIndex = right;
        }

        if (priorityIndex == index) {
            break;
        }

        Order temp = heap.get(index);
        heap.set(index, heap.get(priorityIndex));
        heap.set(priorityIndex, temp);

        index = priorityIndex;
    }
}
public boolean removeById(int id) {
    int index = -1;

    for (int i = 0; i < heap.size(); i++) {
        if (heap.get(i).getId() == id) {
            index = i;
            break;
        }
    }

    if (index == -1) {
        return false;
    }

    heap.remove(index);

    ArrayList<Order> remaining = new ArrayList<>(heap);
    heap.clear();

    for (Order order : remaining) {
        insert(order);
    }

    return true;
}
}