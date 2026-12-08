package recursion;

public class SumOfArrayIterativeApproach {

	public static void main(String[] args) {
		int arr[] = { 1, 2, 3, 4, 5 };
		int findSum = findSum(arr);
		System.out.println(findSum);
	}

	public static int findSum(int arr[]) {

		int totatSum = 0;

		for (int i = 0; i < arr.length; i++) {
			totatSum += arr[i];
		}
		System.out.println(totatSum);
		return totatSum;
	}

}
