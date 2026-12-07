package binaryTree;

public class SumRootToLeafNumbers {

	public static void main(String[] args) {

		Node root = new Node(4);
		root.left = new Node(9);
		root.right = new Node(0);

		root.left.left = new Node(5);
		root.left.right = new Node(1);

		SumRootToLeafNumbers solution = new SumRootToLeafNumbers();

		System.out.println("Total Sum: " + solution.sumNumbers(root));
	}

	public int sumNumbers(Node root) {
		return calculateSum(root, 0);
	}

	private int calculateSum(Node root, int currentNumber) {

		if (root == null) {
			return 0;
		}

		currentNumber = currentNumber * 10 + root.key;

		if (root.left == null && root.right == null) {
			return currentNumber;
		}
		int left = calculateSum(root.left, currentNumber);
		int right = calculateSum(root.right, currentNumber);

		return left + right;
	}

}
