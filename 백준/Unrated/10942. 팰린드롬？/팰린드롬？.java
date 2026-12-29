import java.util.StringTokenizer;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.BufferedReader;

public class Main {
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        
        int n = Integer.parseInt(br.readLine());
        int[] arr = new int[n];
        int[][] dp = new int[n][n];
        
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        for (int i = 0; i < n; i++) {
        	arr[i] = Integer.parseInt(st.nextToken());
        	dp[i][i] = 1;
        }
        
        for (int s = n-2; s > -1; s--) {
        	for (int e = s+1; e < n; e++) {
        		if (arr[s] == arr[e]) {
        			if (dp[s+1][e-1] == 1) dp[s][e] = 1;
        			else {
        				int len = e-s+1;
        				if (len % 2 < 1 && dp[s + (len/2)][e] == 1 && dp[s][e - (len/2)] == 1) dp[s][e] = 1;
        			}
        		}
        	}
        }
        
        int m = Integer.parseInt(br.readLine());
        while (m-- > 0) {
        	st = new StringTokenizer(br.readLine(), " ");
        	sb.append(dp[Integer.parseInt(st.nextToken())-1][Integer.parseInt(st.nextToken())-1]).append("\n");
        }
        
        System.out.print(sb);
        br.close();
    }
}