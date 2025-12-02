package repositorio_ed.Graph;

import repositorio_ed.Heap.LinkedHeap;
import repositorio_ed.Interfaces.NetworkADT;

public class NetworkArray <T> extends GraphArray <T> implements NetworkADT<T> {

    protected double[][] adjMatrix;

    /**
     * Creates network graph.
     */
    public NetworkArray () {
        numVertices = 0;
        this.adjMatrix = new double[DEFAULT_CAPACITY][DEFAULT_CAPACITY];
        this.vertices = (T[]) (new Object[DEFAULT_CAPACITY]);
        //Start all weights as INFINITY
        initAdjMatrix();
    }

    /**
     * Auxiliary method to initialize the adjacency matrix with INFINITY values
     */
    private void initAdjMatrix() {
        for (int i = 0; i < adjMatrix.length; i++) {
            for (int j = 0; j < adjMatrix.length; j++) {
                adjMatrix[i][j] = Double.POSITIVE_INFINITY;
            }
        }
    }

    /**
     * Expands the capacity of the adjacency matrix when needed
     */
    @Override
    protected void expandCapacity() {

        super.expandCapacity();

        double[][] newAdjMatrix = new double[vertices.length][vertices.length];

        for (int i = 0; i < numVertices; i++) {
            for (int j = 0; j < numVertices; j++) {
                newAdjMatrix[i][j] = adjMatrix[i][j];
            }
        }

        for (int i = 0; i < newAdjMatrix.length; i++) {
            for (int j = 0; j < newAdjMatrix.length; j++) {
                if (i >= numVertices || j >= numVertices) {
                    newAdjMatrix[i][j] = Double.POSITIVE_INFINITY;
                }
            }
        }
        this.adjMatrix = newAdjMatrix;
    }


    /**
     * Method to add a vertex to the network.
     * @param vertex the vertex to be added
     */
    @Override
    public void addVertex(T vertex) {

        if (numVertices == vertices.length) {
            expandCapacity();
        }

        super.addVertex(vertex);

        for (int i = 0; i < numVertices; i++) {
            adjMatrix[numVertices - 1][i] = Double.POSITIVE_INFINITY;
            adjMatrix[i][numVertices - 1] = Double.POSITIVE_INFINITY;
        }
    }

    /**
     * Method to remove a vertex from the network.
     * @param vertex the vertex to be removed
     */
    @Override
    public void removeVertex(T vertex) {
        removeVertex(getIndex(vertex));
    }

    /**
     *  Method to remove a vertex from the network by index.
     * @param index the index of the vertex to be removed
     */
    protected void removeVertex(int index) {
        if (!indexIsValid(index)) {
            return;
        }

        for (int i = index; i < numVertices - 1; i++) {
            for (int j = 0; j < numVertices; j++) {
                adjMatrix[i][j] = adjMatrix[i + 1][j];
            }
        }
        for (int i = 0; i < numVertices; i++) {
            for (int j = index; j < numVertices - 1; j++) {
                adjMatrix[i][j] = adjMatrix[i][j + 1];
            }
        }

        super.removeVertex(index);
    }

    /**
     * Method to add an edge between two vertices with a weight of 0
     *
     * @param vertex1 the first vertex
     * @param vertex2 the second vertex
     */
    @Override
    public void addEdge(T vertex1, T vertex2, double weight) {
        addEdge(getIndex(vertex1),getIndex(vertex2),weight);
    }

    /**
     * Method to add an edge between two vertices with a weight of 0
     *
     * @param vertex1 the first vertex
     * @param vertex2 the second vertex
     */
    @Override
    public void addEdge(T vertex1, T vertex2) {
        addEdge(getIndex(vertex1), getIndex(vertex2), 0.0);
    }

    /**
     * Method to add an edge between two vertices with a weight
     *
     * @param index1 the index of the first vertex
     * @param index2 the index of the second vertex
     * @param weight the weight
     */
    protected void addEdge(int index1, int index2, double weight) {
        if (indexIsValid(index1) && indexIsValid(index2)) {
            adjMatrix[index1][index2] = weight;
            super.addEdge(index1,index2);
        }
    }

    /**
     * Method to remove an edge between two vertices
     *
     * @param vertex1 the first vertex
     * @param vertex2 the second vertex
     */
    @Override
    public void removeEdge(T vertex1, T vertex2) {
        removeEdge(getIndex(vertex1), getIndex(vertex2));
    }

    /**
     * Method to remove an edge between two vertices
     *
     * @param index1 the index of the first vertex
     * @param index2 the index of the second vertex
     */
    public void removeEdge(int index1, int index2) {
        if (indexIsValid(index1) && indexIsValid(index2)) {

            adjMatrix[index1][index2] = Double.POSITIVE_INFINITY;

            super.removeEdge(index1, index2);
        }
    }

