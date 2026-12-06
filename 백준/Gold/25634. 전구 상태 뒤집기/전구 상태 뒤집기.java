import java.util.StringTokenizer;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        int[][] arr = new int[n+1][2];
        
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        for (int i = 1; i < n+1; i++) {
        	arr[i][0] = Integer.parseInt(st.nextToken());
        }
        
        st = new StringTokenizer(br.readLine(), " ");
        int[] acc = new int[n+1];
        
        for (int i = 1; i < n+1; i++) {
        	arr[i][1] = Integer.parseInt(st.nextToken());
        	
        	if (arr[i][1] > 0) acc[i] = acc[i-1] + arr[i][0];
        	else acc[i] = acc[i-1];
        }
        
        int[] dp = new int[n+1];
        dp[n] = arr[n][1] > 0? 0: arr[n][0];
        int max = acc[n-1] + dp[n];
        
        for (int i = n-1; i > 0; i--) {
        	dp[i] = (arr[i][1] > 0? 0: arr[i][0]) + Math.max(acc[n] - acc[i], dp[i+1]);
        	max = Math.max(acc[i-1] + dp[i], max);
        }
        
        System.out.println(max);
        br.close();
    }
}