package SecondPoint;

import java.util.*;

public class BTree {
    public Node root;
    private final int maxKeys = 4;
    public List<String> trace = new ArrayList<>();

    public class Node {
        List<Integer> keys = new ArrayList<>();
        List<Node> children = new ArrayList<>();
        boolean leaf = true;

        void insertKey(int key) {
            keys.add(key);
            Collections.sort(keys);
        }
    }

    public void insert(int key) {
        trace.add("A");
        if (root == null) {
            root = new Node();
            root.insertKey(key);
            return;
        }

        Node current = root;
        Stack<Node> parents = new Stack<>();

        while (!current.leaf) {
            trace.add("B");
            parents.push(current);
            int pos = findChildIndex(current, key);
            current = current.children.get(pos);
        }
        current.insertKey(key);
        trace.add("C");

        while (current.keys.size() > maxKeys) {
            trace.add("D");
            split(current, parents.isEmpty() ? null : parents.pop());
            if (parents.isEmpty()) break;
            current = parents.isEmpty() ? root : parents.peek();
        }
    }

    private int findChildIndex(Node node, int key) {
        for (int i = 0; i < node.keys.size(); i++) {
            if (key < node.keys.get(i)) return i;
        }
        return node.keys.size();
    }

    private void split(Node node, Node parent) {
        trace.add("E");
        int midIndex = node.keys.size() / 2;
        int midKey = node.keys.get(midIndex);

        Node left = new Node();
        Node right = new Node();

        left.keys.addAll(node.keys.subList(0, midIndex));
        right.keys.addAll(node.keys.subList(midIndex + 1, node.keys.size()));

        if (!node.leaf) {
            left.leaf = false;
            right.leaf = false;
            left.children.addAll(node.children.subList(0, midIndex + 1));
            right.children.addAll(node.children.subList(midIndex + 1, node.children.size()));
        } else {
            left.leaf = true;
            right.leaf = true;
        }

        if (parent == null) {
            trace.add("G");
            Node newRoot = new Node();
            newRoot.leaf = false;
            newRoot.keys.add(midKey);
            newRoot.children.add(left);
            newRoot.children.add(right);
            root = newRoot;
        } else {
            trace.add("F");
            parent.insertKey(midKey);
            int pos = parent.children.indexOf(node);
            parent.children.remove(pos);
            parent.children.add(pos, left);
            parent.children.add(pos + 1, right);
        }
    }

    public boolean find(int key) {
        trace.add("H");
        return find(root, key);
    }

    private boolean find(Node node, int key) {
        if (node == null) {
            trace.add("K");
            return false;
        }
        trace.add("I");
        int i = 0;
        while (i < node.keys.size() && key > node.keys.get(i)) {
            i++;
        }
        if (i < node.keys.size() && key == node.keys.get(i)) {
            trace.add("J");
            return true;
        }
        if (node.leaf) {
            trace.add("K");
            return false;
        } else {
            trace.add("L");
            return find(node.children.get(i), key);
        }
    }

    public void printInOrder() {
        printInOrder(root);
    }

    private void printInOrder(Node node) {
        if (node == null) return;
        for (int i = 0; i < node.keys.size(); i++) {
            if (!node.leaf) {
                printInOrder(node.children.get(i));
            }
            System.out.print(node.keys.get(i) + " ");
        }
        if (!node.leaf) {
            printInOrder(node.children.get(node.keys.size()));
        }
    }

}
