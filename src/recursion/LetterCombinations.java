package recursion;

import java.util.*;

public class LetterCombinations {

	public static void main(String[] args) {

		System.out.println(letterCombinatons("23"));
	}

	public static List<String> letterCombinatons(String digits) {
		List<String> result = new ArrayList<>();

		if (digits == null || digits.isEmpty()) {
			return result;
		}

		String[] mapping = { "", // 0
				"", // 1
				"abc", // 2
				"def", // 3
				"ghi", // 4
				"jkl", // 5
				"mno", // 6
				"pqrs", // 7
				"tuv", // 8
				"wxyz" // 9
		};

		generate(digits, 0, "", mapping, result);
		return result;

	}

	private static void generate(String digits, int index, String current, String[] mapping, List<String> result) {

		if (index == digits.length()) {
			result.add(current);
			return;
		}

		String letters = mapping[digits.charAt(index) - '0'];

		for (int i = 0; i < letters.length(); i++) {
			generate(digits, index + 1, current + letters.charAt(i), mapping, result);
		}
	}
}
