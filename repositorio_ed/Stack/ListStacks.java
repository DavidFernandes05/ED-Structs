package repositorio_ed.Stack;

import repositorio_ed.Interfaces.StackADT;
import repositorio_ed.Node.LinearNode;

/**
 * A generic stack implementation using a singly linked list.
 *
 * @param <T> the type of elements held in this stack
 */
public class ListStacks<T> implements StackADT<T> {

    /** Reference to the top node of the stack */
    private LinearNode<T> top;

    /** Number of elements in the stack */
    private int size;

    /**
     * Constructs an empty stack.
     */
    public ListStacks() {
        top = null;
        size = 0;
    }

    /**
     * Adds an element to the top of the stack.
     *
     * @param element the element to be pushed onto the stack
     */
    @Override
    public void push(T element) {
        LinearNode<T> newNode = new LinearNode<>(element);
        newNode.setNext(top);
        top = newNode;
        size++;
    }

    /**
     * Removes and returns the top element of the stack.
     *
     * @return the element removed from the top of the stack
     * @throws IllegalStateException if the stack is empty
     */
    @Override
    public T pop()  throws IllegalStateException {
        if (top == null) {
            throw new IllegalStateException("Stack is empty");
        }
        T element = top.getElement();
        top = top.getNext();
        size--;
        return element;
    }

    /**
     * Returns the top element of the stack without removing it.
     *
     * @return the element at the top of the stack
     * @throws IllegalStateException if the stack is empty
     */
    @Override
    public T peek()  throws IllegalStateException {
        if (top == null) {
            throw new IllegalStateException("Stack is empty");
        }
        return top.getElement();
    }

    /**
     * Checks if the stack is empty.
     *
     * @return true if the stack is empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return  size == 0;

    }

    /**
     * Returns the number of elements in the stack.
     *
     * @return the size of the stack
     */
    @Override
    public int size() {
        return size;
    }
    /**
     * Returns a string representation of the stack.
     * The elements are listed from top to bottom, enclosed in square brackets.
     *
     * Example: {@code Stack: [topElement, ..., bottomElement]}
     *
     * @return a string showing the elements of the stack
     */
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Stack: [");
        LinearNode<T> current = top;
        while (current != null) {
            sb.append(current.getElement());
            if (current.getNext() != null) {
                sb.append(",");
            }
            current = current.getNext();
        }
        sb.append("]");
        return sb.toString();
    }

}
