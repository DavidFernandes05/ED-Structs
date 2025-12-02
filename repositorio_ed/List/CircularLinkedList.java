package repositorio_ed.List;

import repositorio_ed.Exceptions.*;
import repositorio_ed.Interfaces.ListADT;
import repositorio_ed.Node.LinearNode;
import java.util.Iterator;

public abstract class CircularLinkedList<T> implements ListADT<T> {

    protected LinearNode<T> head;
    protected LinearNode<T> tail;
    protected int size;
    private int ModCount;

    public CircularLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    /**
     * Function used to find a node in the circular linked list
     *
     * @param element the element to search for
     * @return the node containing the element, or null if not found
     */
    protected LinearNode<T> findNode(T element) {
        LinearNode<T> current = this.head;
        while (current != tail && !current.getElement().equals(element)) {
            current = current.getNext();
        }
        return current;
    }

    /**
     * Add an element to the start of the circular linked list.
     *
     * @param element the element to be added
     */
    @Override
    public T removeFirst() {

        T elementToRemove = this.head.getElement();
        this.head = this.head.getNext();
        this.tail.setNext(head);
        this.size--;
        this.ModCount++;
        return elementToRemove;
    }

    /**
     * Remove the last element from the circular linked list.
     *
     * @return the removed element
     */
    @Override
    public T removeLast() {

        T elementToRemove = this.tail.getElement();

        LinearNode<T> current = head;
        while (current.getNext() != tail) {
            current = current.getNext();
        }

        this.tail = current;
        this.tail.setNext(head);
        this.size--;
        this.ModCount++;

        return elementToRemove;
    }

    /**
     * Remove a specific element from the circular linked list.
     *
     * @param element the element to be removed
     * @return the removed element
     */
    @Override
    public T remove(T element) {
        LinearNode<T> current = this.findNode(element);

        if (current == head) {
            removeFirst();
        }

        if (current == tail) {
            removeLast();
        }

        T elementToRemove = current.getElement();

        LinearNode<T> next = this.head;

        while (next.getNext() != current) {
            next = next.getNext();
        }

        next.setNext(current.getNext());

        this.ModCount++;
        this.size--;

        return elementToRemove;
    }

    /**
     * Get the first element of the circular linked list.
     *
     * @return the first element
     */
    @Override
    public T first() {
        return this.head.getElement();
    }

    /**
     * Get the last element of the circular linked list.
     *
     * @return the last element
     */
    @Override
    public T last() {
        return this.tail.getElement();
    }

    /**
     * Check if the circular linked list contains a specific element.
     *
     * @param target the element to search for
     * @return true if the element is found, false otherwise
     */
    @Override
    public boolean contains(T target) {
        return findNode(target) != null;
    }

    /**
     * Check if the circular linked list is empty.
     *
     * @return true if the list is empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Get the size of the circular linked list.
     *
     * @return the number of elements in the list
     */
    @Override
    public int size() {
        return this.size;
    }

    /**
     * Generate a string representation of the circular linked list.
     *
     * @return a string representing the list
     */
    @Override
    public String toString() {
        // 1. Se a lista estiver vazia, retorna logo os parênteses vazios
        if (isEmpty()) {
            return "[]";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("[");

        LinearNode<T> current = head;

        do {
            sb.append(current.getElement());

            
            current = current.getNext();

            if (current != head) {
                sb.append(", ");
            }

        } while (current != head);

        sb.append("]");
        return sb.toString();
    }

    /**  * Create an iterator for the circular linked list.
     *
     * @return an iterator for the list
     */
    @Override
    public Iterator<T> iterator() {
        return new MyIterator <T>();
    }
 
    private class MyIterator <E> implements Iterator<E> {

        private int ExcepectModCount ;
        private LinearNode<T> current;
        private Boolean OkToRemove;
        private int count;

        public MyIterator() {
            current = head;
            OkToRemove = false;
            ExcepectModCount = ModCount;
            count = 0;

        }

        /**
         * Check if there are more elements to iterate over.
         *
         * @return true if there are more elements, false otherwise
         */
        @Override
        public boolean hasNext() {
            if (this.ExcepectModCount != ModCount) {
                throw new ExpectedModcountDifModcountException();
            }
            return count < size;

        }

        /** * Get the next element in the iteration.
         *
         * @return the next element
         */
        @Override
        public E next() {
            if (!hasNext()) {
                throw new ExpectedModcountDifModcountException();
            }
            this.OkToRemove = true;
            count++;

            current = current.getNext();
            return (E) current.getElement();
        }

        /**
         * Remove the current element from the circular linked list.
         */
        @Override
        public void remove() {
            if (!this.OkToRemove) {
                throw new ElementNotOkToRemove();
            }
            CircularLinkedList.this.remove(current.getElement());
            ExcepectModCount++;

            OkToRemove = false;
        }
    }
}
