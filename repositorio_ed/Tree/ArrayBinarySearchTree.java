package repositorio_ed.Tree;

import java.util.NoSuchElementException;
import repositorio_ed.Exceptions.*;
import repositorio_ed.Interfaces.BinarySearchTreeADT;

public class ArrayBinarySearchTree<T> extends ArrayBinaryTree<T> implements BinarySearchTreeADT<T> {


    protected int height;
    protected int maxIndex;

    /**
     * Creates an empty binary search tree.
     */
    public ArrayBinarySearchTree()
    {
        super();
        height = 0;
        maxIndex = -1;
    }
    /**
     * Creates a binary search with the specified element as its root
     *
     * @param element the element that will become the root of
     * the new tree
     */
    public ArrayBinarySearchTree (T element)
    {
        super(element);
        height = 1;
        maxIndex = 0;
    }




    /**
     * Procura o índice de um elemento na árvore binária de pesquisa.
     * Retorna -1 se não for encontrado.
     */
    private int findIndex(T element) {
        if (isEmpty()) return -1;

        Comparable<T> target = (Comparable<T>) element;
        int current = 0;

        while (current < tree.length && tree[current] != null) {
            int cmp = target.compareTo(tree[current]);
            if (cmp == 0)
                return current;
            else if (cmp < 0)
                current = current * 2 + 1; // esquerda
            else
                current = current * 2 + 2; // direita
        }

        return -1; // não encontrado
    }

    /**
     * Adds the specified object to this binary search tree in the
     * appropriate position according to its key value. Note that
     * equal elements are added to the right. Also note that the
     * index of the left child of the current index can be found by
     * doubling the current index and adding 1. Finding the index
     * of the right child can be calculated by doubling the current
     * index and adding 2.
     *
     * @param element the element to be added to the search tree
     */
    @Override
    public void addElement(T element) {
        if (tree.length < maxIndex*2+3) {
            expandCapacity();
        }
        Comparable<T> tempelement = (Comparable<T>)element;
        if (isEmpty()) {
            tree[0] = element;
            maxIndex = 0;
        }
        else {
            boolean added = false;
            int currentIndex = 0;
            while (!added) {
                if (tempelement.compareTo((tree[currentIndex]) ) < 0) {
                    /** go left */
                    if (tree[currentIndex*2+1] == null) {
                        tree[currentIndex*2+1] = element;
                        added = true;
                        if (currentIndex*2+1 > maxIndex)
                            maxIndex = currentIndex*2+1;
                    }
                    else
                        currentIndex = currentIndex*2+1;
                }
                else {
                    /** go right */
                    if (tree[currentIndex*2+2] == null) {
                        tree[currentIndex*2+2] = element;
                        added = true;
                        if (currentIndex*2+2 > maxIndex)
                            maxIndex = currentIndex*2+2;
                    }
                    else
                        currentIndex = currentIndex*2+2;
                }
            }
        }
        height = (int)(Math.log(maxIndex + 1) / Math.log(2)) + 1;
        count++;
    }

    /**
     * Removes and returns the specified element from this tree.
     *
     * @param targetElement the element to be removed from this tree
     * @return the element removed from this tree
     * @throws ElementNotFoundException if the element is not found
     */
    @Override
    public T removeElement(T targetElement) throws ElementNotFoundException {
        if (isEmpty()) {
            throw new ElementNotFoundException();
        }

        int index = findIndex(targetElement);
        if (index == -1) {
            throw new ElementNotFoundException();
        }

        T result = tree[index];
        replacement(index);
        count--;
        return result;
    }

    /**
     * Method to replace a node at a given index during removal.
     * @param index the index of the node to be replaced
     */
    private void replacement(int index) {
        int left = index * 2 + 1;
        int right = index * 2 + 2;

        // Caso 1: nó folha
        if ((left >= tree.length || tree[left] == null) &&
                (right >= tree.length || tree[right] == null)) {
            tree[index] = null;
            return;
        }

        // Caso 2: só filho esquerdo
        if (right >= tree.length || tree[right] == null) {
            tree[index] = tree[left];
            replacement(left);
            return;
        }

        // Caso 3: só filho direito
        if (left >= tree.length || tree[left] == null) {
            tree[index] = tree[right];
            replacement(right);
            return;
        }

        // Caso 4: dois filhos — substituir pelo sucessor inorder (menor da subárvore direita)
        int successor = right;
        while (successor * 2 + 1 < tree.length && tree[successor * 2 + 1] != null) {
            successor = successor * 2 + 1;
        }

        tree[index] = tree[successor];
        replacement(successor);
    }

    /**
     * Removes all occurrences of the specified element from this tree.
     *
     * @param targetElement the element to be removed from this tree
     */
    @Override
    public void removeAllOccurrences(T targetElement) {
        while (contains(targetElement)){
            removeElement(targetElement);
        }
    }


    /**
     * Returns the element with the smallest key value in this tree.
     *
     * @return the element with the smallest key value
     * @throws NoSuchElementException if the tree is empty
     */
    @Override
    public T findMin() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        int current = 0;
        int currentIndex = 0;
        while (currentIndex * 2 + 1 <= maxIndex && tree[currentIndex * 2 + 1] != null) {
            currentIndex = currentIndex * 2 + 1;
        }

        return tree[currentIndex];
    }

    /**
     * Returns the element with the largest key value in this tree.
     *
     * @return the element with the largest key value
     * @throws NoSuchElementException if the tree is empty
     */
    @Override
    public T findMax() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        int current = 0;
        int currentIndex = 0;
        while (currentIndex * 2 + 2 <= maxIndex && tree[currentIndex * 2 + 2] != null) {
            currentIndex = currentIndex * 2 + 2;
        }

        return tree[currentIndex];
    }

    /**
     * Removes and returns the element with the smallest key value
     * in this tree.
     *
     * @return the element with the smallest key value
     * @throws NoSuchElementException if the tree is empty
     */
    @Override
    public T removeMin() {
        return removeElement(findMin());
    }

    /**
     * Removes and returns the element with the largest key value
     * in this tree.
     *
     * @return the element with the largest key value
     * @throws NoSuchElementException if the tree is empty
     */
    @Override
    public T removeMax() {
        return removeElement(findMax());
    }



}
