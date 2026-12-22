import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	static int m;
	static int max = 0;
	static int[][] arr;
	static int[] selected;
	static int hS, cS;
	static int answer = Integer.MAX_VALUE;

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());

		int n = Integer.parseInt(st.nextToken());
		m = Integer.parseInt(st.nextToken());

		List<int[]> houseList = new ArrayList<>();
		List<int[]> chikenList = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			st = new StringTokenizer(br.readLine());
			for (int j = 0; j < n; j++) {
				int temp = Integer.parseInt(st.nextToken());
				if (temp == 1) {
					houseList.add(new int[] { i, j });
				} else if (temp == 2) {
					chikenList.add(new int[] { i, j });
				}

			}
		}
		hS = houseList.size();
		cS = chikenList.size();

		arr = new int[hS][cS];

		for (int i = 0; i < hS; i++) { // 집
			for (int j = 0; j < cS; j++) {// 치킨집
				int[] h = houseList.get(i);
				int[] c = chikenList.get(j);
				arr[i][j] = Math.abs(h[0] - c[0]) + Math.abs(h[1] - c[1]);
			}
		}
		selected = new int[m];
		dfs(0, 0);
		System.out.println(answer);

	}

	private static void dfs(int start, int depth) {

		if (depth == m) {
			int sum = 0;

			for (int i = 0; i < hS; i++) {
				int min = Integer.MAX_VALUE;
				for (int j = 0; j < m; j++) {
					min = Math.min(min, arr[i][selected[j]]);
				}
				sum += min;
			}
			answer = Math.min(answer, sum);
			return;
		}

		for (int i = start; i < cS; i++) {
			selected[depth] = i;
			dfs(i + 1, depth + 1);
		}

	}

}
