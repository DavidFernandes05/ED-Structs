package repositorio_ed.Stack;

import repositorio_ed.Exceptions.*;
import repositorio_ed.Interfaces.StackADT;


public class ArrayStack <T> implements StackADT<T> {
    /** Array to store stack elements */
    protected T[] stack;

    /** Index of the next available position (top of stack) */
    protected int top;

    /** Default initial capacity of the stack */
    protected static final int DEFAULT_CAPACITY = 100;

    /**
     * Constructs an empty stack with default capacity.
     */
    public ArrayStack() {
        stack = (T[]) new Object[DEFAULT_CAPACITY];
        top = 0;
    }

    /**
     * Adds an element to the top of the stack.
     * Expands capacity if the stack is full.
     *
     * @param element the element to be pushed onto the stack
     */
    @Override
    public void push(T element) {
        if (top == stack.length) {
            expandCapacity();
        }

        stack[top++] = element;
    }

    /**
     * Removes and returns the top element of the stack.
     *
     * @return the element removed from the top of the stack
     * @throws IllegalStateException if the stack is empty
     */
    @Override
    public T pop()  throws ListEmpetyException {
        if (isEmpty()) {
            throw new ListEmpetyException();
        }

        top--;
        T element = stack[top];
        stack[top] = null;

        return element;
    }

    /**
     * Returns the top element of the stack without removing it.
     *
     * @return the element at the top of the stack
     * @throws IllegalStateException if the stack is empty
     */
    @Override
    public T peek()  throws ListEmpetyException {
        if (isEmpty()) {
            throw new ListEmpetyException();
        }

        return stack[top - 1];
    }

    /**
     * Checks if the stack is empty.
     *
     * @return true if the stack is empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return top == 0;
    }

    /**
     * Returns the number of elements in the stack.
     *
     * @return the size of the stack
     */
    @Override
    public int size() {
        return top;
    }

    /**
     * Doubles the capacity of the stack array when it is full.
     */
    private void expandCapacity(){
        T[] StackLarge = (T[]) new Object[stack.length * 2];
        for(int i = 0; i < stack.length; i++){
            StackLarge[i] = stack[i];
        }
        stack = StackLarge;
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
        for (int i = top - 1; i >= 0; i--) {
            sb.append(stack[i]);
            if (i > 0) {
                sb.append(",");
            }
        }
        sb.append("]");

        return sb.toString();
    }

}
