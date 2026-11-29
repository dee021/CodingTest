import java.util.StringTokenizer;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.util.ArrayDeque;

public class Main {
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");

        int n = Integer.parseInt(st.nextToken()), s = Integer.parseInt(st.nextToken()), sum = 0, ans = n+1;
        ArrayDeque<Integer> ad = new ArrayDeque<>();
        
        st = new StringTokenizer(br.readLine(), " ");
        for (int i = 0; i < n; i++) {
        	int k = Integer.parseInt(st.nextToken());
        	ad.add(k);
        	sum += k;
        	while (sum >= s) {
        		ans = Math.min(ans, ad.size());
        		if (sum - ad.peek() >= s) sum -= ad.poll();
        		else break;
        	}
        }
        
        System.out.println(ans > n? 0: ans);
        br.close();
        
    }
}