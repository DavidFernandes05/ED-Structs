package repositorio_ed.Stack;

import repositorio_ed.Exceptions.*;
import repositorio_ed.Interfaces.SmackStackADT;

public class ArraySmackStack<T> extends ArrayStack<T> implements SmackStackADT<T> {

   public ArraySmackStack() {
        super();
    }


    /**
     * Function used for remove last element in the Stack
     * @return the last element in the Stack
     */
    @Override
    public T Smack() {
        if (isEmpty()) {
            throw new ListEmpetyException();
        }
        T element = stack [0] ;

        for (int i = 1; i < top; i++) {
            stack [i-1] = stack [i] ;
        }
        stack[--top] = null;
        return element;
    }
}
