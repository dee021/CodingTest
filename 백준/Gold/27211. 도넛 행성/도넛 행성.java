import java.util.StringTokenizer;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;

public class Main {
	static int[][] dr = {{0,1}, {0,-1}, {1,0}, {-1,0}};
	
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");

        int n = Integer.parseInt(st.nextToken()), m = Integer.parseInt(st.nextToken()), cnt = 0;
        int[][] arr = new int[n][m];
        
        for (int i = 0; i < n; i++) {
        	st = new StringTokenizer(br.readLine(), " ");
        	for (int j = 0; j < m; j++) {
        		arr[i][j] = Integer.parseInt(st.nextToken());        		
        	}
        }
        
        for (int i = 0; i < n; i++) {
        	for (int j = 0; j < m; j++) {
        		if (arr[i][j] == 0) {
        			cnt += visited(n, m, i, j, arr);
        		}
        	}
        }
        
        System.out.println(cnt);
        br.close();
    }
    
    
    static int visited(int h, int w, int x, int y, int[][] arr) {
    	ArrayDeque<int[]> ad = new ArrayDeque<>();
    	ad.add(new int[] {x,y});
    	arr[x][y] = 1;
    	
    	while (!ad.isEmpty()) {
    		int[] cur = ad.poll();
    		for (int d = 0; d < 4; d++) {
    			int xx = cur[0] + dr[d][0], yy = cur[1] + dr[d][1];
    			if (xx < 0) xx += h;
    			else if (xx >= h) xx -= h;
    			if (yy < 0) yy += w;
    			else if (yy >= w) yy -= w;
    			
    			if (arr[xx][yy] == 0) {
    				arr[xx][yy] = 1;
    				ad.add(new int[] {xx, yy});
    			}
    		}
    	}
    	
    	return 1;
    }
}