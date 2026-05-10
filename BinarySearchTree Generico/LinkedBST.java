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
    private class NodeQueue {
        private class QNode { Node data; QNode next; QNode(Node d){ data=d; next=null; } }
        private QNode head, tail;
        void enqueue(Node n) {
            QNode q = new QNode(n);
            if (tail != null) tail.next = q;
            tail = q;
            if (head == null) head = q;
        }
        Node dequeue() {
            if (head == null) return null;
            Node d = head.data;
            head = head.next;
            if (head == null) tail = null;
            return d;
        }
        boolean isEmpty() { return head == null; }
        int size() { int c=0; QNode cur=head; while(cur!=null){c++;cur=cur.next;} return c; }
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

}
