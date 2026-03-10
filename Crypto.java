import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Crypto {
	static class TaskSolver {
		static final int mod = 1000000007;
		static int N;
		static int L;
		static String key;
		static String subString;

		private void readInput() {
			try {
				String inputFile = "crypto.in";
				MyScanner scanner = new MyScanner(new FileReader(inputFile));
				N = scanner.nextInt();
				L = scanner.nextInt();

				key = scanner.nextLine();
				subString = scanner.nextLine();
			} catch (FileNotFoundException e) {
				throw new RuntimeException(e);
			}
		}

		private void writeOutput(int result) {
			try {
				String outputFile = "crypto.out";
				PrintWriter pw = new PrintWriter(new File(outputFile));
				pw.printf("%d\n", result);
				pw.close();
			} catch (FileNotFoundException e) {
				throw new RuntimeException(e);
			}
		}

		private int solveTask() {
			// obtine toate caracterele pe care putem sa le folosim
			// pentru a inlocui caracterul '?'
			Set<Character> uniqueChars = new HashSet<>();
			for (char c : subString.toCharArray()) {
				uniqueChars.add(c);
			}
			int m = uniqueChars.size();

			// dp[k] -> numarul de moduri pentru a forma un subsir de lungime k
			long[] dp = new long[L + 1];
			dp[0] = 1;

			// trec prin fiecare caracter din key
			for (int i = 0; i < N; i++) {
				char ch = key.charAt(i);
				long[] newDp = new long[L + 1];

				if (ch == '?') {
					// nu folosim '?' pentru a extinde
					// fiecare dintre cele m inlocuiri pastreaza dp[j]
					for (int j = 0; j <= L; j++) {
						newDp[j] = dp[j] * m % mod;
					}
					// folosim '?' ca substring[j], adaugam dp[j] modalitati
					for (int j = L - 1; j >= 0; j--) {
						newDp[j + 1] = (newDp[j + 1] + dp[j]) % mod;
					}
				} else {
					// copiem tranzitii "fara exindere"
					System.arraycopy(dp, 0, newDp, 0, L + 1);
					// caracterul curent se potriveste, extindem subsecv
					for (int j = L - 1; j >= 0; j--) {
						if (ch == subString.charAt(j)) {
							newDp[j + 1] = (newDp[j + 1] + dp[j]) % mod;
						}
					}
				}
				dp = newDp;
			}

			// returnam numarul de subsiruri de lungime L
			return (int) dp[L];
		}

		private void solve() {
			readInput();
			writeOutput(solveTask());
		}
	}

	public static void main(String[] args) {
		TaskSolver ts = new TaskSolver();
		ts.solve();
	}
}
