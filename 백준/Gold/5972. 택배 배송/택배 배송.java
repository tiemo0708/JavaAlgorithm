import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());

		int n = Integer.parseInt(st.nextToken()); // 헛간수
		int m = Integer.parseInt(st.nextToken()); // 길

		List<List<int[]>> adj = new ArrayList<>();

		for (int i = 0; i <= n; i++) {
			adj.add(new ArrayList<>());
		}

		for (int i = 0; i < m; i++) {
			st = new StringTokenizer(br.readLine());
			int from = Integer.parseInt(st.nextToken());
			int to = Integer.parseInt(st.nextToken());
			int w = Integer.parseInt(st.nextToken());

			adj.get(from).add(new int[] { to, w });
			adj.get(to).add(new int[] { from, w });
		}

		int[] dist = new int[n + 1];
		Arrays.fill(dist, Integer.MAX_VALUE);
		dist[1] = 0;
		
		PriorityQueue<int[]> pq= new PriorityQueue<>(
				(a,b)-> Integer.compare(a[1], b[1])
				);
		
		pq.offer(new int[] {1, 0});

		while(!pq.isEmpty()) {
			int[] now = pq.poll();
			int current = now[0];
			int cW = now[1];
			
			if(cW!=dist[current]) {
				continue;
			}
			
			for(int[] arr : adj.get(current)) {
				int next = arr[0];
				int nW = arr[1];
				
				if(dist[next]>cW+nW) {
					dist[next] = cW+nW;
					pq.offer(new int[] {next, dist[next]});
				}
			}
			
		}
		System.out.println(dist[n]);
	}

}
