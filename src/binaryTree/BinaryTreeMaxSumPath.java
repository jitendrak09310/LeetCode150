package binaryTree;

public class BinaryTreeMaxSumPath {

	int maxSum = Integer.MIN_VALUE;

	public int maxPathSum(Node root) {
		calculateMaxPath(root);
		return maxSum;
	}

	private int calculateMaxPath(Node root) {
		if (root == null) {
			return 0;
		}

		int leftSum = Math.max(0, calculateMaxPath(root.left));
		int rightSum = Math.max(0, calculateMaxPath(root.right));

		int currentPathSum = root.key + leftSum + rightSum;
		maxSum = Math.max(maxSum, currentPathSum);

		return root.key + Math.max(leftSum, rightSum);
	}

	public static void main(String[] args) {

		Node root = new Node(-10);
		root.left = new Node(9);
		root.right = new Node(20);

		root.right.left = new Node(15);
		root.right.right = new Node(7);

		BinaryTreeMaxSumPath solution = new BinaryTreeMaxSumPath();

		System.out.println("Maximum Path Sum: " + solution.maxPathSum(root));
	}
}
