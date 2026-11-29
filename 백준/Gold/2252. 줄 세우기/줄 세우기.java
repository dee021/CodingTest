import java.util.StringTokenizer;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        StringBuilder sb = new StringBuilder();
        
        int n = Integer.parseInt(st.nextToken()), m = Integer.parseInt(st.nextToken()), cnt = 0;
        int[] indegree= new int[n+1];
        ArrayList<Integer>[] al = new ArrayList[n+1];
        for (int i = 0; i < n+1; i++) al[i] = new ArrayList<>();
        
        while (m-- > 0) {
        	st = new StringTokenizer(br.readLine(), " ");
        	int s = Integer.parseInt(st.nextToken()), d = Integer.parseInt(st.nextToken());
        	indegree[d]++;
        	al[s].add(d);
        }
        
        while (n > cnt) {
        	al[0].clear();
        	for (int s = 1; s < n+1; s++) {
        		if (indegree[s] == 0) {
        			al[0].add(s);
        		}
        	}
        	
        	for (int s: al[0]) {
        		indegree[s] = -1;
        		sb.append(s).append(" ");
        		for (int d:al[s]) indegree[d]--;
        	}
        	cnt += al[0].size();
        }
        
        System.out.println(sb);
        br.close();
    }
}