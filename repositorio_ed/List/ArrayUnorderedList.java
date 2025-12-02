package repositorio_ed.List;

import repositorio_ed.Exceptions.*;
import repositorio_ed.Interfaces.UnorderedListADT;

public class ArrayUnorderedList <T> extends ArrayList<T> implements UnorderedListADT<T> {

    /*
     *As the function is extending ArrayList and this is abstract,
     * then in the constructors of the subclasses we use super
     */

    public ArrayUnorderedList() {
        super();
    }
    
    public ArrayUnorderedList(int initialCapacity) {
        super(initialCapacity);
    }

    /**
     *Function used for add element in the front the list
     *
     * @param element to add to the front of my list
     */
    @Override
    public void addToFront(T element) throws ELementNullException{

        if (size == array.length ) {
            expandArray();
        }

        if (element == null) {
            throw new ELementNullException();
        }

        for (int j = size; j > 0; j--) {
            array[j] = array[j - 1];
        }
        array[0] = element;
        size++;
        modCount++;

    }

    /**
     *Function used for add element in the rear the list
     *
     * @param element to add to the rear of my list
     */
    @Override
    public void addToRear(T element) throws ELementNullException{

        if (size == array.length ) {
            expandArray();
        }

        if (element == null) {
            throw new ELementNullException();
        }

        array[ size++] = element;
        modCount++;


    }

    /**
     *Function used to add an element after another element
     * (target)
     *
     * @param element that we want to add to our list
     * @param target is where we want to add the element
     */
    @Override
    public void addAfter(T element, T target) throws NotFindElement, ELementNullException {

        if (size == array.length ) {
            expandArray();
        }

        if (element == null || target == null) {
            throw new NotFindElement();
        }


        int indexT = find(target);

        if(indexT == -1){
            throw new ELementNullException();
        }

        for  (int j = size; j > indexT; j--) {
            array[j] = array[j - 1];
        }

        array[indexT+1] = element;
        size++;
        modCount++;

    }
}
