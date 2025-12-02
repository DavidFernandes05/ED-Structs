package repositorio_ed.List;

import repositorio_ed.Interfaces.OrderedListADT;
import repositorio_ed.Node.DoubleNode;



public class DoubleLinkedOrderedList<T> extends DoubleLinkedList<T> implements OrderedListADT<T> {

    /*
     *As the function is extending DoubleLinkedList and this is abstract,
     * then in the constructors of the subclasses we use super
     */
   public DoubleLinkedOrderedList() {
       super();
   }

    /**
     *Function used to add an element to our ordered list, the element to be added
     *  must be comparable to add correctly
     * @param element to add in Order List , need the comparable element
     */
    @Override
    public void add(Comparable<T> element) {
       
        DoubleNode <T> newNode = new DoubleNode<T>((T) element);

        if(head==null){
            tail=newNode;
            head=newNode;
        }else {
            DoubleNode<T> current = head;
            while (current != null && ((Comparable<T>) current.getElement()).compareTo((T) element) < 0) {
                current = current.getNext();
            }
            if (current == head) {
                newNode.setNext(head);
                head.setPrv(newNode);
                head = newNode;
            } else if (current == null) {
                tail.setNext(newNode);
                newNode.setPrv(tail);
                tail = newNode;
            }else{
                DoubleNode<T> previous = current.getPrv();
                previous.setNext(newNode);
                newNode.setPrv(previous);
                newNode.setNext(current);
                current.setPrv(newNode);
            }



        }

        size++;
        modCount++;

    }
}
