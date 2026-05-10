public class ItemDuplicated extends Exception {
    public ItemDuplicated(String message) {
        super(message);
    }
    public ItemDuplicated() {
        super("Item duplicado encontrado.");
    }
    
}
