import java.io.IOException;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.util.PriorityQueue;

public class Main {
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n = Integer.parseInt(br.readLine()), ans = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        
        for (int i = 0; i < n; i++) pq.add(Integer.parseInt(br.readLine()));
        while (pq.size() > 1) {
        	int a = pq.poll(), b = pq.poll();
        	ans += a + b;
        	pq.add(a+b);
        }
        
        System.out.println(ans);
        br.close();
    }
}