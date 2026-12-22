public class Recursion{
	public static void main(String[] args){
		System.out.println(countRec(7));

	}


	static int countRec(int n){
		if (n==0){
			return 0;
		}
		System.out.print(n + "-->");
		int m=countRec(n-1);
		System.out.print("<--"+n);
		return m;
	}

	stati
}