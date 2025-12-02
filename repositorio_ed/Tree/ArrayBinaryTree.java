package repositorio_ed.Tree;

import repositorio_ed.Exceptions.*;
import repositorio_ed.Interfaces.BinaryTreeADT;
import repositorio_ed.List.ArrayUnorderedList;
import repositorio_ed.Queue.LinkedQueue;

import java.util.Iterator;

public class ArrayBinaryTree <T> implements BinaryTreeADT<T> {

    protected int count;
    protected T[] tree;
    private  int CAPACITY = 50;

    /**
     * Creates an empty binary tree.
     */
    public ArrayBinaryTree() {
        count = 0;
        tree = (T[]) new Object[CAPACITY];
    }

    /**
     * Creates a binary tree with the specified element as its root.
     *
     * @param element the element which will become the root
     *                of the new tree
     */
    public ArrayBinaryTree(T element) {
        count = 1;
        tree = (T[]) new Object[CAPACITY];
        tree[0] = element;
    }

    protected void expandCapacity (){
        int NEWCAPACITY = CAPACITY*2;
        T[] temp = (T[]) new Object[NEWCAPACITY];
        for (int i = 0; i < CAPACITY; i++) {
            temp[i] = tree[i];
        }
        tree = temp;
        CAPACITY = NEWCAPACITY;
    }


    @Override
    public T getRoot() {
        return this.tree[0];
    }

    @Override
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override
    public int size() {
        return this.count;
    }

    @Override
    public boolean contains(T targetElement) {
        for (int i = 0; i < tree.length; i++) {
            if (tree[i] != null && targetElement.equals(tree[i])) {
                return true;
            }
        }
        return false;
    }

    /**
     * Returns a reference to the specified target element if it is
     * found in this binary tree. Throws a NoSuchElementException if
     * the specified target element is not found in the binary tree.
     *
     * @param targetElement the element being sought in the tree
     * @return true if the element is in the tree
     * @throws ElementNotFoundException if an element not found
     *                                  exception occurs
     */
    public T find(T targetElement) throws ElementNotFoundException {
        T temp = null;
        boolean found = false;

        for (int i = 0; i < tree.length && !found; i++) {
            if (targetElement.equals(tree[i])) {
                found = true;
                temp = tree[i];
            }
        }
        if (!found) {
            throw new ElementNotFoundException();
        }
        return temp;

    }

    /**
     * Performs a recursive inorder traversal.
     *
     * @param node the node used in the traversal
     * @param templist the temporary list used in the traversal
     */
    protected void inorder (int node, ArrayUnorderedList<T> templist){
        if (node < tree.length)
            if (tree[node] != null){
                inorder (node*2+1, templist);//esquerda
                templist.addToRear(tree[node]);//visita
                inorder ((node+1)*2, templist);//direita
            }
    }
    /**
     * Performs an inorder traversal on this binary tree by
     * calling an overloaded, recursive inorder method
     * that starts with the root.
     *
     * @return an iterator over the binary tree
     */
    @Override
    public Iterator<T> iteratorInOrder() {
        ArrayUnorderedList<T> templist = new ArrayUnorderedList<T>();
        inorder (0, templist);
        return templist.iterator();
    }

    protected void PreOrder (int node, ArrayUnorderedList<T> templist){
        if (node < tree.length)
            if (tree[node] != null){
                templist.addToRear(tree[node]);//visitar
                PreOrder (node*2+1, templist);//esquerda
                PreOrder ((node+1)*2, templist);//direita
            }
    }
    @Override
    public Iterator<T> iteratorPreOrder() {
        ArrayUnorderedList<T> templist = new ArrayUnorderedList<T>();
        PreOrder (0, templist);
        return templist.iterator();
    }

    protected void PostOrder(int node, ArrayUnorderedList<T> templist){
        if (node < tree.length)
            if (tree[node] != null){
                PostOrder (node*2+1, templist);//esquerda
                PostOrder ((node+1)*2, templist);//direita
                templist.addToRear(tree[node]);//visitar
            }
    }
    @Override
    public Iterator<T> iteratorPostOrder() {
        ArrayUnorderedList<T> templist = new ArrayUnorderedList<T>();
        PostOrder (0, templist);
        return templist.iterator();
    }


    @Override
    public Iterator<T> iteratorLevelOrder() {
        ArrayUnorderedList<T> listtemp = new ArrayUnorderedList<>();
        LinkedQueue<Integer> queue = new LinkedQueue<Integer>();
        if (count != 0)
            queue.enqueue(0);

        while (!queue.isEmpty()) {
            int index = queue.dequeue();

            if (index < tree.length && tree[index] != null) {
                listtemp.addToRear(tree[index]); // visita o nó

                // Calcula os índices dos filhos
                int left = 2 * index + 1;
                int right = 2 * index + 2;

                // Adiciona os filhos na fila se existirem
                if (left < tree.length && tree[left] != null)
                    queue.enqueue(left);
                if (right < tree.length && tree[right] != null)
                    queue.enqueue(right);
            }
        }

        return listtemp.iterator();
    }




}