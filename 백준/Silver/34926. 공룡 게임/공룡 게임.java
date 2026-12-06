import java.util.StringTokenizer;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");

        int n = Integer.parseInt(st.nextToken()), k = Integer.parseInt(st.nextToken());
        char[] arr = br.readLine().toCharArray();
        boolean[] dp = new boolean[n];
        dp[0] = true;
        
        for (int i = 0; i < n-1; i++) { 
        	if (dp[i] && arr[i] != '#') {
        		if (arr[i+1] != '#') dp[i+1] = true;
        		if (i + k < n && arr[i+k] != '#') dp[i+k] = true;
        	}
        }
        
        System.out.println(dp[n-1]? "YES": "NO");
        br.close();
    }
}