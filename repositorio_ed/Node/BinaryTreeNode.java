package repositorio_ed.Node;

public class BinaryTreeNode<T> {
   protected T element;
   protected BinaryTreeNode<T> left;
   protected BinaryTreeNode<T> right;

   /**
    * Creates a new tree node with the specified data.
    *
    * @param obj the element that will become a part of
    *            the new tree node
    */

   public BinaryTreeNode(T obj) {
      this.element = obj;
      this.left = null;
      this.right = null;
   }

   /**
    * Returns the number of non-null children of this node.
    * This method may be able to be written more efficiently.
    *
    * @return the integer number of non-null children of this node
    */
   public int numChildren() {
      int children = 0;
      if (left != null)
         children = 1 + left.numChildren();
      if (right != null)
         children = children + 1 + right.numChildren();
      return children;
   }

   /**
    * Gets the element stored in this node.
    * 
    * 
    * @return element the element stored in this node
    */
   public T getElement() {
      return this.element;
   }

   /**
    * Sets the element stored in this node.
    * 
    * 
    * @param element the element to be stored in this node
    */
   public void setElement(T element) {
      this.element = element;

   }

   /**
    * Gets the left child of this node.
    * 
    * 
    * @return the left child of this node
    */
   public BinaryTreeNode<T> getLeft() {
      return this.left;
   }

   /**
    * Gets the right child of this node.
    * 
    * 
    * @return the right child of this node
    */
   public BinaryTreeNode<T> getRight() {
      return this.right;
   }

   /**
    * Sets the right child of this node.
    * 
    * 
    * @param right the right child to be set
    */
   public void setRight(BinaryTreeNode<T> right) {
      this.right = right;
   }

   /**
    * Sets the left child of this node.
    * 
    * 
    * @param left the left child to be set
    */
   public void setLeft(BinaryTreeNode<T> left) {
      this.left = left;
   }

}
