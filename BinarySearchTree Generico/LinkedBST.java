public class LinkedBST<E> implements BinarySearchTree<E> {
    class Node {
        E data;
        Node left, right;

        public Node(E data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    private Node root;
    public LinkedBST() {
        this.root = null;
    }
    public void insert(E data) throws ItemDuplicated {
        root = insertRec(root, data);
    }
    public void delete(E data) throws ItemNoFound {
        root = deleteRec(root, data);
    }
    public E search(E data) throws ItemNoFound {
        Node result = searchRec(root, data);
        if (result == null) {
            throw new ItemNoFound("Item not found: " + data);
        }
        return result.data;
    }
    public boolean isEmpty() {
        return root == null;
    }
    public String toString() {
        StringBuilder sb = new StringBuilder();
        toStringRec(root, sb, 0);
        return sb.toString();
    }
}
