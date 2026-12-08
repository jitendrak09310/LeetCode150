package recursion;

public class PrintNumbersHeadAndTailRecusion {

	public static void main(String[] args) {
		printNumbersHeadRecursion(1, 5);
		System.out.println();
		printNumbersTailRecursion(1, 5);
	}

	public static void printNumbersHeadRecursion(int LRange, int URange) {
		if (LRange > URange) {
			return;
		}

		System.out.print(LRange + " ");

		printNumbersHeadRecursion(LRange + 1, URange);
	}

	public static void printNumbersTailRecursion(int LRange, int URange) {
		if (LRange > URange) {
			return;
		}
		printNumbersTailRecursion(LRange + 1, URange);
		System.out.print(LRange + " ");
	}

}
