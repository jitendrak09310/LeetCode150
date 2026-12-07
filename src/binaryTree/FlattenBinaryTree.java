package binaryTree;

public class FlattenBinaryTree {

	public void flatten(Node root) {
		Node curr = root;

		while (curr != null) {
			if (curr.left != null) {
				Node prev = curr.left;

				while (prev.right != null) {
					prev = prev.right;
				}

				prev.right = curr.right;

				curr.right = curr.left;

				curr.left = null;
			}
			curr = curr.right;
		}
	}

	public void printFlattened(Node root) {
		Node curr = root;

		while (curr != null) {
			System.out.print(curr.key + " -> ");
			if (curr.left != null) {
				throw new IllegalStateException("Invalid flattened treee. ");
			}
			curr = curr.right;
		}
		System.out.println("Null");
	}

	public static void main(String[] args) {

		// Create original binary tree
		Node root = new Node(1);

		root.left = new Node(2);
		root.right = new Node(5);

		root.left.left = new Node(3);
		root.left.right = new Node(4);

		root.right.right = new Node(6);

		FlattenBinaryTree solution = new FlattenBinaryTree();

		// Flatten the binary tree
		solution.flatten(root);

		// Print the result
		System.out.println("Flattened Binary Tree:");

		solution.printFlattened(root);
	}

}
