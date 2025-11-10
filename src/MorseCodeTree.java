
import java.util.ArrayList;

/**
 * This class is a data structure that holds a morse code representation in a binary tree form by linking nodes from the implemented TreeNode class
 * where the nodes hold english alphabet letters. Tree traversal depends on the morse code input to fetch letters.
 * 
 * @author Christopher Joya Lopez
 */

public class MorseCodeTree implements LinkedConverterTreeInterface<String> {
	
	private TreeNode<String> root;

	public MorseCodeTree() {
		
		buildTree();
	}
	/**@param root (root node)
	 * @param code (morse code)
	 * @param letter (english letter)
	 */
	public void addNode(TreeNode<String> root, String code, String letter) {
		
		if(code.length() == 1) {
			
			if(code.equals(("."))){
				
				root.setLeftChild(new TreeNode<>(letter));
			}
			
			else if(code.equals("-")) {
				
				root.setRightChild(new TreeNode<>(letter));
			}
			
			return;
		}
		
		if(code.charAt(0) == '.') {
			
			if(root.getLeftChild() == null) {
				
				root.setLeftChild(new TreeNode<String>(""));
			}
			
			addNode(root.getLeftChild(), code.substring(1), letter);
		}
		
		else {
			
			if(root.getRightChild() == null) {
				
				root.setRightChild(new TreeNode<String>(""));
			}
			
			addNode(root.getRightChild(), code.substring(1), letter);
		}
	}
	
	public void buildTree() {
		
		root = new TreeNode<>("");
		
		insert(".", "e");
		
		insert("-", "t");
		
		insert(".-", "a");
		
		insert("..", "i");
		
		insert("--", "m");
		
		insert("-.", "n");
		
		insert("...", "s");
		
		insert("..-", "u");
		
		insert(".--", "w");
		
		insert(".-.", "r");
		
		insert("-..", "d");
		
		insert("--.", "g");
		
		insert("-.-", "k");
		
		insert("---", "o");
		
		insert("....", "h");
		
		insert("-...", "b");
		
		insert("..-.", "f");
		
		insert("...-", "v");
		
		insert(".-..", "l");
		
		insert(".--.", "p");
		
		insert(".---", "j");
		
		insert("-..-", "x");
		
		insert("-.-.", "c");
		
		insert("-.--", "y");
		
		insert("--.-", "q");
		
		insert("--..", "z");
		
	}
	
	public MorseCodeTree delete(String data) throws UnsupportedOperationException{
		
		throw new UnsupportedOperationException();
	}
	
	public String fetch(String code) {
		
		return fetchNode(root, code);
	}
	
	public String fetchNode(TreeNode<String> root, String code) {
		
		if(code.length() == 0) {
			
			return root.getData();
		}
		
		if(code.charAt(0) == '.') {
			
			return fetchNode(root.getLeftChild(), code.substring(1));
		}
		
		else {
			
			return fetchNode(root.getRightChild(), code.substring(1));
		}
	}
	
	public TreeNode<String> getRoot(){
		
		return root;
	}
	
	public void setRoot(TreeNode<String> newNode) {
		
		root = newNode;
	}
	
	public void insert(String code, String letter) {
		
		addNode(root, code, letter);
	}
	
	public void LNRoutputTraversal(TreeNode<String> root, ArrayList<String> list) {
		
		if(root == null) {
			
			return;
		}
		
		LNRoutputTraversal(root.getLeftChild(), list);
		
		list.add(root.getData());
		
		LNRoutputTraversal(root.getRightChild(), list);
	}
	
	public ArrayList<String> toArrayList(){
		
		ArrayList<String> list = new ArrayList<>();
		
		LNRoutputTraversal(root, list);
		
		return list;
	}
	
	public MorseCodeTree update() throws UnsupportedOperationException{
		
		throw new UnsupportedOperationException();
	}
}
