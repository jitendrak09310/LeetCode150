package binaryTree;

public class HasPathSum {

	public static void main(String[] args) {

		// Create binary tree
		Node root = new Node(5);

		root.left = new Node(4);
		root.right = new Node(8);

		root.left.left = new Node(11);

		root.left.left.left = new Node(7);
		root.left.left.right = new Node(2);

		root.right.left = new Node(13);
		root.right.right = new Node(4);

		root.right.right.right = new Node(1);

		// Target sum
		int targetSum = 22;

		// Create solution object
		HasPathSum solution = new HasPathSum();

		// Check path sum
		boolean result = solution.hasPathSum(root, targetSum);

		// Print result
		System.out.println("Target Sum: " + targetSum);
		System.out.println("Has Path Sum: " + result);
	}

	public boolean hasPathSum(Node root, int targetSum) {
		if (root == null) {
			return false;
		}

		targetSum = targetSum - root.key;

		if (root.left == null && root.right == null) {
			return targetSum == 0;
		}

		return hasPathSum(root.left, targetSum) || hasPathSum(root.right, targetSum);

	}
}
