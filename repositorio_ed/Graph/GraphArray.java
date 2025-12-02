package repositorio_ed.Graph;

import repositorio_ed.Interfaces.GraphADT;
import repositorio_ed.List.ArrayUnorderedList;
import repositorio_ed.Queue.LinkedQueue;
import repositorio_ed.Stack.*;
import repositorio_ed.Exceptions.*;
import java.util.Iterator;




public class GraphArray <T> implements GraphADT<T> {


    protected final int DEFAULT_CAPACITY = 10;
    protected final int INCREMENT = 2;
    protected int numVertices; 
    protected boolean[][] adjMatrix; 
    protected T[] vertices;


    /**
     * Creates an empty graph.
     */
    public GraphArray () {
        numVertices = 0;
        this.adjMatrix = new boolean[DEFAULT_CAPACITY][DEFAULT_CAPACITY];
        this.vertices = (T[])(new Object[DEFAULT_CAPACITY]);
    }


    /**
     * Checks if the index is valid
     *
     * @param index used for validate
     */
    protected boolean indexIsValid (int index) {
        return (index >= 0 && index < this.numVertices);
    }

    /**
    * Find Index of vertex
     *
     * @param vertex used for search
    */
    protected int getIndex (T vertex) {
        for  (int i = 0; i < this.numVertices; i++) {
            if (vertices[i].equals(vertex)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Expand double Array Capacity
     */
    protected void expandCapacity () {
        T[] newVertices = (T[])(new Object[this.vertices.length * INCREMENT]);
        boolean [][] newadjMatrix = new boolean[vertices.length * 2][vertices.length * 2];
        for (int i = 0; i < this.vertices.length; i++) {
            for  (int j = 0; j < this.vertices.length; j++) {
                newadjMatrix[i][j] = adjMatrix[i][j];
            }
            newVertices[i] = this.vertices[i];
        }
        this.vertices = newVertices;
        this.adjMatrix = newadjMatrix;
    }

    /**
     * Inserts an edge between two vertices of the graph.
     *
     * @param vertex1 the first vertex
     * @param vertex2 the second vertex
     */
    @Override
    public void addEdge(T vertex1, T vertex2) {
        addEdge (getIndex(vertex1), getIndex(vertex2));
    }

    /**
     * Inserts an edge between two vertices of the graph.
     *
     * @param index1 the first index
     * @param index2 the second index
     */
    public void addEdge (int index1, int index2) {
        if (indexIsValid(index1) && indexIsValid(index2)) {
            adjMatrix[index1][index2] = true;
        }
    }


    /**
     * Adds a vertex to the graph, expanding the capacity of the graph
     * if necessary. It also associates an object with the vertex.
     *
     * @param vertex the vertex to add to the graph
     */
    @Override
    public void addVertex (T vertex) {
        if (numVertices == vertices.length) {
            expandCapacity();
        }
        vertices[numVertices] = vertex;
        for (int i = 0; i <= numVertices; i++) {
            adjMatrix[numVertices][i] = false;
            adjMatrix[i][numVertices] = false;
        }
        numVertices++;
    }

    /**
     * Removes a vertex from the graph.
     *
     * @param vertex the vertex to remove from the graph
     */
    @Override
    public void removeVertex(T vertex) {
        int index = getIndex(vertex);
        if (index == -1) {
            throw new IndexNotFoundException();
        }
        removeVertex(index);
    }

    /**
     * Removes a vertex from the graph.
     * @param index the index to remove from the graph
     */
    protected void removeVertex (int index) {
        if  (!indexIsValid(index)) {
            throw new IndexInvalidException();
        }
        for (int i = index; i < numVertices-1; i++) {
            vertices[i] = vertices[i + 1];
        }
        vertices[numVertices - 1] = null;

        for (int i = index; i < numVertices-1; i++) {
            for (int j = 0; j < numVertices; j++) {
                adjMatrix[i][j] = adjMatrix[i + 1][j];
            }
        }

        for (int i = 0; i < numVertices; i++) {
            for (int j = index; j < numVertices - 1; j++) {
                adjMatrix[i][j] = adjMatrix[i][j + 1];
            }
        }
        numVertices--;

    }


    /**
     * Removes an edge between two vertices of the graph.
     * @param vertex1 the first vertex
     * @param vertex2 the second vertex
     */
    @Override
    public void removeEdge(T vertex1, T vertex2) {
        removeEdge(getIndex(vertex1), getIndex(vertex2));
    }

    /**
     * Removes an edge between two vertices of the graph.
     * @param index1 the first index
     * @param index2 the second index
     */
    public void removeEdge (int index1, int index2) {
        if  (!indexIsValid(index1) || !indexIsValid(index2)) {
            throw new IndexInvalidException();
        }
        adjMatrix[index1][index2] = false;
    }

    /**
     * Returns an iterator that performs a breadth first search
     * traversal starting at the given index.
     *
     * @param startVertex the index to begin the search traversal from
     * @return an iterator that performs a breadth first traversal
     */
    @Override
    public Iterator iteratorBFS(T startVertex) {
        
        return this.iteratorBFS(getIndex(startVertex));
    }

    /**
     * Returns an iterator that performs a breadth first search
     * traversal starting at the given index.
     *
     * @param startIndex the index to begin the search traversal from
     * @return an iterator that performs a breadth first traversal
     */
    public Iterator iteratorBFS (int startIndex){

        Integer x;
        LinkedQueue<Integer> traversalQueue = new LinkedQueue<Integer>();
        ArrayUnorderedList<T> resultList = new ArrayUnorderedList<T>();

        if (!indexIsValid(startIndex)){
            return resultList.iterator();
        }

        boolean[] visited = new boolean[numVertices];

        for (int i = 0; i < numVertices; i++){
            visited[i] = false;
        }

        traversalQueue.enqueue(startIndex);   
        visited[startIndex] = true;

        while (!traversalQueue.isEmpty()) {
            
            x = traversalQueue.dequeue();
            resultList.addToRear(vertices[x.intValue()]);

            for (int i = 0; i < numVertices; i++){
            
                if (adjMatrix[x.intValue()][i] && !visited[i]){
                    traversalQueue.enqueue(i);
                    visited[i] = true;
                }
            
            }
        }
        
        return resultList.iterator();
    }

    /*
     * Returns an iterator that performs a breadth first search
     * traversal starting at the given index.
     *
     * @param startIndex the index to begin the search traversal from
     * @return an iterator that performs a breadth first traversal
     */
    @Override
    public Iterator iteratorDFS(T startVertex) {
       
        return this.iteratorDFS(getIndex(startVertex));
    }

    /**
     * Returns an iterator that performs a depth first search
     * traversal starting at the given index.
     *
     * @param startIndex the index to begin the search traversal from
     * @return an iterator that performs a depth first traversal
     */
    public Iterator<T> iteratorDFS(int startIndex) {
        
        Integer x;
        boolean found;
        ListStacks<Integer> traversalStack = new ListStacks<Integer>();
        ArrayUnorderedList<T> resultList = new ArrayUnorderedList<T>();
        boolean[] visited = new boolean[numVertices];

        if (!indexIsValid(startIndex)) {
            return resultList.iterator();
        }

        for (int i = 0; i < numVertices; i++) {
            visited[i] = false;
        }

        traversalStack.push(startIndex);
        resultList.addToRear(vertices[startIndex]);
        visited[startIndex] = true;
        
        while (!traversalStack.isEmpty()) {
            x = traversalStack.peek();
            found = false;
            
            for (int i = 0; (i < numVertices) && !found; i++) {
                if (adjMatrix[x.intValue()][i] && !visited[i]) {
                    traversalStack.push(i);
                    resultList.addToRear(vertices[i]);
                    visited[i] = true;
                    found = true;
                }
            }

            if (!found && !traversalStack.isEmpty()) {
                traversalStack.pop();
            }
        }

        return resultList.iterator();
    }

    /**
     * Returns an iterator that finds the shortest path between two vertices
     * using Breadth-First Search (BFS).
     *
     * @param startVertex the starting vertex
     * @param targetVertex the target vertex
     * @return an iterator that contains the shortest path from startVertex to targetVertex
     */
    @Override
    public Iterator iteratorShortestPath(T startVertex, T targetVertex) {
        return iteratorShortestPath(getIndex(startVertex), getIndex(targetVertex));
    }

    /**
     * Returns an iterator that finds the shortest path between two vertices
     * using Breadth-First Search (BFS).
     *
     * @param startIndex the starting index
     * @param targetIndex the target index
     * @return an iterator that contains the shortest path from startIndex to targetIndex
     */
    public Iterator iteratorShortestPath (int startIndex, int targetIndex) {
        ArrayUnorderedList<T> resultList = new ArrayUnorderedList<T>();

        if (!indexIsValid(startIndex) || !indexIsValid(targetIndex))
            return resultList.iterator();

        if (startIndex == targetIndex) {
            resultList.addToRear(vertices[startIndex]);
            return resultList.iterator();
        }

        LinkedQueue<Integer> traversalQueue = new LinkedQueue<Integer>();
        boolean[] visited = new boolean[numVertices];

        int[] predecessor = new int[numVertices];

        for (int i = 0; i < numVertices; i++) {
            visited[i] = false;
            predecessor[i] = -1; 
        }

        visited[startIndex] = true;
        traversalQueue.enqueue(startIndex);

        boolean found = false;

        while (!traversalQueue.isEmpty() && !found) {
            Integer x = traversalQueue.dequeue();

            if (x.intValue() == targetIndex) {
                found = true;
                break;
            }

            for (int i = 0; i < numVertices; i++) {
                
                if (adjMatrix[x.intValue()][i] && !visited[i]) {
                    visited[i] = true;
                    predecessor[i] = x; 
                    traversalQueue.enqueue(i);

                    if (i == targetIndex) {
                        found = true;
                        break;
                    }
                }
            }
        }

        if (!found) {
            return resultList.iterator(); 
        }

        ListStacks<Integer> pathStack = new ListStacks<Integer>();

        int current = targetIndex;
    
        while (current != -1) {
            pathStack.push(current);
            current = predecessor[current];
        }

        while (!pathStack.isEmpty()) {
            Integer vertexIndex = pathStack.pop();
            resultList.addToRear(vertices[vertexIndex]);
        }

        return resultList.iterator();
    }

    /**
     * Checks if the graph is connected.
     * @return true if the graph is connected, false otherwise
     */
    @Override
    public boolean isConnected() {
        boolean result = false;
        if (!isEmpty()) {
            Iterator<T> it = iteratorBFS(vertices[0]);
            int count = 0;
            while (it.hasNext()) {
                it.next();
                count++;
            }
            result = (count == numVertices);
        }

        return result;
    }

    /**
     * Checks if the graph is empty.
     * @return true if the graph is empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return this.numVertices == 0;
    }

    /**
     * Returns the number of vertices in the graph.
     * @return the number of vertices in the graph
     */
    @Override
    public int size() {
        return this.numVertices;
    }

    /**
     *  Returns a string representation of the graph.
     *  @return a string representation of the graph
     */
    @Override
    public String toString() {
        if (numVertices == 0) return "Grafo Vazio";

        StringBuilder sb = new StringBuilder();
        sb.append("Matriz de Adjacência:\n   ");

        for (int i = 0; i < numVertices; i++) {
            sb.append(vertices[i]).append(" ");
        }
        sb.append("\n");

        for (int i = 0; i < numVertices; i++) {
            sb.append(vertices[i]).append(": ");
            for (int j = 0; j < numVertices; j++) {
                sb.append(adjMatrix[i][j] ? "1 " : "0 ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
