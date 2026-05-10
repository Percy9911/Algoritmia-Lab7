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
    public void delete(E data) throws ItemNoFound {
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
            Node minNode = findMin(node.right);
            node.data = minNode.data;
            node.right = deleteRec(node.right, minNode.data);
        }
        return node;
    }
    private Node findMin(Node node) {
        while (node.left != null) node = node.left;
        return node;
    }
    public boolean isEmpty() {
        return root == null;
    }
    public String toString() {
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
    private void printInOrder(Node node) {
        if (node != null) {
            printInOrder(node.left);
            System.out.print(node.data + " ");
            printInOrder(node.right);
        }
    }
    private void printPreOrder(Node node) {
        if (node != null) {
            System.out.print(node.data + " ");
            printPreOrder(node.left);
            printPreOrder(node.right);
        }
    }
    private void printPostOrder(Node node) {
        if (node != null) {
            printPostOrder(node.left);
            printPostOrder(node.right);
            System.out.print(node.data + " ");
        }
    }
}
