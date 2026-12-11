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

		int n = Integer.parseInt(st.nextToken());
		int m = Integer.parseInt(st.nextToken());
		int x = Integer.parseInt(st.nextToken());
		
		List<List<int[]>> adj = new ArrayList<>();
		List<List<int[]>> adjR = new ArrayList<>();
		
		for(int i=0; i<=n; i++) {
			adj.add(new ArrayList<>());
			adjR.add(new ArrayList<>());
		}
		
		for(int i=0; i<m; i++) {
			st = new StringTokenizer(br.readLine());
			int to = Integer.parseInt(st.nextToken());
			int from = Integer.parseInt(st.nextToken());
			int w = Integer.parseInt(st.nextToken());
			
			adj.get(to).add(new int[] {from, w});
			adjR.get(from).add(new int[] {to, w});
		}
		
		int[] dist = new int[n+1];
		int[] distR = new int[n+1];
		
		Arrays.fill(dist, Integer.MAX_VALUE);
		Arrays.fill(distR, Integer.MAX_VALUE);
		
		dist[x] = 0;
		distR[x] = 0;
		
		PriorityQueue<int[]> pq = new PriorityQueue<>(
				(a,b) -> Integer.compare(a[1], b[1])
				);
		PriorityQueue<int[]> pqR = new PriorityQueue<>(
				(a,b) -> Integer.compare(a[1], b[1])
				);
		
		pq.offer(new int[]{x, 0});
		pqR.offer(new int[]{x, 0});
		
		dikstra(pq,dist,adj);
		dikstra(pqR, distR,adjR);
		
		int max =0;
		for(int i =1; i<n+1; i++) {
			max = Math.max(max, dist[i]+distR[i]);
		}
		System.out.println(max);
	}

	private static void dikstra(PriorityQueue<int[]> pq, int[] dist, List<List<int[]>> adj) {
		
		while(!pq.isEmpty()) {
			int[] now = pq.poll();
			int cur = now[0];
			int cWeight = now[1];
			
			if(dist[cur]!=cWeight) {
				continue;
			}
			
			for(int[] edge: adj.get(cur)) {
				int next = edge[0];
				int nextW = edge[1];
				
				if(dist[next]>cWeight+nextW) {
					dist[next] = cWeight+nextW;
					pq.offer(new int[] {next, dist[next]});
				}
			}
			
		}
		
	}

}
