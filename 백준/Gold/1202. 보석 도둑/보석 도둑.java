import java.io.*;
import java.util.*;

class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());

		int n = Integer.parseInt(st.nextToken()); // 보석 개수
		int k = Integer.parseInt(st.nextToken()); // 가방 개수

		List<int[]> arr = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			st = new StringTokenizer(br.readLine());
			int m = Integer.parseInt(st.nextToken()); // 무게
			int v = Integer.parseInt(st.nextToken()); // 가격
			arr.add(new int[] { m, v });
		}
		long result = 0;
		int[] price = new int[k];
		for (int i = 0; i < k; i++) {
			price[i] = Integer.parseInt(br.readLine());
		}
		Arrays.sort(price);
		arr.sort((a, b) -> Integer.compare(a[0], b[0]));

		PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
		int j = 0;
		for (int i = 0; i < k; i++) { // 가방 하나 선택
			while (j < n && arr.get(j)[0] <= price[i]) {
				pq.offer(arr.get(j)[1]); //담을 수 있는 보석 추가
				j++;
			}

			if (!pq.isEmpty()) {
				result += pq.poll(); // 가장 비싼 보석 하나 선택
			}
		}

		System.out.println(result);

	}

}
