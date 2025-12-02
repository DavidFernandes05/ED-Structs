package repositorio_ed.Interfaces;
/*
 * Interface defining the operations for a stack.
 */
public interface StackADT<T> {

    /*
     * Additional method to push an element onto the stack.
     */
   public void push(T element);

    /*
     * Additional method to pop an element from the stack.
     */
    public T pop();

    /*
     * Additional method to peek at the top element of the stack.
     */
    public T peek();

    /*
     * Additional method to check if the stack is empty.
     */
    public boolean isEmpty();

    /*
     * Additional method to get the current size of the stack.
     */
    public int size();
}
