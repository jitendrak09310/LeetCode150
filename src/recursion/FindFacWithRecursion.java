package recursion;

public class FindFacWithRecursion {

	public static void main(String[] args) {
		int num = 5;
		int calFac = calFac(num);
		System.out.println(calFac);

	}

	public static int calFac(int num) {
		if (num == 1 || num == 0) {
			return 1;
		}
		return num * calFac(num - 1);
	}

}
