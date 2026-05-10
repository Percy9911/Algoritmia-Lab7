import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class LinkedBST<E extends Comparable<E>> implements BinarySearchTree<E> {
    class Node {
        E data;
        Node left, right;

        public Node(E data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
        public String toString() {
            return data.toString();
        }
        
    }
    private Node root;
    public LinkedBST() { 
        this.root = null;
    }
    public void insert(E data) throws ItemDuplicated {
        root = insertRec(root, data);
    }
    private Node insertRec(Node node, E data) throws ItemDuplicated {
        if (node == null) return new Node(data);
        int cmp = data.compareTo(node.data);
        if (cmp == 0) throw new ItemDuplicated("El elemento " + data + " ya existe en el BST.");
        if (cmp < 0)  node.left  = insertRec(node.left,  data);
        else          node.right = insertRec(node.right, data);
        return node;
    }
    public E search(E data) throws ItemNoFound {
        Node node = searchRec(root, data);
        if (node == null) throw new ItemNoFound("El elemento " + data + " no se encuentra en el BST.");
        return node.data;
    }
    private Node searchRec(Node node, E data) {
        if (node == null) return null;
        int cmp = data.compareTo(node.data);
        if (cmp == 0) return node;
        if (cmp < 0)  return searchRec(node.left, data);
        else          return searchRec(node.right, data);
    }
    public void delete(E data) throws ItemNoFound, ExceptionIsEmpty {
        if (isEmpty()) {
            throw new ExceptionIsEmpty("No se puede eliminar: el BST esta vacio.");
        }
        root = deleteRec(root, data);
    }
    private Node deleteRec(Node node, E data) throws ItemNoFound {
        if (node == null) throw new ItemNoFound("El elemento " + data + " no se encuentra en el BST.");
        int cmp = data.compareTo(node.data);
        if (cmp < 0) {
            node.left = deleteRec(node.left, data);
        } else if (cmp > 0) {
            node.right = deleteRec(node.right, data);
        } else {
            if (node.left == null) return node.right;
            else if (node.right == null) return node.left;
            Node minNode = findMinNode(node.right);
            node.data = minNode.data;
            node.right = deleteRec(node.right, minNode.data);
        }
        return node;
    }

    private Node findMinNode(Node node) {
        if (node == null) return null;
        while (node.left != null) node = node.left;
        return node;
    }

    private Node findMaxNode(Node node) {
        if (node == null) return null;
        while (node.right != null) node = node.right;
        return node;
    }

    public E findMin() throws ItemNoFound {
        if (isEmpty()) {
            throw new ItemNoFound("No existe minimo: el BST esta vacio.");
        }
        return search(findMinNode(root).data);
    }

    public E findMax() throws ItemNoFound {
        if (isEmpty()) {
            throw new ItemNoFound("No existe maximo: el BST esta vacio.");
        }
        return search(findMaxNode(root).data);
    }

    public boolean isEmpty() {
        return root == null;
    }

    public void destroyNodes() throws ExceptionIsEmpty {
        if (isEmpty()) {
            throw new ExceptionIsEmpty("No se puede destruir: el BST ya esta vacio.");
        }
        root = null;
    }

    public int countAllNodes() {
        return countAllNodes(root);
    }

    private int countAllNodes(Node node) {
        if (node == null) return 0;
        return 1 + countAllNodes(node.left) + countAllNodes(node.right);
    }

    public int countNodes() {
        return countNodes(root);
    }

    private int countNodes(Node node) {
        if (node == null || isLeaf(node)) return 0;
        return 1 + countNodes(node.left) + countNodes(node.right);
    }

    public int countLeaves() {
        return countLeaves(root);
    }

    private int countLeaves(Node node) {
        if (node == null) return 0;
        if (isLeaf(node)) return 1;
        return countLeaves(node.left) + countLeaves(node.right);
    }

    private boolean isLeaf(Node node) {
        return node.left == null && node.right == null;
    }

    public int height(E data) {
        Node subtreeRoot = searchNodeIterative(data);
        if (subtreeRoot == null) return -1;
        return heightIterative(subtreeRoot);
    }

    private Node searchNodeIterative(E data) {
        Node current = root;
        while (current != null) {
            int cmp = data.compareTo(current.data);
            if (cmp == 0) return current;
            current = cmp < 0 ? current.left : current.right;
        }
        return null;
    }

    private int heightIterative(Node node) {
        if (node == null) return -1;
        Queue<Node> queue = new ArrayDeque<>();
        queue.add(node);
        int height = -1;

        while (!queue.isEmpty()) {
            int nodesInLevel = queue.size();
            height++;
            for (int i = 0; i < nodesInLevel; i++) {
                Node current = queue.remove();
                if (current.left != null) queue.add(current.left);
                if (current.right != null) queue.add(current.right);
            }
        }
        return height;
    }

    public int amplitude(int level) {
        if (root == null || level < 0) return 0;
        Queue<NodeLevel> queue = new ArrayDeque<>();
        queue.add(new NodeLevel(root, 0));
        int count = 0;

        while (!queue.isEmpty()) {
            NodeLevel current = queue.remove();
            if (current.level == level) {
                count++;
            } else if (current.level > level) {
                break;
            }
            if (current.node.left != null) queue.add(new NodeLevel(current.node.left, current.level + 1));
            if (current.node.right != null) queue.add(new NodeLevel(current.node.right, current.level + 1));
        }
        return count;
    }

    private class NodeLevel {
        Node node;
        int level;

        NodeLevel(Node node, int level) {
            this.node = node;
            this.level = level;
        }
    }

    public int areaBST() {
        if (isEmpty()) return 0;
        return countLeaves() * heightIterative(root);
    }

    public void drawBST() {
        System.out.print(toString());
    }

    public String toString() {
        if (isEmpty()) return "(arbol vacio)\n";
        StringBuilder sb = new StringBuilder();
        toStringRec(root, sb, 0);
        return sb.toString();
    }
    private void toStringRec(Node node, StringBuilder sb, int level) {
        if (node != null) {
            toStringRec(node.right, sb, level + 1);
            for (int i = 0; i < level; i++) {
                sb.append("  ");
            }
            sb.append(node.data).append("\n");
            toStringRec(node.left, sb, level + 1);
        }
    }
    private void InOrder(Node node) {
        if (node != null) {
            InOrder(node.left);
            System.out.print(node.data + " ");
            InOrder(node.right);
        }
    }
    private void PreOrder(Node node) {
        if (node != null) {
            System.out.print(node.data + " ");
            PreOrder(node.left);
            PreOrder(node.right);
        }
    }
    private void PostOrder(Node node) {
        if (node != null) {
            PostOrder(node.left);
            PostOrder(node.right);
            System.out.print(node.data + " ");
        }
    }

    public void Recorridos() {
        System.out.println("InOrder:");
        InOrder(root);
        System.out.println("\nPreOrder:");
        PreOrder(root);
        System.out.println("\nPostOrder:");
        PostOrder(root);
        System.out.println();
    }

    public void parenthesize() {
        if (isEmpty()) {
            System.out.println("(arbol vacio)");
            return;
        }
        parenthesize(root, 0);
    }

    private void parenthesize(Node node, int level) {
        if (node == null) return;
        printIndent(level);
        System.out.println(node.data + " (");
        parenthesize(node.left, level + 1);
        parenthesize(node.right, level + 1);
        printIndent(level);
        System.out.println(")");
    }

    private void printIndent(int level) {
        for (int i = 0; i < level; i++) {
            System.out.print("  ");
        }
    }

    public boolean isValidBST() {
        return isValidBST(root, null, null);
    }

    private boolean isValidBST(Node node, E min, E max) {
        if (node == null) return true;
        if (min != null && node.data.compareTo(min) <= 0) return false;
        if (max != null && node.data.compareTo(max) >= 0) return false;
        return isValidBST(node.left, min, node.data) && isValidBST(node.right, node.data, max);
    }

    public List<E> searchRange(E min, E max) {
        List<E> result = new ArrayList<>();
        searchRange(root, min, max, result);
        return result;
    }

    private void searchRange(Node node, E min, E max, List<E> result) {
        if (node == null) return;

        if (node.data.compareTo(min) > 0) {
            searchRange(node.left, min, max, result);
        }
        if (node.data.compareTo(min) >= 0 && node.data.compareTo(max) <= 0) {
            result.add(node.data);
        }
        if (node.data.compareTo(max) < 0) {
            searchRange(node.right, min, max, result);
        }
    }

    public void printDescending() {
        printDescending(root);
        System.out.println();
    }

    private void printDescending(Node node) {
        if (node == null) return;
        printDescending(node.right);
        System.out.print(node.data + " ");
        printDescending(node.left);
    }
}
