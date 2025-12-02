package repositorio_ed.List;

import repositorio_ed.Interfaces.OrderedListADT;
import repositorio_ed.Node.DoubleNode;

public class OrderCircularDoubleLinkedList<T extends Comparable<T>>
        extends CircularDoubleLinkedList<T> implements OrderedListADT<T> {

    @Override
    public void add(Comparable<T> element) {
        if (element == null) {
            throw new IllegalArgumentException("Element cannot be null");
        }

        // Novo nó
        DoubleNode<T> newNode = new DoubleNode<>((T) element);

        // Caso 1: Lista vazia
        if (head == null) {
            head = newNode;
            tail = newNode;
            head.setNext(head);
            head.setPrv(head);
        } else {
            DoubleNode<T> current = head;
            boolean inserted = false;

            do {
                // Inserir antes do primeiro elemento maior ou igual
                if (element.compareTo(current.getElement()) <= 0) {
                    DoubleNode<T> prev = current.getPrv();

                    newNode.setNext(current);
                    newNode.setPrv(prev);
                    prev.setNext(newNode);
                    current.setPrv(newNode);

                    // Atualiza head se for inserido no início
                    if (current == head) {
                        head = newNode;
                    }

                    inserted = true;
                    break;
                }

                current = current.getNext();
            } while (current != head);

            // Caso 2: Inserir no final (maior elemento)
            if (!inserted) {
                DoubleNode<T> prev = tail;
                newNode.setNext(head);
                newNode.setPrv(prev);
                prev.setNext(newNode);
                head.setPrv(newNode);
                tail = newNode;
            }
        }

        size++;
        modCount++;
    }
}
