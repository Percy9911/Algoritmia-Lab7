public interface BinarySearchTree<E> {
    public void insert(E data) throws ItemDuplicated;
    public E search(E data) throws ItemNoFound;
    public void delete(E data) throws ItemNoFound, ExceptionIsEmpty;
    public boolean isEmpty();
    public void destroyNodes() throws ExceptionIsEmpty;
    public E findMin() throws ItemNoFound;
    public E findMax() throws ItemNoFound;
    public int countAllNodes();
    public int countNodes();
    public int countLeaves();
    public int height(E data);
    public int amplitude(int level);
    public int areaBST();
    public void drawBST();
    public void parenthesize();
    public boolean isValidBST();
    public java.util.List<E> searchRange(E min, E max);
    public void printDescending();
}
