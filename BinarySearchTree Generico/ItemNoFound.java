public class ItemNoFound extends Exception {
    public ItemNoFound(String message) {
        super(message);
    }
    public ItemNoFound() {
        super("Item no encontrado en el BST.");
    }
    
}
    