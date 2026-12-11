
import java.util.NoSuchElementException;

/**
 * A class that implements the ADT binary tree.
 */
public class BinaryTree<T> implements BinaryTreeInterface<T> {

    private BinaryNode<T> root;

    public BinaryTree() {
        root = null;
    } // end default constructor

    public BinaryTree(T rootData) {
        root = new BinaryNode<>(rootData);
    } // end constructor

    public BinaryTree(T rootData, BinaryTree<T> leftTree, BinaryTree<T> rightTree) {
        initializeTree(rootData, leftTree, rightTree);
    } // end constructor

    @Override
    public void setTree(T rootData, BinaryTreeInterface<T> leftTree,
            BinaryTreeInterface<T> rightTree) {
        initializeTree(rootData, (BinaryTree<T>) leftTree,
                (BinaryTree<T>) rightTree);
    } // end setTree

    private void initializeTree(T rootData,
            BinaryTree<T> leftTree,
            BinaryTree<T> rightTree) {
        root = new BinaryNode<>(rootData);
        if ((leftTree != null) && !leftTree.isEmpty()) {
            root.setLeftChild(leftTree.root);
        }
        if ((rightTree != null) && !rightTree.isEmpty()) {
            if (rightTree != leftTree) {
                root.setRightChild(rightTree.root);
            } else {
                root.setRightChild(rightTree.root.copy());
            }
        } // end if
        if ((leftTree != null) && (leftTree != this)) {
            leftTree.clear();
        }
        if ((rightTree != null) && (rightTree != this)) {
            rightTree.clear();
        }
    } // end initializeTree

    @Override
    public void setRootData(T rootData) {
        root.setData(rootData);
    } // end setRootData

    @Override
    public T getRootData() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        } else {
            return root.getData();
        }
    } // end getRootData

    protected void setRootNode(BinaryNode<T> rootNode) {
        root = rootNode;
    } // end setRootNode

    protected BinaryNode<T> getRootNode() {
        return root;
    } // end getRootNode

    @Override
    public int getHeight() {
        int height = 0;
        if (root != null) {
            height = root.getHeight();
        }
        return height;
    } // end getHeight

    @Override
    public int getNumberOfNodes() {
        int numberOfNodes = 0;
        if (root != null) {
            numberOfNodes = root.getNumberOfNodes();
        }
        return numberOfNodes;
    } // end getNumberOfNodes

    // Check if the tree is empty.
    @Override
    public boolean isEmpty() {
        return root == null;
    } // end isEmpty

    // Clear the tree
    @Override 
    public void clear() {
        root = null;
    }

    /** --- Traversal Methods --- */
    @Override
    public void preorderTraverse() {
        preorderTraverse(root);
    } // end preorderTraverse

    @Override
    public void inorderTraverse() {
        inorderTraverse(root);
    } // end inorderTraverse

    @Override
    public void postorderTraverse() {
        postorderTraverse(root);
    } // end postorderTraverse

    private void preorderTraverse(BinaryNode<T> node) {
        if (node != null) {
            System.out.println(node.getData());
            preorderTraverse(node.getLeftChild());
            preorderTraverse(node.getRightChild());
        } // end if
    } // end preorderTraverse

    private void inorderTraverse(BinaryNode<T> node) {
        if (node != null) {
            inorderTraverse(node.getLeftChild());
            System.out.println(node.getData());
            inorderTraverse(node.getRightChild());
        } // end if
    } // end inorderTraverse

    private void postorderTraverse(BinaryNode<T> node) {
        if (node != null) {
            postorderTraverse(node.getLeftChild());
            postorderTraverse(node.getRightChild());
            System.out.println(node.getData());
        } // end if
    } // end postorderTraverse

} // end BinaryTree
