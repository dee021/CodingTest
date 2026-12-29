import java.util.StringTokenizer;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.util.PriorityQueue;

class Edge implements Comparable<Edge> {
	int v1, v2, weight;
	
	Edge(int v1, int v2, int weight) {
		this.v1 = v1;
		this.v2 = v2;
		this.weight = weight;
	}

	@Override
	public int compareTo(Edge o) {
		// TODO Auto-generated method stub
		return this.weight - o.weight;
	}

	@Override
	public String toString() {
		return "Edge [v1=" + v1 + ", v2=" + v2 + ", weight=" + weight + "]";
	}
}

class DisjointSet {
	int[] vertex;
	
	DisjointSet(int size) {
		vertex = new int[size+1];
		
		for (int i = 1; i < size+1; i++) vertex[i] = i;
	}
	
	int find(int v) {
		if (vertex[v] == v) return v;
		
		int p = find(vertex[v]);
		vertex[v] = p;
		return vertex[v];
	}
	
	boolean union(int v1, int v2) {
		int p1 = find(v1), p2 = find(v2);
		if (p1 == p2) return false;
		
		vertex[p2] = p1;
		return true;
	}
}


public class Main {
	static DisjointSet ds;
	static PriorityQueue<Edge> pq = new PriorityQueue<>();
	
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");

        int v = Integer.parseInt(st.nextToken()), e = Integer.parseInt(st.nextToken());
        ds = new DisjointSet(v);
        
        while (e-- > 0) {
        	st = new StringTokenizer(br.readLine(), " ");
        	pq.add(new Edge(Integer.parseInt(st.nextToken()),
        			Integer.parseInt(st.nextToken()),
        			Integer.parseInt(st.nextToken())));
        }
        
        int res = mst(v);
        
        System.out.println(res);
        br.close();
    }
    
    static int mst(int vertex) {
    	int cnt = 0, res = 0;
    	
    	while (cnt < vertex-1) {
    		Edge e = pq.poll();
    		if (!ds.union(e.v1, e.v2)) continue;
    		
    		cnt++;
    		res += e.weight;
    	}
    	
    	return res;
    }
}