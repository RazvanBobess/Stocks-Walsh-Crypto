import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.ArrayList;

public class Stocks {
	// clasa care retine bugetl, valoare minima si valoare maxima
	static class List {
		private final int value;
		private final int lossValue;
		private final int profitValue;

		public List(int val, int loss, int profit) {
			value = val;
			lossValue = loss;
			profitValue = profit;
		}

		public int getValue() {
			return value;
		}

		public int getLossValue() {
			return lossValue;
		}

		public int getProfitValue() {
			return profitValue;
		}
	}

	static class TaskSolver {
		static int N; // numar linii ptr fisierul de citire
		static int B; // bani buget
		static int L; // valoare maxima care poate sa fie pierduta

		// lista care contine fiecare actiune
		ArrayList<List> lists = new ArrayList<>();

		public void solve() {
			readInput();
			writeOutput(solveTask());
		}

		// functia se ocupa de citirea din fisierul de input
		private void readInput() {
			try {
				String inputFile = "stocks.in";
				MyScanner scanner = new MyScanner(new FileReader(inputFile));
				N = scanner.nextInt();
				B = scanner.nextInt();
				L = scanner.nextInt();

				for (int i = 0; i < N; i++) {
					int value = scanner.nextInt();
					int loss = scanner.nextInt();
					int profit = scanner.nextInt();

					lists.add(new List(value, loss, profit));
				}

			} catch (FileNotFoundException e) {
				throw new RuntimeException(e);
			}
		}

		// functia se ocupa de scrierea in fisierul de output
		private void writeOutput(int result) {
			try {
				String outputFile = "stocks.out";
				PrintWriter pw = new PrintWriter(new File(outputFile));
				pw.printf("%d\n", result);
				pw.close();
			} catch (FileNotFoundException e) {
				throw new RuntimeException(e);
			}
		}

		private int solveTask() {
			// creeaza un array care stocheaza profitul maxim posibil
			int[][] dp = new int[B + 1][L + 1];

			// initializez prima coloana cu valoarea 0
			for (int i = 0; i <= B; i++) {
				dp[i][0] = 0;
			}

			// iteram prin toate actiunile
			for (List elem : lists) {
				int value = elem.getValue();
				int loss = value - elem.getLossValue();
				int profit = elem.getProfitValue() - value;

				// parcurgem bugetul si pierderea pentru fiecare valoare
				// actualizam dp cu profitul maxim posibil
				for (int b = B; b >= value; b--) {
					for (int l = L; l >= loss; l--) {
						dp[b][l] = Math.max(dp[b][l], dp[b - value][l - loss] + profit);
					}
				}
			}

			// cautam profitul maximal
			// il actualizam cand gasim o valoare mai mare
			int maxProfit = 0;
			for (int b = 0; b <= B; b++) {
				for (int l = 0; l <= L; l++) {
					maxProfit = Math.max(maxProfit, dp[b][l]);
				}
			}

			return maxProfit;
		}
	}

	public static void main(String[] args) throws FileNotFoundException {
		TaskSolver solver = new TaskSolver();
		solver.solve();
	}
}
