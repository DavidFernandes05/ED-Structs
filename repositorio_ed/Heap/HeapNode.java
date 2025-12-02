package repositorio_ed.Heap;

import repositorio_ed.Node.BinaryTreeNode;

public class HeapNode<T> extends BinaryTreeNode<T> {
    
    protected HeapNode<T> parent;
    /**
     * Creates a new heap node with the specified data.
     *
     * @param obj the data to be contained within
     * the new heap nodes
     */
    HeapNode (T obj) {
        super(obj);
        parent = null;
    }

    /**
     *  Gets the parent of the current node.
     * 
     * @return parent of the current node
     */
    public HeapNode<T>  getParent() {
        return parent;
    }

    /**
     * Sets the parent of the current node.
     * 
     * @param parent the new parent node
     */
    public void setParent(HeapNode<T> parent) {
    this.parent = parent;
    }
}
