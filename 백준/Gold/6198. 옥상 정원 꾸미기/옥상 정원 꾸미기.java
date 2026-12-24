import java.io.IOException;
import java.io.InputStreamReader;
import java.io.BufferedReader;

public class Main {
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine()), size = 0;
        long ans = 0;
        int[] arr = new int[n+1];
        arr[0] = 1_000_000_001;
        
        for (int i = 0; i < n; i++) {
        	int cur = Integer.parseInt(br.readLine()), added = 0;
        	
        	for (int j = 0; j < size; j++) {
        		if (arr[j] > cur && cur >= arr[j+1]) {
        			arr[(size = j+1)] = cur;
        			added = 1;
        			ans += j;
        			break;
        		}
        	}
        	
        	if (added < 1) {
        		ans += size;
        		arr[1 + size++] = cur;
        	}
        }
        System.out.println(ans);
        br.close();
        
    }
}