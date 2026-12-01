import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	static int[] dx = { 1, -1, 0, 0 };
	static int[] dy = { 0, 0, 1, -1 };
	static int n;
	static char[][] arr;

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		n = Integer.parseInt(br.readLine());

		arr = new char[n][n];

		List<int[]> tList = new ArrayList<>();

		for (int i = 0; i < n; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			for (int j = 0; j < n; j++) {
				arr[i][j] = st.nextToken().charAt(0);
				if (arr[i][j] == 'T') {
					tList.add(new int[] { i, j });
				}

			}
		}
		String result = "NO";
		// 첫번쨰 장애물
		start: for (int ax = 0; ax < n; ax++) {
			for (int ay = 0; ay < n; ay++) {

				if (arr[ax][ay] != 'X')
					continue;

				// 두번쨰 장애
				for (int bx = 0; bx < n; bx++) {
					for (int by = 0; by < n; by++) {

						if (arr[bx][by] != 'X' || (ax == bx && ay == by))
							continue;

						// 세번째 장애물
						for (int cx = 0; cx < n; cx++) {
							tab: for (int cy = 0; cy < n; cy++) {

								if (arr[cx][cy] != 'X' || (ax == cx && ay == cy) || (bx == cx && by == cy))
									continue;

								for (int a[] : tList) {
									if (check(a[0], a[1], ax, ay, bx, by, cx, cy)) {
										continue tab;
									}
								}
								result = "YES";
								break start;

							}
						}

					}
				}

			}
		}

		System.out.println(result);
	}

	private static boolean check(int x, int y, int ax, int ay, int bx, int by, int cx, int cy) {

		for (int d = 0; d < 4; d++) {
			int nx = x + dx[d];
			int ny = y + dy[d];

			while (nx >= 0 && nx < n && ny >= 0 && ny < n) {
				if ((nx == ax && ny == ay) || (nx == bx && ny == by) || (nx == cx && ny == cy))
					break;
				if (arr[nx][ny] == 'S')
					return true;
				
				  nx += dx[d];
		          ny += dy[d];
				
			}
		}
		return false;

	}

}
