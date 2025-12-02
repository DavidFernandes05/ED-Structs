package repositorio_ed.Tree;

import repositorio_ed.Exceptions.*;
import repositorio_ed.Interfaces.*;
import repositorio_ed.List.*;
import repositorio_ed.Queue.LinkedQueue;
import repositorio_ed.Node.BinaryTreeNode;

import java.util.Iterator;

public class LinkedBinaryTree <T> implements BinaryTreeADT<T> {
    protected int count;
    protected BinaryTreeNode<T> root;

    public LinkedBinaryTree() {
        this.count = 0;
        this.root = null;
    }

    public LinkedBinaryTree(T element) {
        this.count = 1;
        this.root = new BinaryTreeNode<T> (element);
    }

    @Override
    public T getRoot() {
        return this.root.getElement();
    }

    @Override
    public boolean isEmpty() {
        return count == 0;
    }

    @Override
    public int size() {
        return this.count;
    }

    @Override
    public boolean contains(Object targetElement) {
        return find(targetElement) != null;
    }

    /**
     * Returns a reference to the specified target element if it is
     * found in this binary tree.
     *
     * @param targetElement the element being sought in this tree
     * @param next the element to begin searching from
     */
    private BinaryTreeNode<T> findAgain(T targetElement,
                                        BinaryTreeNode<T> next) {
        if (next == null)
            return null;

        if (next.getElement().equals(targetElement))
            return next;

        BinaryTreeNode<T> temp = findAgain(targetElement, next.getLeft());

        if (temp == null)
            temp = findAgain(targetElement, next.getRight());

        return temp;
    }



    /**
     * Returns a reference to the specified target element if it is
     * found in this binary tree. Throws a NoSuchElementException if
     * the specified target element is not found in the binary tree.
     *
     * @param targetElement the element being sought in this tree
     * @return a reference to the specified target
     * @throws ElementNotFoundException if an element not found
     * exception occurs
     */
    @Override
    public Object find(Object targetElement) throws ElementNotFoundException {
        BinaryTreeNode<T> current = findAgain((T) targetElement, root );

        if( current == null )
            throw new ElementNotFoundException();

        return (current.getElement());

    }

/**
 * Performs a recursive inorder traversal.
 *
 * @param node the node to be used as the root
 * for this traversal
 * @param templist the temporary list for use in this traversal
 */
    protected void InOrder (BinaryTreeNode<T> node , ArrayUnorderedList<T> templist) {

        if (node != null) {
            InOrder (node.getLeft(), templist);
            templist.addToRear(node.getElement());
            InOrder (node.getRight(), templist);
        }

    }

    protected void PreOrder (BinaryTreeNode<T> node , ArrayUnorderedList<T> templist) {
        if (node != null) {
            templist.addToRear(node.getElement());
            PreOrder (node.getLeft(), templist);
            PreOrder(node.getRight(), templist);
        }
    }

    protected void PostOrder (BinaryTreeNode<T> node , ArrayUnorderedList<T> templist) {
        if (node != null) {
            PostOrder (node.getLeft(), templist);
            PostOrder (node.getRight(), templist);
            templist.addToRear(node.getElement());
        }
    }

    @Override
    public Iterator iteratorInOrder() {
        ArrayUnorderedList<T> tempList = new ArrayUnorderedList<T>();
        InOrder (root, tempList);

        return tempList.iterator();
    }

    @Override
    public Iterator iteratorPreOrder() {
        ArrayUnorderedList<T> tempList = new ArrayUnorderedList<T>();
        PreOrder (root, tempList);

        return tempList.iterator();
    }

    @Override
    public Iterator iteratorPostOrder() {
        ArrayUnorderedList<T> tempList = new ArrayUnorderedList<T>();
        PostOrder (root, tempList);

        return tempList.iterator();
    }

    @Override
    public Iterator iteratorLevelOrder() {
        ArrayUnorderedList<T> tempList = new ArrayUnorderedList<T>();
        LinkedQueue<BinaryTreeNode<T>> queue = new LinkedQueue<>();

        if (root != null)
            queue.enqueue(root);

        while (!queue.isEmpty()) {
            BinaryTreeNode<T> current = queue.dequeue();
            tempList.addToRear(current.getElement());

            if (current.getLeft() != null)
                queue.enqueue(current.getLeft());
            if (current.getRight() != null)
                queue.enqueue(current.getRight());
        }

        return tempList.iterator();
    }
}
