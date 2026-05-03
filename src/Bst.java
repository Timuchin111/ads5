import java.util.Iterator;
import java.util.Stack;

public class Bst<K extends Comparable<K>, V> implements Iterable<Bst<K, V>.Entry> {

    private class Node {
        private K key;
        private V val;
        private Node left;
        private Node right;

        public Node(K key, V val) {
            this.key = key;
            this.val = val;
        }
    }

    public class Entry {
        private K key;
        private V value;

        public Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }

        public K getKey() {
            return key;
        }

        public V getValue() {
            return value;
        }
    }

    private Node root;
    private int size;

    public int size() {
        return size;
    }

    public void put(K key, V val) {
        root = put(root, key, val);
    }

    private Node put(Node node, K key, V val) {
        if (node == null) {
            size++;
            return new Node(key, val);
        }

        int cmp = key.compareTo(node.key);

        if (cmp < 0) {
            node.left = put(node.left, key, val);
        } else if (cmp > 0) {
            node.right = put(node.right, key, val);
        } else {
            node.val = val;
        }

        return node;
    }

    public V get(K key) {
        Node current = root;

        while (current != null) {
            int cmp = key.compareTo(current.key);

            if (cmp < 0) {
                current = current.left;
            } else if (cmp > 0) {
                current = current.right;
            } else {
                return current.val;
            }
        }

        return null;
    }

    public void delete(K key) {
        root = delete(root, key);
    }

    private Node delete(Node node, K key) {
        if (node == null) return null;

        int cmp = key.compareTo(node.key);

        if (cmp < 0) {
            node.left = delete(node.left, key);
        } else if (cmp > 0) {
            node.right = delete(node.right, key);
        } else {
            size--;

            if (node.right == null) return node.left;
            if (node.left == null) return node.right;

            Node successor = node.right;
            while (successor.left != null) {
                successor = successor.left;
            }

            node.key = successor.key;
            node.val = successor.val;

            size++;
            node.right = delete(node.right, successor.key);
        }

        return node;
    }

    public Iterator<Entry> iterator() {
        return new InOrderIterator();
    }

    private class InOrderIterator implements Iterator<Entry> {
        private Stack<Node> stack = new Stack<>();

        public InOrderIterator() {
            pushAllLeft(root);
        }

        private void pushAllLeft(Node node) {
            while (node != null) {
                stack.push(node);
                node = node.left;
            }
        }

        public boolean hasNext() {
            return !stack.isEmpty();
        }

        public Entry next() {
            Node node = stack.pop();
            pushAllLeft(node.right);
            return new Entry(node.key, node.val);
        }
    }

    public static void main(String[] args) {
        Bst<Integer, String> tree = new Bst<>();

        tree.put(5, "five");
        tree.put(3, "three");
        tree.put(7, "seven");
        tree.put(1, "one");
        tree.put(4, "four");

        System.out.println("Size: " + tree.size());

        for (var elem : tree) {
            System.out.println("key is " + elem.getKey() + " and value is " + elem.getValue());
        }

        tree.delete(3);
        System.out.println("\nAfter deleting key 3:");
        System.out.println("Size: " + tree.size());
        System.out.println("get(3) = " + tree.get(3));
    }
}
