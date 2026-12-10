package recursion;

public class CountGoodNumbers {

	static final int MOD = 1_000_000_007;

	public static void main(String[] args) {
		int n = 5;
		System.out.println(CountGoodNumbers(n));

	}

	public static int CountGoodNumbers(int n) {

		long evenCount = (n + 1L) / 2;
		long oddCount = n / 2;

		long evenWays = power(5, evenCount, MOD);
		long oddWays = power(4, oddCount, MOD);

		return (int) ((evenWays * oddWays) % MOD);

	}

	public static long power(long base, long exponent, int mod) {
		if (exponent == 0) {
			return 1;
		}

		long half = power(base, exponent / 2, mod);
		long result = (half * half) % mod;

		if (exponent % 2 == 1) {
			result = (result * base) % mod;
		}

		return result;
	}

}
