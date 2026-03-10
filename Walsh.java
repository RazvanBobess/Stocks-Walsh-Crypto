import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.ArrayList;

public class Walsh {
	static class Coordinates {
		private final int x;
		private final int y;

		public Coordinates(int a, int b) {
			this.x = a;
			this.y = b;
		}

		public int getX() {
			return x;
		}

		public int getY() {
			return y;
		}
	}

	static class TaskSolver {
		static int N;
		static int K;

		ArrayList<Coordinates> list = new ArrayList<>();

		public void solve() {
			try {
				String outputFile = "walsh.out";
				PrintWriter pw = new PrintWriter(new File(outputFile));

				readInput();
				for (Coordinates coord : list) {
					int x = coord.getX();
					int y = coord.getY();
					int result = solveTask(x, y, N,  N, 1, 1);
					pw.printf("%d\n", result);
				}

				pw.close();
			} catch (FileNotFoundException e) {
				throw new RuntimeException(e);
			}
		}

		// functia se ocupa de citirea din fisierul de input
		private void readInput() {
			try {
				String inputFile = "walsh.in";
				MyScanner scanner = new MyScanner(new FileReader(inputFile));
				N = scanner.nextInt();
				K = scanner.nextInt();

				for (int i = 0; i < K; i++) {
					int x = scanner.nextInt();
					int y = scanner.nextInt();

					list.add(new Coordinates(x, y));
				}

			} catch (FileNotFoundException e) {
				throw new RuntimeException(e);
			}
		}

		private int solveTask(int x, int y, int xR, int yR, int xL, int yL) {
			if (xR == xL && yR == yL) {
				return 0;
			}

			int xMid = (xR + xL) / 2;
			int yMid = (yR + yL) / 2;

			// Cadran 4: jos-dreapta => negare (value ^ 1)
			if (x > xMid && y > yMid) {
				return 1 - solveTask(x, y, xR, yR, xMid + 1, yMid + 1);
			}

			// Cadran 3: jos-stânga
			if (x > xMid && y <= yMid) {
				return solveTask(x, y, xR, yMid, xMid + 1, yL);
			}

			// Cadran 2: sus-dreapta
			if (x <= xMid && y > yMid) {
				return solveTask(x, y, xMid, yR, xL, yMid + 1);
			}

			// Cadran 1: sus-stânga
			return solveTask(x, y, xMid, yMid, xL, yL);
		}
	}

	public static void main(String[] args) {
		TaskSolver task = new TaskSolver();
		task.solve();
	}
}
