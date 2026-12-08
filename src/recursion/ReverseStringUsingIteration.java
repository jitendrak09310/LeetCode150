package recursion;

public class ReverseStringUsingIteration {

	public static void main(String[] args) {
		String s = "Jitendra";
		String reverserString = reverserString(s);
		System.out.println(reverserString);
	}

	public static String reverserString(String s) {
		String rev_string = "";

		for (char c : s.toCharArray()) {
			rev_string = c + rev_string;
		}

		return rev_string;
	}

}
