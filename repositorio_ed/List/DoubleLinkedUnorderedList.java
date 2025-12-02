package repositorio_ed.List;

import repositorio_ed.Exceptions.*;
import repositorio_ed.Interfaces.UnorderedListADT;
import repositorio_ed.Node.DoubleNode;

public class DoubleLinkedUnorderedList <T> extends DoubleLinkedList <T> implements UnorderedListADT<T> {

    /*
     *As the function is extending DoubleLinkedList and this is abstract,
     * then in the constructors of the subclasses we use super
     */
    public  DoubleLinkedUnorderedList() {
        super();
    }


    /**
     *Function used for add element in the front the list
     *
     * @param element to add to the front of my list
     */
    @Override
    public void addToFront(T element) {
        DoubleNode<T> newNode = new DoubleNode<>(element);
        if  (head==null){
            head =  newNode;
            tail=newNode;
        }else {
            newNode.setNext(head);
            head.setPrv(newNode);
            head = newNode;
        }
        this.size++;
        modCount++;
    }

    /**
     *Function used for add element in the rear the list
     *
     * @param element to add to the rear of my list
     */
    @Override
    public void addToRear(T element) {
        DoubleNode<T> newNode = new DoubleNode<>(element);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.setNext(newNode);
            newNode.setPrv(tail);
            tail = newNode;
        }

        this.size++;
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
    public void addAfter(T element, T target) {
        if (head == null) {
            throw new HeadNullException();
        }
        DoubleNode<T> current = head;


        while (current != null && !current.getElement().equals(target)) {
            current = current.getNext();
        }

        if (current == null) {
            throw new NodeNullException();
        }

        DoubleNode<T> newNode = new DoubleNode<>(element);
        newNode.setPrv(current);
        newNode.setNext(current.getNext());

        if (current.getNext() != null) {
            current.getNext().setPrv(newNode);
        } else {

            tail = newNode;
        }

        current.setNext(newNode);
        this.size++;
        modCount++;
    }
}
