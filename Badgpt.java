import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.PrintWriter;

public class Badgpt {
	static class TaskSolver {
		private static final long modulo = 1000000007;

		// calculez matricea rezultata din inmultirea a doua matrici
		private static int[][] multiply(int[][] a, int[][] b) {
			int[][] result = new int[2][2];
			result[0][0] = (int) ((a[0][0] * (long) b[0][0] + a[0][1] * (long) b[1][0]) % modulo);
			result[0][1] = (int) ((a[0][0] * (long) b[0][1] + a[0][1] * (long) b[1][1]) % modulo);
			result[1][0] = (int) ((a[1][0] * (long) b[0][0] + a[1][1] * (long) b[1][0]) % modulo);
			result[1][1] = (int) ((a[1][0] * (long) b[0][1] + a[1][1] * (long) b[1][1]) % modulo);
			return result;
		}

		// aflu matricea care rezulta din ridicarea la puterea n a matricei a
		private static int[][] power(int[][] a, long n) {
			int[][] result = {{1, 0}, {0, 1}};
			int[][] base = a;

			while (n > 0) {
				if (n % 2 == 1) {
					result = multiply(result, base);
				}
				n /= 2;
				base = multiply(base, base);
			}

			return result;
		}

		// calculez al n - lea numar din sirul lui fibbonaci
		// folosind matricea exponentiala
		private static int fibbonaci(long n) {
			if (n == 0) {
				return 1;
			}

			int[][] matrix = {{1, 1}, {1, 0}};
			int[][] power = power(matrix, n - 1);
			return power[0][0];
		}

		// functie de citire din fisierul de input
		// + afisarea rezultatului
		private void readInput() {
			try {
				String inputFile = "badgpt.in";
				MyScanner scanner = new MyScanner(new FileReader(inputFile));
				String line = scanner.nextLine();
				writeOutput(solveTask(line));

			} catch (FileNotFoundException e) {
				throw new RuntimeException(e);
			}
		}

		// afisare rezultat final
		private void writeOutput(int result) {
			try {
				String outputFile = "badgpt.out";
				PrintWriter pw = new PrintWriter(outputFile);
				pw.printf("%d\n", result);
				pw.close();
			} catch (FileNotFoundException e) {
				throw new RuntimeException(e);
			}
		}

		private int solveTask(String line) {
			if (line.contains("m") || line.contains("w")) {
				return 0;
			}

			// parcurg linia citita din fisierul de input
			// verific daca caracterul citit anterior este n sau u
			long result = 1;
			int i = 0;
			while (i < line.length()) {
				char ch = line.charAt(i++);
				long count = 0;
				while (i < line.length() && Character.isDigit(line.charAt(i))) {
					count = count * 10 + (line.charAt(i++) - '0');
				}

				if (ch == 'n' || ch == 'u') {
					result = (result * fibbonaci(count + 1)) % modulo;
				}
			}

			return (int) result;
		}

	}

	public static void main(String[] args) {
		TaskSolver task = new TaskSolver();
		task.readInput();
	}
}
