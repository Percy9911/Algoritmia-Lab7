public class Prueba {
    public static void main(String[] args) {
        LinkedBST<Integer> bst = new LinkedBST<>();
        try {
            int[] values = {15, 8, 22, 5, 12, 18, 30};
            for (int value : values) {
                bst.insert(value);
            }

            System.out.println("BST luego de insertar 15, 8, 22, 5, 12, 18, 30:");
            bst.drawBST();
            
            System.out.println("Recorridos:");
            bst.Recorridos();

            System.out.println("Busqueda de 12: " + bst.search(12));
            System.out.println("Minimo: " + bst.findMin());
            System.out.println("Maximo: " + bst.findMax());
            System.out.println("Altura desde la raiz 15: " + bst.height(15));
            System.out.println("Nodos totales: " + bst.countAllNodes());
            System.out.println("Nodos no hoja: " + bst.countNodes());
            System.out.println("Nodos hoja: " + bst.countLeaves());
            System.out.println("Amplitud del nivel 2: " + bst.amplitude(2));
            System.out.println("Area del BST: " + bst.areaBST());
            System.out.println("Es BST valido: " + bst.isValidBST());
            System.out.println("Rango [10, 25]: " + bst.searchRange(10, 25));
            System.out.print("Descendente: ");
            bst.printDescending();

            System.out.println("Representacion parenthesize:");
            bst.parenthesize();

            try {
                System.out.println("Busqueda de 21: " + bst.search(21));
            } catch (ItemNoFound e) {
                System.out.println(e.getMessage());
            }

            LinkedBST<Integer> bst2 = new LinkedBST<>();
            int[] otherValues = {10, 6, 14, 4, 8, 12, 16};
            for (int value : otherValues) {
                bst2.insert(value);
            }
            System.out.println("Misma area con el segundo BST: " + sameArea(bst, bst2));

            bst.delete(8);
            System.out.println("BST luego de eliminar 8:");
            bst.drawBST();
        } catch (ItemDuplicated e) {
            System.out.println(e.getMessage());
        } catch (ItemNoFound e) {
            System.out.println(e.getMessage());
        } catch (ExceptionIsEmpty e) {
            System.out.println(e.getMessage());
        }
    }

    public static <E extends Comparable<E>> boolean sameArea(LinkedBST<E> first, LinkedBST<E> second) {
        return first.areaBST() == second.areaBST();
    }
}    
