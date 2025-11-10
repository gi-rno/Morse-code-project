/**@author Christopher Joya Lopez
 * This class represents nodes for the MorseCodeTree class.
 * @param <T> will be using strings
 */
public class TreeNode<T> {
	
	private TreeNode<T> leftChild;
	
	private TreeNode<T> rightChild;
	
	private T data;

	public TreeNode(T dataNode) {
		
		leftChild = null;
		
		rightChild = null;
		
		data = dataNode;
	}
	
	public TreeNode(TreeNode<T> node) {
		
		leftChild = null;
		
		rightChild = null;
		
		data = node.data;
	}
	
	public T getData() {
		
		return data;
	}
	
	public void setLeftChild(TreeNode<T> leftC) {
		
		leftChild = leftC;
	}
	
	public TreeNode<T> getLeftChild(){
		
		return leftChild;
	}
	
	public void setRightChild(TreeNode<T> rightC) {
		
		rightChild = rightC;
	}
	
	public TreeNode<T> getRightChild(){
		
		return rightChild;
	}
}
