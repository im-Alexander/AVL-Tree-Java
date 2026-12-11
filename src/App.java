public class App {
    public static void main(String[] args) throws Exception {
        AVLTree<Integer> avl = new AVLTree<>();

        int[] numbers = {7, 18, 29, 34, 46, 53, 67, 72, 85, 96};

        for (int i = 0; i < numbers.length; i++)
            avl.add(numbers[i]);

        avl.preorderTraverse();
    }
}
