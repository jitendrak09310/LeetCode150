package binaryTree;

import java.util.ArrayList;
import java.util.List;

public class ConnectNextRightPointer {

	public Node connect(Node root) {
		Node curr = root;

		while (curr != null) {
			Node dummy = new Node(0);
			Node tail = dummy;

			while (curr != null) {
				if (curr.left != null) {
					tail.next = curr.left;
					tail = tail.next;
				}
				if (curr.right != null) {
					tail.next = curr.right;
					tail = tail.next;
				}
				curr = curr.next;
			}
			curr = dummy.next;
		}
		return root;
	}

	// LeetCode style output, e.g. [1, #, 2, 3, #, 4, 5, 7, #]
	private static List<String> serialize(Node root) {
		List<String> result = new ArrayList<>();
		Node levelStart = root;

		while (levelStart != null) {
			Node nextLevelStart = null;

			for (Node node = levelStart; node != null; node = node.next) {
				result.add(String.valueOf(node.key));

				// remember the first child found on this level
				if (nextLevelStart == null) {
					nextLevelStart = node.left != null ? node.left : node.right;
				}
			}
			result.add("#");
			levelStart = nextLevelStart;
		}
		return result;
	}

	public static void main(String[] args) {
		/*
		 * 1 / \ 2 3 / \ \ 4 5 7
		 */
		Node root = new Node(1);
		root.left = new Node(2);
		root.right = new Node(3);
		root.left.left = new Node(4);
		root.left.right = new Node(5);
		root.right.right = new Node(7);

		ConnectNextRightPointer solution = new ConnectNextRightPointer();
		solution.connect(root);

		System.out.println("Output: " + serialize(root));
		System.out.println("Empty tree: " + serialize(solution.connect(null)));
	}
}
