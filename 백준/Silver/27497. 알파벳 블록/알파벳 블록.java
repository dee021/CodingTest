import java.util.StringTokenizer;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.ArrayDeque;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();
        
        ArrayList<Integer> al = new ArrayList<>();
        ArrayDeque<Character> ad = new ArrayDeque<>();
        
        int n = Integer.parseInt(br.readLine());
        while (n-- > 0) {
        	st = new StringTokenizer(br.readLine(), " ");
        	int o = Integer.parseInt(st.nextToken());
        	
        	if (o == 3) {
        		if (!al.isEmpty()) {
        			int t = al.remove(al.size()-1);
                	if (t == 1) ad.pollLast();
                	else ad.poll();
                }
            	continue;
        	}
        	
        	al.add(o);
        	if (o == 1) ad.add(st.nextToken().charAt(0));
        	else ad.addFirst(st.nextToken().charAt(0));
        }
        
        
        while (!ad.isEmpty()) {
        	sb.append(ad.poll());
        }
        
        if (sb.length() < 1) sb.append(0);
        
        System.out.println(sb);
        br.close();
    }
}