package repositorio_ed.List;

import repositorio_ed.Interfaces.OrderedListADT;
import repositorio_ed.Node.LinearNode;

public class OrderCricularLinkedList<T extends Comparable<T>>
        extends CircularLinkedList<T> implements OrderedListADT<T> {

    /**
     * Adiciona um elemento à lista na posição correta para manter a ordenação.
     * @param element O elemento a adicionar (deve ser Comparável)
     */
    @Override
    public void add(Comparable<T> element) {
        if (element == null) {
            throw new IllegalArgumentException("Elemento não pode ser nulo");
        }

        LinearNode<T> newNode = new LinearNode<>((T) element);

        // CASO 1: Lista Vazia
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
            tail.setNext(head); // Fecha o círculo
        }
        // CASO 2: Inserir no Início (Elemento é menor que o head atual)
        else if (element.compareTo(head.getElement()) < 0) {
            newNode.setNext(head);
            head = newNode;
            tail.setNext(head); // Atualiza a referência do tail para o novo head
        }
        // CASO 3: Inserir no Meio ou no Fim
        else {
            LinearNode<T> current = head;
            LinearNode<T> previous = null;
            boolean inserted = false;

            // Percorrer a lista até encontrar o ponto de inserção ou dar a volta completa
            do {
                if (element.compareTo(current.getElement()) < 0) {
                    // Encontrou um elemento maior, insere antes dele (entre previous e current)
                    previous.setNext(newNode);
                    newNode.setNext(current);
                    inserted = true;
                    break;
                }
                previous = current;
                current = current.getNext();
            } while (current != head);

            // CASO 4: Inserir no Fim (é maior que todos os existentes)
            if (!inserted) {
                tail.setNext(newNode);
                tail = newNode;
                tail.setNext(head); // Mantém a circularidade
            }
        }

        size++;
        
    }
}