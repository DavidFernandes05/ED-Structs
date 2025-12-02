package repositorio_ed.List;


import repositorio_ed.Exceptions.*;
import repositorio_ed.Interfaces.ListADT;
import java.util.Iterator;


/**
 * The ArrayList class used to implement the ListADT interface is
 * an abstract class because we are doing an intermediate implementation
 * because of the other types of lists with arrays.
 * @param <T>
 */
public abstract class ArrayList <T> implements ListADT<T> {

    /**
     * Consts for used in class for arrays sizes
     */
    private final static int DEFAULT_CAPACITY = 20;
    private final static int INCREMENT = 2;

    /**
     * Main elements for Class
     */
    protected T[] array;
    protected int size;

    /**
     * ModCount used for the Iterator
     */
    protected int modCount;

    /**
     * Constructor used when we want to use a size of our choice for the array
     * @param initialCapacity
     */
    public ArrayList (int initialCapacity) {
        this.array = (T[]) new Object[initialCapacity];
        this.size = 0;
    }

    /**
     * Constructor used when we do not want to use a size of our choice for the array
     */
    public ArrayList () {
        this(DEFAULT_CAPACITY);
    }

    /**
     * Find is an additional function that is used to search for an element T in the array
     * @param element used for reference to search in the list
     * @return -1 if not found the index in the array else return index (i)
     */
    protected int find(T element) {
        for (int i = 0; i < this.size; i++) {
            if (this.array[i].equals(element)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * ExpandArray is an additional function that is used to expand array
     * for the double space that he have
     */
    protected void expandArray(){
        T [] nArray = (T[]) new Object[this.array.length * INCREMENT];
        for (int i = 0; i < size; i++) {
            nArray[i] = array[i];
        }
        array = nArray;
    }



    /**
     *function used to remove the first element in the list
     * checks if the list is not empty
     * @return Element to remove
     */
    @Override
    public T removeFirst() throws ListEmpetyException{
        if (isEmpty()) {
            throw new ListEmpetyException();
        }

        T element = this.array[0];
        for (int i = 0; i < this.size - 1; i++) {
            this.array[i] = this.array[i + 1];
        }
        this.array[--this.size] = null;

        this.modCount++;
        return element;
    }

    /**
     *Function used to remove the last element in the list
     *checks if the list is not empty
     * @return ELement to remove
     */
    @Override
    public T removeLast() throws ListEmpetyException{
        if (isEmpty()) {
            throw new ListEmpetyException();
        }

        T Element = this.array[--size];
        this.array[size] = null;

        this.modCount++;
        return Element;
    }

    /**
     *Function used to remove an element that is passed as a
     * parameter to remove from our list, for this we use the find function to make it easier
     *
     * @param element is the element of the list that we want to remove
     * @return
     */
    @Override
    public T remove(T element) throws ListEmpetyException {
        if (isEmpty()) {
            throw new ListEmpetyException();
        }

        int index = this.find(element);

        if (index == -1) {
            throw new NotFindElement();
        }

        T remove = this.array[index];

        for (int i = index; i < this.size - 1; i++) {
              array[i] = array[i+1];
        }
        this.array[--this.size] = null;

        this.modCount++;
        return remove;
    }

    /**
     * Function used for check a first element in the list
     *
     * @return the first element the list
     */
    @Override
    public T first() throws  ListEmpetyException {
        if (isEmpty()) {
            throw new ListEmpetyException();
        }
        return this.array[0];
    }

    /**
     * Function used for check a last element in the list
     *
     * @return the last element in the list
     */
    @Override
    public T last() throws  ListEmpetyException {
        if (isEmpty()) {
            throw new ListEmpetyException();
        }
        return this.array[size - 1];
    }

    /**
     *function used to check if the target passed in the parameter
     * exists in the list
     *
     * @param target is the element we want to see if it exists in the list
     * @return true if contains
     */
    @Override
    public boolean contains(T target) {
        return find(target) == 1;
    }

    /**
     * Function used for verify if the list is empty
     *
     * @return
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
     * Function used for create the Iterator for my list / collecion
     *
     * @return Intern Iterator
     */
    @Override
    public Iterator<T> iterator() {
        return new MyIterator<T>();
    }

    /**
     * Function used for transform list in the visibly string
     *
     * @return List in the string
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");

        for (int i = 0; i < size; i++) {
            sb.append(array[i]);
            if (i < size - 1) {
                sb.append(", ");
            }
        }

        sb.append("]");
        return sb.toString();
    }


    /*
    *  Class inner MyIterator  for the Iterator to have access to our collection
    * so as not to make our collection known to other classes, for this we created
    * this class and implemented Iterator
    */
    private class MyIterator <E> implements Iterator<E>{

        private int ExpetedModcount ;
        private int Current;
        private boolean okToRemove;


        /**
         * Constructor Iterator
         */
        private MyIterator () {
            this.ExpetedModcount = modCount;
            this.okToRemove = false;
            this.Current = 0;

        }
        //Override for the interface Iterator

        /**
         * Function used for browse the collection
         *
         * @return if has next element
         */
        @Override
        public boolean hasNext() throws ExpectedModcountDifModcountException{
            if (this.ExpetedModcount != modCount) {
                throw new ExpectedModcountDifModcountException();
            }
            return Current < size;
        }

        /**
         * Function used for return the next element in the collection
         *
         * @return next element
         */
        @Override
        public E next() throws NotHasNextException{
            if (!hasNext()) {
                throw new NotHasNextException();
            }

            okToRemove = true;

            return (E) array[Current++];
        }

        /**
         * Function used for remove an element in the collection
         * 
         * @throws ExpectedModcountDifModcountException if modcounts are different
         * @throws ElementNotOkToRemove if element is not ok to remove
         */
        @Override
        public void remove() throws ExpectedModcountDifModcountException ,ElementNotOkToRemove{
            if (this.ExpetedModcount != modCount) {
                throw new ExpectedModcountDifModcountException();
            }

            if (!okToRemove) {
                throw new ElementNotOkToRemove();
            }


            ArrayList.this.remove(array[Current-1]);
            Current --;
            ExpetedModcount++;
            okToRemove = false;


        }
    }

}

