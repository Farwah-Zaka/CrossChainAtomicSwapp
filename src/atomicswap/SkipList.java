package atomicswap;

import java.util.Random;

public class SkipList {

    private static final int MAX_LEVEL = 5;
    private Node head = new Node(MAX_LEVEL, null);
    private int level = 0;
    private Random random = new Random();

    class Node {
        Order order;
        Node[] next;

        Node(int size, Order order) {
            this.order = order;
            next = new Node[size + 1];
        }
    }

    private int randomLevel() {
        int newLevel = 0;

        while (random.nextBoolean() && newLevel < MAX_LEVEL) {
            newLevel++;
        }

        return newLevel;
    }

    public void insert(Order order) {
        Node[] update = new Node[MAX_LEVEL + 1];
        Node current = head;

        for (int i = level; i >= 0; i--) {
            while (current.next[i] != null &&
                   current.next[i].order.getId() < order.getId()) {
                current = current.next[i];
            }
            update[i] = current;
        }

        current = current.next[0];

        if (current != null &&
            current.order.getId() == order.getId()) {
            return;
        }

        int newLevel = randomLevel();

        if (newLevel > level) {
            for (int i = level + 1; i <= newLevel; i++) {
                update[i] = head;
            }
            level = newLevel;
        }

        Node newNode = new Node(newLevel, order);

        for (int i = 0; i <= newLevel; i++) {
            newNode.next[i] = update[i].next[i];
            update[i].next[i] = newNode;
        }
    }

    public Order search(int id) {
        Node current = head;

        for (int i = level; i >= 0; i--) {
            while (current.next[i] != null &&
                   current.next[i].order.getId() < id) {
                current = current.next[i];
            }
        }

        current = current.next[0];

        if (current != null &&
            current.order.getId() == id) {
            return current.order;
        }

        return null;
    }
    public void delete(int id) {
    Node[] update = new Node[MAX_LEVEL + 1];
    Node current = head;

    for (int i = level; i >= 0; i--) {
        while (current.next[i] != null &&
               current.next[i].order.getId() < id) {
            current = current.next[i];
        }
        update[i] = current;
    }

    current = current.next[0];

    if (current != null && current.order.getId() == id) {
        for (int i = 0; i <= level; i++) {
            if (update[i].next[i] != current) {
                break;
            }
            update[i].next[i] = current.next[i];
        }

        while (level > 0 && head.next[level] == null) {
            level--;
        }
    }
}
    
    
}
