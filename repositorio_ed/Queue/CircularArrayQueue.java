package repositorio_ed.Queue;

import repositorio_ed.Exceptions.*;
import repositorio_ed.Interfaces.QueueADT;

/**
 * Class implements a queue whit a circularArray
 */

public class CircularArrayQueue <T> implements QueueADT<T>{
    /**
     * Consts used for the array's size
     */
    private static final int DEFAULT_CAPACITY = 10;
    private static int EXTEND_CAPACITY = 2;

    /**
     * Variables used for count size and control the array
     */
    private int front, rear , size ;
    private T[] arrayQueue;

    /**
     * Counstructor for created array whith a default size
     */
    public CircularArrayQueue(){
        this(DEFAULT_CAPACITY);
    }

    /**
     * Constructor for created array with a specific capacity
     * @param capacity
     */
    public CircularArrayQueue(int capacity){
        arrayQueue = (T[]) new Object[capacity];
        front = 0;
        rear = 0;
        size = 0;
    }

    /**
     * Function used for expand array
     */
    private void ExpandArrayCircular(){
        T[] newArray = (T[]) new Object[arrayQueue.length * EXTEND_CAPACITY];

        for(int i = 0; i < size; i++){
            // Copia do 'front' lógico, usando o módulo (%) para dar a volta se necessário
            newArray[i] = arrayQueue[(front + i) % arrayQueue.length];
        }

        arrayQueue = newArray;
        front = 0;      // O início volta a ser o índice 0
        rear = size;
    }

    /**
     * Implemented function of the interface so we can add an element
     * that is as a parameter to our queue, remembering that to add to
     * a queue we always add it at the end, that is, at the rear.
     * @param element
     */
    @Override
    public void enqueue(T element) {
        if (size == arrayQueue.length){
            ExpandArrayCircular();
        }

        this.arrayQueue[rear] = element;

        this.rear = (rear + 1) % arrayQueue.length;

        this.size++;
    }

    /**
     * Implemented function of the interface to delete the first element the queue
     * @return Element
     * @throws ListEmpetyException
     */
    @Override
    public T dequeue() throws ListEmpetyException {
        if (size == 0){
            throw new ListEmpetyException();
        }

        T element = arrayQueue[front];
        this.arrayQueue[front] = null;

        this.front = (front + 1) % arrayQueue.length;
        this.size--;

        return element ;
    }

    /**
     * Implementation of the function that is in the interface to
     * visualize which is the first element of the queue
     *
     * @return First element the queue
     * @throws ListEmpetyException
     */
    @Override
    public T first()  throws ListEmpetyException {
        if (size == 0){
            throw new ListEmpetyException();
        }

        return this.arrayQueue[front];
    }

    /**
     * Implementation of the function that is in the interface to
     * verify if the queue is empety or not
     *
     * @return size
     */
    @Override
    public boolean isEmpty() {
        return this.size == 0;
    }

    /**
     * Implemention of thr function that is in the interface to
     * return the size of queue
     *
     * @return size
     */
    @Override
    public int size() {
        return this.size;
    }

    /**
     * Function that returns a string representation of the queue
     *
     * @return String
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Fila: [");

        for (int i = 0; i < size; i++) {
            sb.append(arrayQueue[(front + i) % arrayQueue.length]);
            if (i < size - 1) {
                sb.append(", ");
            }
        }

        sb.append("]");
        return sb.toString();
    }
}
