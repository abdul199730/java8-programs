

class TreeNode{
	
	int val;
	TreeNode left,right;
	
	public TreeNode(int val) {
		this.val =val;
		
	}
}
public class ValidateBST {
	
	public boolean isValidBST(TreeNode treenode) {
		
		return validate(treenode,Long.MIN_VALUE,Long.MAX_VALUE);
	}

	 private boolean validate(TreeNode node, long min, long max) {
	        if (node == null) return true;

	        if (node.val <= min || node.val >= max) return false;

	        return validate(node.left, min, node.val) &&
	               validate(node.right, node.val, max);
	    }
	 
	 public static void main(String[] args) {
		 ValidateBST validator = new ValidateBST();

	        TreeNode root = new TreeNode(10);
	        root.left = new TreeNode(5);
	        root.right = new TreeNode(15);
	        root.right.left = new TreeNode(12);
	        root.right.right = new TreeNode(20);

	        System.out.println("Is valid BST? " + validator.isValidBST(root));
	}
}
