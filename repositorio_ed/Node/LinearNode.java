package repositorio_ed.Node;


public class LinearNode<T> {

    /** The element stored in this node */
    private T element;

    /** A reference to the next node in the linked structure */
    private LinearNode<T> next;

    /**
     * Creates an empty node with both element and next set to {@code null}.
     */
    public LinearNode() {
        this.element = null;
    }

    /**
     * Creates a node storing the specified element.
     * The {@code next} reference is initialized as {@code null}.
     *
     * @param element the element to be stored in this node
     */
    public LinearNode(T element) {
        this.element = element;
        next = null;
    }

    /**
     * Returns the element stored in this node.
     *
     * @return the element contained in this node
     */
    public T getElement() {
        return this.element;
    }

    /**
     * Updates the element stored in this node.
     *
     * @param element the new element to store
     */
    public void setElement(T element) {
        this.element = element;
    }

    /**
     * Returns a reference to the next node in the list.
     *
     * @return the next node, or {@code null} if none
     */
    public LinearNode<T> getNext() {
        return this.next;
    }

    /**
     * Updates the reference to the next node in the list.
     *
     * @param next the node that should follow this one
     */
    public void setNext(LinearNode<T> next) {
        this.next = next;
    }


}

