package binaryTree;

import java.util.*;

public class BinaryTreeWithInPostorder {

	static class Node {
		int key;
		Node left;
		Node right;

		Node(int key) {
			this.key = key;
		}
	}

	private int postIndex;

	private final Map<Integer, Integer> inorderIndex = new HashMap<>();

	// Iterative approach
	public Node buildTree(int[] inorder, int[] postorder) {
		if (postorder == null || postorder.length == 0) {
			return null;
		}

		int n = postorder.length;
		Node root = new Node(postorder[n - 1]);
		Deque<Node> stack = new ArrayDeque<>();
		stack.push(root);
		int inIndex = n - 1;

		for (int i = n - 2; i >= 0; i--) {
			Node node = new Node(postorder[i]);
			Node parent = stack.peek();

			if (parent.key != inorder[inIndex]) {
				parent.right = node;
			} else {
				while (!stack.isEmpty() && stack.peek().key == inorder[inIndex]) {
					parent = stack.pop();
					inIndex--;
				}
				parent.left = node;
			}
			stack.push(node);
		}
		return root;
	}

	// Recursive approach
	public Node buildTreeWithRecursion(int[] inorder, int[] postorder) {
		inorderIndex.clear();
		postIndex = postorder.length - 1;

		for (int i = 0; i < inorder.length; i++) {
			inorderIndex.put(inorder[i], i);
		}
		return build(postorder, 0, inorder.length - 1);
	}

	private Node build(int[] postorder, int left, int right) {
		if (left > right) {
			return null;
		}

		int rootVal = postorder[postIndex--];
		Node root = new Node(rootVal);
		int mid = inorderIndex.get(rootVal);

		// Right must be built first
		root.right = build(postorder, mid + 1, right);
		root.left = build(postorder, left, mid - 1);
		return root;
	}

	// Prints the tree sideways: root on the left, right child on top
	private static void printTree(Node node, int depth) {
		if (node == null) {
			return;
		}
		printTree(node.right, depth + 1);
		System.out.println("    ".repeat(depth) + node.key);
		printTree(node.left, depth + 1);
	}

	// LeetCode style output
	private static List<Integer> levelOrder(Node root) {
		List<Integer> result = new ArrayList<>();
		Queue<Node> queue = new LinkedList<>();
		queue.offer(root);

		while (!queue.isEmpty()) {
			Node node = queue.poll();
			if (node == null) {
				result.add(null);
				continue;
			}
			result.add(node.key);
			queue.offer(node.left);
			queue.offer(node.right);
		}

		while (!result.isEmpty() && result.get(result.size() - 1) == null) {
			result.remove(result.size() - 1);
		}
		return result;
	}

	public static void main(String[] args) {
		int[] inorder = { 9, 3, 15, 20, 7 };
		int[] postorder = { 9, 15, 7, 20, 3 };

		BinaryTreeWithInPostorder builder = new BinaryTreeWithInPostorder();

		Node root1 = builder.buildTree(inorder, postorder);
		System.out.println("Iterative: " + levelOrder(root1));
		printTree(root1, 0);

		Node root2 = builder.buildTreeWithRecursion(inorder, postorder);
		System.out.println("\nRecursive: " + levelOrder(root2));
		printTree(root2, 0);
	}
}