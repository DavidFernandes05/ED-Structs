package repositorio_ed.List;

import repositorio_ed.Interfaces.ListADT;
import repositorio_ed.Exceptions.*;
import repositorio_ed.Node.DoubleNode;

import java.util.Iterator;

public abstract class CircularDoubleLinkedList <T> implements ListADT<T> {

    protected DoubleNode<T> head;
    protected DoubleNode<T> tail;
    protected int size;
    protected int modCount;

    /**
     * Constructor DoubleLinkedList
     */
    public CircularDoubleLinkedList() {
        head = null;
        tail = null;
        size = 0;
        modCount = 0;
    }

    /**
     * Find is an additional function that is used to search for an element T in the List
     *
     * @param element we want to look for
     * @return true if the element is in the list
     */
    protected boolean find(T element) {
        DoubleNode<T> current = head;
        do {
            if (element.equals(current.getElement())) {
                return true;
            }

            current = current.getNext();
        } while (current != tail);
        return false;
    }

    /**
     * function used to remove the first element in the list
     * checks if the list is not empty
     *
     * @return Element to remove
     */
    @Override
    public T removeFirst() {
        if (isEmpty()) {
            throw new ListEmpetyException();
        }
        DoubleNode<T> current = head;
        if (this.size == 1) {
            head = null;
            tail = null;
        } else {
            head = head.getNext();
            head.setPrv(tail);
            tail.setNext(head);
        }
        this.size--;
        this.modCount++;
        return current.getElement();
    }

    /**
     * Function used to remove the last element in the list
     * checks if the list is not empty
     *
     * @return ELement to remove
     */
    @Override
    public T removeLast() {
        DoubleNode<T> current = tail;
        if (isEmpty()) {
            throw new ListEmpetyException();
        }
        if (this.size == 1) {
            head = null;
            tail = null;
        } else {
            tail = tail.getPrv();
            tail.setNext(head);
            head.setPrv(tail);
        }
        this.size--;
        this.modCount++;
        return current.getElement();
    }

    /**
     * Function used to remove an element that is passed as a
     * parameter to remove from our list, for this we use the find function to make it easier
     *
     * @param element is the element of the list that we want to remove
     * @return the element
     */
    @Override
    public T remove(T element) {
        DoubleNode<T> current = head;
        DoubleNode<T> previous = null;
        boolean find = false;

        if (isEmpty()) {
            throw new ListEmpetyException();
        }

        while (current != null && !find) {
            if (element.equals(current.getElement())) {
                find = true;
            } else {
                previous = current;
                current = current.getNext();
            }
        }
        if (!find) {
            throw new NotFindElement();
        }

        if (this.size == 1) {
            head = tail = null;
            size--;
        } else if (current == head) {
            removeFirst();
        } else if (current == tail) {
            removeLast();
        } else {
            current.getPrv().setNext(current.getNext());
            current.getNext().setPrv(current.getPrv());
            size--;
        }

        this.modCount++;
        return current.getElement();
    }

    /**
     * Function used for check a first element in the list
     *
     * @return the first element the list
     */
    @Override
    public T first() {
        DoubleNode<T> current = head;
        if (current == null) {
            throw new ELementNullException();
        }
        return current.getElement();
    }

    /**
     * Function used for check a last element in the list
     *
     * @return the last element in the list
     */
    @Override
    public T last() {
        DoubleNode<T> current = tail;
        if (current == null) {
            throw new ELementNullException();
        }
        return current.getElement();
    }

    /**
     * function used to check if the target passed in the parameter
     * exists in the list
     *
     * @param target is the element we want to see if it exists in the list
     * @return true if contains
     */
    @Override
    public boolean contains(T target) {
        if (target == null) {
            throw new ELementNullException();
        }
        return find(target);
    }

    /**
     * Function used for verify if the list is empty
     *
     * @return True if is empty
     */
    @Override
    public boolean isEmpty() {
        return this.size == 0;
    }

    /**
     * Function used for check a size of the list
     *
     * @return List size
     */
    @Override
    public int size() {
        return this.size;
    }

    /**
     * Function used to return a string with all elements in the list
     *
     * @return string with all elements
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        if (head != null) {
            DoubleNode<T> current = head;
            do {
                sb.append(current.getElement());
                current = current.getNext();
                if (current != head) {
                    sb.append(", ");
                }
            } while (current != head);
        }
        sb.append("]");
        return sb.toString();
    }


    /**
     * Function used for create the Iterator for my list / collecion
     *
     * @return Intern Iterator
     */
    @Override
    public Iterator<T> iterator() {
        return new MyIterator<T>();
    }

    /*
     *  Class inner MyIterator  for the Iterator to have access to our collection
     * so as not to make our collection known to other classes, for this we created
     * this class and implemented Iterator
     */
    /*
     * Class inner MyIterator
     */
    private class MyIterator<E> implements Iterator<E> {

        private int ExpetedModcount;
        private DoubleNode<T> Current;
        private boolean okToRemove;
        private T ElementToRemove;

        private int count;

        private MyIterator() {
            this.ExpetedModcount = modCount;
            this.okToRemove = false;
            this.Current = head; 
            this.count = 0;      
        }

        @Override
        public boolean hasNext() {
            if (ExpetedModcount != modCount) {
                throw new ExpectedModcountDifModcountException();
            }
            return (count < size) && (Current != null);
        }

        @Override
        public E next() {
            if (!hasNext()) {
                throw new NotHasNextException(); 
            }

            ElementToRemove = Current.getElement();
            Current = Current.getNext();

            count++; 
            okToRemove = true;

            return (E) ElementToRemove;
        }

        @Override
        public void remove() {
            if (this.ExpetedModcount != modCount) {
                throw new ExpectedModcountDifModcountException();
            }

            if (!okToRemove) {
                throw new ElementNotOkToRemove();
            }

            CircularDoubleLinkedList.this.remove(ElementToRemove);

            modCount++;
            ExpetedModcount = modCount;
            okToRemove = false;

        
            count--;
        }
    }
}
