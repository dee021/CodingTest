import java.util.StringTokenizer;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.PriorityQueue;

class Corn implements Comparable<Corn>{
	int i, j, w;
	
	Corn(int i, int j, int w) {
		this.i = i;
		this.j = j;
		this.w = w;
	}

	@Override
	public int compareTo(Corn o) {
		// TODO Auto-generated method stub
		return o.w - this.w;
	}
}

public class Main {
	static int[][] dr = {{0,1}, {0,-1}, {1,0}, {-1,0}};
	
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        StringBuilder sb = new StringBuilder();
        
        int n = Integer.parseInt(st.nextToken()), m = Integer.parseInt(st.nextToken());
        int[][] arr = new int[n][m];
        PriorityQueue<Corn> pq = new PriorityQueue<>();
        
        for (int i = 0; i < n; i++) {
        	st = new StringTokenizer(br.readLine(), " ");
        	for (int j = 0; j < m; j++) {
        		if (i == 0 || i == n-1 || j == 0 || j == m-1) pq.add(new Corn(i, j, Integer.parseInt(st.nextToken())));
        		else arr[i][j] = Integer.parseInt(st.nextToken());
        	}
        }
        
        int k = Integer.parseInt(br.readLine());
        
        while (k-- > 0) {
        	Corn c = pq.poll();
        	sb.append(String.format("%d %d\n", c.i + 1, c.j + 1));
        	
        	for (int d = 0; d < 4; d++) {
        		int i = c.i + dr[d][0], j = c.j + dr[d][1];
        		if (i > 0 && i < n && j > 0 && j < m && arr[i][j] > 0) {
        			pq.add(new Corn(i, j, arr[i][j]));
        			arr[i][j] = 0;
        		}
        	}
        }
        
        System.out.println(sb);
        br.close();
    }
}