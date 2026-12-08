package recursion;

public class ReverseStringUsingRecursion {

	public static void main(String[] args) {
		String s = "Jitendra";
		String revString = revString(s, 0);
		System.out.println(revString);
	}

	public static String revString(String s, int index) {
		if (s.length() == index) {
			return "";
		}
		return revString(s, index + 1) + s.charAt(index);
	}

}
