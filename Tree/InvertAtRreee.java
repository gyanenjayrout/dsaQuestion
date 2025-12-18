package Tree;

import java.util.*;

public class InvertAtRreee {
	
	
	    static class TreeNode {
	        int data;
	        TreeNode left, right;

	        TreeNode(int data) {
	            this.data = data;
	            this.left = null;
	            this.right = null;
	        }
	    }
	
	public static TreeNode invertTree(TreeNode root) {
	    if (root == null) {
	        return null; // Base case: If the tree is empty, return null.
	    }

	    // Recursive calls to invert the left and right subtrees
	    TreeNode leftNode = invertTree(root.left);
	    TreeNode rightNode = invertTree(root.right);

	    // Swap the left and right children
	    root.left = rightNode;
	    root.right = leftNode;

	    return root; // Return the root of the inverted subtree.
	}
	
	 public static void main(String[] args) {
	        // Create the binary tree
		 TreeNode root = new TreeNode(1);
	        root.left = new TreeNode(2);
	        root.right = new TreeNode(3);
	        root.left.left = new TreeNode(4);
	        root.left.right = new TreeNode(5);
	        root.right.right = new TreeNode(6);

	        System.out.println("Original Tree Level Order:");
	        levelOrder(root);
	        System.out.println();

	        // Invert the binary tree
	        invertTree(root);

	        System.out.println("Inverted Tree Level Order:");
	        levelOrder(root);
	    }

	private static void levelOrder(TreeNode root) {
		// TODO Auto-generated method stub
		
		if(root ==null)
		{
			return;
		}
		
		Queue<TreeNode> q =  new LinkedList<>();
		
		q.add(root);
		q.add(null);
		
		while(!q.isEmpty())
		{
			TreeNode curNode = q.remove();
			
			if(curNode ==null)
			{
				System.out.println();
				
				if(q.isEmpty())
				{
					break;
				}else
				{
					q.add(null);
				}
			}else
			{
				System.out.print(curNode.data + " ");
				if(curNode.left !=null)
				{
					q.add(curNode.left);
				}
				
				if(curNode.right !=null)
				{
					q.add(curNode.right);
				}
			}
		}
		
		
		
		
	}

}
