package recursion;

public class FactorialWithItereation {
	public static void main(String[] args) {
		int num = 4;
		int findFac = findFac(num);
		System.out.println(findFac);

	}

	public static int findFac(int num) {
		int fac = 1;
		for (int i = num; i > 0; i--) {
			fac *= i;
		}

		return fac;
	}

}
