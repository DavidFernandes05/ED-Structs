    package repositorio_ed.Queue;

    /**
     * Class LinkedQueue implements queue with nodes
     */

    import repositorio_ed.Exceptions.*;
    import repositorio_ed.Interfaces.QueueADT;
    import repositorio_ed.Node.LinearNode;

    public class LinkedQueue <T> implements QueueADT<T> {

        /**
         * Create the nodes front and rear for control the start and end of queue
         */
        private LinearNode<T> front;
        private LinearNode<T> rear;

        /**
         * Create int variable for size of queue
         */
        private int size;


        /**
         * Contructor LinkedQueue where put nodes in null and size 0
         */
        public LinkedQueue() {
            this.front = null;
            this.rear = null;
            this.size = 0;
        }

        /**
         * Implemented function of the interface so we can add an element
         * that is as a parameter to our queue, remembering that to add to
         * a queue we always add it at the end, that is, at the rear
         * @param element
         */
        @Override
        public void enqueue(T element) {
            LinearNode<T> node = new LinearNode<>(element);

            if (size == 0) {
                this.front =  node;
            } else {
                rear.setNext(node);
            }

           this.rear = node;

            this.size++;
        }

        /**
         * Implemented function of the interface to delete the first element the queue
         * @return Element
         * @throws ListEmpetyException
         */
        @Override
        public  T dequeue() throws ListEmpetyException {
            if (isEmpty()) {
                throw new ListEmpetyException();
            }

            T Element = this.front.getElement();

            this.front = front.getNext();

            this.size--;

            if (this.size == 0) {
                this.rear = null;
            }

            return Element;
        }

        /**
         * Implementation of the function that is in the interface to
         * visualize which is the first element of the queue
         *
         * @return First element the queue
         * @throws ListEmpetyException
         */
        @Override
        public T first() throws ListEmpetyException {
            if (isEmpty()) {
                throw new ListEmpetyException();
            }

            return this.front.getElement();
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
            LinearNode<T> current = front;
            while (current != null) {
                sb.append(current.getElement()).append(" ");
                current = current.getNext();
            }
            return sb.toString().trim();
        }
    }