    /**
     * Returns the weight of the shortest path between two vertices.
     *
     * @param vertex1 the first vertex
     * @param vertex2 the second vertex
     * @return the weight of the shortest path between the two vertices
     */
    @Override
    public double shortestPathWeight(T vertex1, T vertex2) {
        return shortestPathWeight(getIndex(vertex1), getIndex(vertex2));
    }
    private double shortestPathWeight(int startIndex, int targetIndex) {
        if (!indexIsValid(startIndex) || !indexIsValid(targetIndex)) {
            return Double.POSITIVE_INFINITY;
        }

        boolean[] visited = new boolean[numVertices];
        double[] pathWeight = new double[numVertices];

        for (int i = 0; i < numVertices; i++) {
            visited[i] = false;
            pathWeight[i] = Double.POSITIVE_INFINITY;
        }
        pathWeight[startIndex] = 0;

        // 2. Loop Principal
        for (int i = 0; i < numVertices; i++) {

            int u = getMinDistanceVertex(pathWeight, visited);

            if (u == -1 || pathWeight[u] == Double.POSITIVE_INFINITY) {
                break;
            }

            visited[u] = true;

            if (u == targetIndex) {
                return pathWeight[u];
            }

            for (int v = 0; v < numVertices; v++) {

                if (!visited[v] && adjMatrix[u][v] < Double.POSITIVE_INFINITY) {
                    if (pathWeight[u] + adjMatrix[u][v] < pathWeight[v]) {
                        pathWeight[v] = pathWeight[u] + adjMatrix[u][v];
                    }
                }
            }
        }

        return pathWeight[targetIndex];
    }

    /**
     * Método auxiliar para Dijkstra: Encontra o vértice com menor distância ainda não visitado
     */
    private int getMinDistanceVertex(double[] pathWeight, boolean[] visited) {
        double min = Double.POSITIVE_INFINITY;
        int minIndex = -1;

        for (int v = 0; v < numVertices; v++) {
            if (!visited[v] && pathWeight[v] <= min) {
                min = pathWeight[v];
                minIndex = v;
            }
        }
        return minIndex;
    }

    /**
     * Method used to find and return a minimum spanning tree of the network
     *
     * @return a minimum spanning tree of the network
     */
    public NetworkArray<T> mstNetwork() {
        int x, y;
        int index;
        double weight;
        int[] edge = new int[2];
        LinkedHeap<Double> minHeap = new LinkedHeap<>();
        NetworkArray<T> resultGraph = new NetworkArray<>();

        if (isEmpty() || !isConnected())
            return resultGraph;

        resultGraph.numVertices = this.numVertices;
        resultGraph.vertices = (T[]) (new Object[numVertices]);
        resultGraph.adjMatrix = new double[numVertices][numVertices];

        for (int i = 0; i < numVertices; i++) {
            resultGraph.vertices[i] = this.vertices[i];
            for (int j = 0; j < numVertices; j++) {
                resultGraph.adjMatrix[i][j] = Double.POSITIVE_INFINITY;
            }
        }

        boolean[] visited = new boolean[numVertices];
        for (int i = 0; i < numVertices; i++)
            visited[i] = false;

        edge[0] = 0;
        visited[0] = true;

        for (int i = 0; i < numVertices; i++) {
            if (!visited[i] && adjMatrix[0][i] < Double.POSITIVE_INFINITY) {
                minHeap.addElement(adjMatrix[0][i]);
            }
        }

        int visitedCount = 1;

        while (visitedCount < this.numVertices && !minHeap.isEmpty()) {
            do {
                weight = (minHeap.removeMin());
                edge = getEdgeWithWeightOf(weight, visited);
            } while (!indexIsValid(edge[0]) || !indexIsValid(edge[1]));

            x = edge[0];
            y = edge[1];

            if (!visited[x])
                index = x;
            else
                index = y;

            visited[index] = true;
            visitedCount++; // Incrementamos o contador

            resultGraph.addEdge(x, y, weight);

            for (int i = 0; i < numVertices; i++) {
                if (!visited[i] && (this.adjMatrix[index][i] < Double.POSITIVE_INFINITY)) {
                    edge[0] = index;
                    edge[1] = i;
                    minHeap.addElement(adjMatrix[index][i]);
                }
            }
        }
        return resultGraph;
    }
    /**
     * Critical Auxiliary Method for the Algorithm to function.
     * Searches the matrix for an edge with specific weight E that connects
     * a visited node to an unvisited node.
     */
    protected int[] getEdgeWithWeightOf(double weight, boolean[] visited) {
        int[] edge = new int[2];
        for (int i = 0; i < numVertices; i++) {
            for (int j = 0; j < numVertices; j++) {
                // Aresta tem o peso procurado E (um visitado XOR outro visitado)
                if ((adjMatrix[i][j] == weight) && (visited[i] ^ visited[j])) {
                    edge[0] = i;
                    edge[1] = j;
                    return edge;
                }
            }
        }
        edge[0] = -1;
        edge[1] = -1;
        return edge;
    }

    }
