package atomicswap;

public class AVLTree {

    class Node {
        int key;
        Order order;
        int height;
        Node left, right;

        Node(Order order) {
            this.key = order.getId();
            this.order = order;
            this.height = 1;
        }
    }

    private Node root;

    private int height(Node n) {
        return n == null ? 0 : n.height;
    }

    private int balance(Node n) {
        return n == null ? 0 :
            height(n.left) - height(n.right);
    }

    private Node rightRotate(Node y) {
        Node x = y.left;
        Node t = x.right;

        x.right = y;
        y.left = t;

        y.height = Math.max(height(y.left),
                height(y.right)) + 1;
        x.height = Math.max(height(x.left),
                height(x.right)) + 1;

        return x;
    }

    private Node leftRotate(Node x) {
        Node y = x.right;
        Node t = y.left;

        y.left = x;
        x.right = t;

        x.height = Math.max(height(x.left),
                height(x.right)) + 1;
        y.height = Math.max(height(y.left),
                height(y.right)) + 1;

        return y;
    }

    public void insert(Order order) {
        root = insertNode(root, order);
    }

    private Node insertNode(Node node, Order order) {
        if (node == null) return new Node(order);

        if (order.getId() < node.key)
            node.left = insertNode(node.left, order);
        else if (order.getId() > node.key)
            node.right = insertNode(node.right, order);
        else
            return node;

        node.height = 1 + Math.max(
                height(node.left), height(node.right));

        int b = balance(node);

        if (b > 1 && order.getId() < node.left.key)
            return rightRotate(node);

        if (b < -1 && order.getId() > node.right.key)
            return leftRotate(node);

        if (b > 1 && order.getId() > node.left.key) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        if (b < -1 && order.getId() < node.right.key) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    public Order search(int id) {
        Node current = root;

        while (current != null) {
            if (id == current.key)
                return current.order;

            if (id < current.key)
                current = current.left;
            else
                current = current.right;
        }

        return null;
    }
    public void delete(int id) {
    root = deleteNode(root, id);
}

private Node minValueNode(Node node) {
    Node current = node;

    while (current.left != null) {
        current = current.left;
    }

    return current;
}

private Node deleteNode(Node node, int id) {
    if (node == null) {
        return null;
    }

    if (id < node.key) {
        node.left = deleteNode(node.left, id);
    } else if (id > node.key) {
        node.right = deleteNode(node.right, id);
    } else {
        if (node.left == null) {
            return node.right;
        } else if (node.right == null) {
            return node.left;
        }

        Node successor = minValueNode(node.right);
        node.key = successor.key;
        node.order = successor.order;
        node.right = deleteNode(node.right, successor.key);
    }

    node.height = 1 + Math.max(
        height(node.left), height(node.right)
    );

    int b = balance(node);

    if (b > 1 && balance(node.left) >= 0) {
        return rightRotate(node);
    }

    if (b > 1 && balance(node.left) < 0) {
        node.left = leftRotate(node.left);
        return rightRotate(node);
    }

    if (b < -1 && balance(node.right) <= 0) {
        return leftRotate(node);
    }

    if (b < -1 && balance(node.right) > 0) {
        node.right = rightRotate(node.right);
        return leftRotate(node);
    }

    return node;
}
}
