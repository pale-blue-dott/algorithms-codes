import java.util.*;

class Graph{
	public static class Edge{
		int src;
		int dest;

		public Edge(int s, int d){
			src=s;
			dest=d;
		}

	} 

	public static void main(String[] args){
		Edge[] myGraph={new Edge(0,1), new Edge(0,2), new Edge(1,3), new Edge(3,4), new Edge(2,4), new Edge(3,4), new Edge(3,5), new Edge(4,5), new Edge(5,6), new Edge(6,0)};
		ArrayList<Edge>[] myNetwork=createGraph(myGraph);
		//dfsGraphTraversal(myNetwork, 0, new boolean[]{false, false, false, false, false, false, false});
		bfsGraphTraversal(myNetwork, 6);

	}

	public static void bfsGraphTraversal(ArrayList<Edge>[] network, int v){
		Queue<Integer> register = new LinkedList<>();
		boolean[] visited={false, false, false, false, false, false, false, false};
		register.offer(v);
		visited[v]=true;
		while(!register.isEmpty()){
			int x=register.remove();
			System.out.print(x+"-->");
			for(Edge e:network[x]){      //   { for(int i=0;i<network[x].size(); i++){
				int curr=e.dest;		//           int  curr=network[x].get(i).dest;
				if(visited[curr]==false){
					register.add(curr);
					visited[curr]=true;
				}
			}
		}
		System.out.println("End");
			
	}

	public static void dfsGraphTraversal(ArrayList<Edge>[] network, int v,  boolean[] visited){
		visited[v]=true;
		System.out.print(v+" --> ");
		for(int i=0; i<network[v].size(); i++){
			Edge e=network[v].get(i);
			int nextVer=e.dest;
			if(visited[nextVer]==false){
				dfsGraphTraversal(network, nextVer, visited);
			}

		}
	}

	public static ArrayList<Edge>[] createGraph(Edge[] network){
		@SuppressWarnings("unchecked")ArrayList<Edge>[] myGraphNetwork=(ArrayList<Edge>[]) new ArrayList<?>[network.length];
		for(int i=0; i<network.length; i++){
			myGraphNetwork[i]=new ArrayList<Edge>();
		}

		for(Edge e:network){
			int i=e.src;
			myGraphNetwork[i].add(e);
		}
		return myGraphNetwork;
	}


}