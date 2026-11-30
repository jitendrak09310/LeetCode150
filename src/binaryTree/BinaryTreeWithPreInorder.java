package binaryTree;

import java.util.*;

public class BinaryTreeWithPreInorder {

	static class Node {
		int key;
		Node left;
		Node right;

		Node(int key) {
			this.key = key;
		}
	}

	private int preIndex = 0;

	private final Map<Integer, Integer> inorderIndex = new HashMap<>();

	// Iterative approach
	public Node buildTree(int[] preorder, int[] inorder) {
		if (preorder == null || preorder.length == 0) {
			return null;
		}

		Node root = new Node(preorder[0]);
		Deque<Node> stack = new ArrayDeque<>();
		stack.push(root);
		int inIndex = 0;

		for (int i = 1; i < preorder.length; i++) {
			Node node = new Node(preorder[i]);
			Node parent = stack.peek();

			if (parent.key != inorder[inIndex]) {
				parent.left = node;
			} else {
				while (!stack.isEmpty() && stack.peek().key == inorder[inIndex]) {
					parent = stack.pop();
					inIndex++;
				}
				parent.right = node;
			}
			stack.push(node);
		}
		return root;
	}

	// Recursive approach
	public Node buildTreeWithRecursion(int[] preorder, int[] inorder) {
		// reset so the method can be called more than once
		preIndex = 0;
		inorderIndex.clear();

		for (int i = 0; i < inorder.length; i++) {
			inorderIndex.put(inorder[i], i);
		}
		return build(preorder, 0, inorder.length - 1);
	}

	private Node build(int[] preorder, int left, int right) {
		if (left > right) {
			return null;
		}

		int rootVal = preorder[preIndex++];
		Node root = new Node(rootVal);
		int mid = inorderIndex.get(rootVal);

		root.left = build(preorder, left, mid - 1);
		root.right = build(preorder, mid + 1, right);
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

	// LeetCode style output, e.g. [3, 9, 20, null, null, 15, 7]
	private static List<Integer> levelOrder(Node root) {
		List<Integer> result = new ArrayList<>();
		Queue<Node> queue = new LinkedList<>(); // LinkedList allows null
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

		// remove trailing nulls
		while (!result.isEmpty() && result.get(result.size() - 1) == null) {
			result.remove(result.size() - 1);
		}
		return result;
	}

	public static void main(String[] args) {
		int[] preorder = { 3, 9, 20, 15, 7 };
		int[] inorder = { 9, 3, 15, 20, 7 };

		BinaryTreeWithPreInorder builder = new BinaryTreeWithPreInorder();

		Node root1 = builder.buildTree(preorder, inorder);
		System.out.println("Iterative: " + levelOrder(root1));
		printTree(root1, 0);

		Node root2 = builder.buildTreeWithRecursion(preorder, inorder);
		System.out.println("\nRecursive: " + levelOrder(root2));
		printTree(root2, 0);
	}
}