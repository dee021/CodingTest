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

        int n = Integer.parseInt(st.nextToken()), m = Integer.parseInt(st.nextToken()), y = 0, c = 0;
        int[][] arr = new int[n][m];
        ArrayDeque<int[]> ad = new ArrayDeque<>();
        
        for (int i = 0; i < n; i++) { 
        	st = new StringTokenizer(br.readLine(), " ");
        	for (int j = 0; j < m; j++) arr[i][j] = Integer.parseInt(st.nextToken());
        }
        
        int[][] zeroCnt = adj0(n, m, arr);
        
        while ((c = count(n, m, arr)) == 1) {
        	y++;
            
        	for (int i = 1; i < n-1; i++) {
        		for (int j = 1; j < m-1; j++) {
        			if (arr[i][j] > 0) {
        				arr[i][j] -= zeroCnt[i][j];
        				
        				if(arr[i][j] <= 0) {
        					arr[i][j] = 0;
        					for (int k = 0; k < 4; k++) {
        						ad.add(new int[] {i + dr[k][0], j + dr[k][1]});
        					}
        				}
        			}
        		}
        	}
        	
        	while (!ad.isEmpty()) {
        		int[] tmp = ad.poll();
        		zeroCnt[tmp[0]][tmp[1]]++;
        	}
        }
        
        System.out.println(c == -1? 0: y);
        br.close();
    }
	
    static int[][] adj0 (int w, int h, int[][] iceberg) {
    	int[][] arr = new int[w][h];
    
    	for (int i = 1; i < w-1; i++) {
    		for (int j = 1; j < h-1; j++) {
    			if (iceberg[i][j] > 0) {
    				for (int k = 0; k < 4; k++) {
    					if (iceberg[i+dr[k][0]][j+dr[k][1]] == 0) arr[i][j]++;
    				}
    			}
    		}
    	}
    
    	return arr;
    }
    
    static int count(int w, int h, int[][] arr) {
    	ArrayDeque<int[]> ad = new ArrayDeque<>();
    	int cnt = 0;
    	boolean[][] visited = new boolean[w][h];
    	
    	for (int i = 1; i < w-1; i++) {
    		for (int j = 1; j < h-1; j++) {
    			if (arr[i][j] > 0 && !visited[i][j]) {
    				cnt++;
    				visited[i][j] = true;
    				ad.add(new int[] {i, j});
    				
    				while (!ad.isEmpty()) {
    					int[] cur = ad.poll();
    					for (int k = 0; k < 4; k++) {
    						if (arr[cur[0] + dr[k][0]][cur[1] + dr[k][1]] > 0 && !visited[cur[0] + dr[k][0]][cur[1] + dr[k][1]]) {
    							ad.add(new int[] {cur[0] + dr[k][0], cur[1] + dr[k][1]});
    							visited[cur[0] + dr[k][0]][cur[1] + dr[k][1]] = true;
    						}
    					}
    				}
    			}
    		}
    	}
    	
    	if (cnt < 1) return -1;
    	return cnt;
    }
}