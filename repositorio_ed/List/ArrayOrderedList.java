package repositorio_ed.List;

import repositorio_ed.Exceptions.*;
import repositorio_ed.Interfaces.OrderedListADT;

public class ArrayOrderedList<T> extends ArrayList<T> implements OrderedListADT<T> {

    /*
    *As the function is extending ArrayList and this is abstract,
    * then in the constructors of the subclasses we use super
     */
    public ArrayOrderedList() {
        super();
    }

    public ArrayOrderedList(int initialCapacity) {
        super(initialCapacity);
    }


    /**
     *Function used to add an element to our ordered list, the element to be added
     *  must be comparable to add correctly
     *
     * @param element to add in Order List , need the comparable element
     */
    @Override
    public void add(Comparable<T> element) throws ELementNullException {

        if (element == null){
            throw new ELementNullException();
        }

        if (size == array.length) {
            expandArray();
        }

        int i = 0;

        while (i < size && element.compareTo(array[i]) > 0) {
            i++;
        }

        for (int j = size; j > i; j--) {
            array[j] =  array[j - 1];
        }

        array[i] = (T) element;
        size++;
        modCount++;


    }
}
