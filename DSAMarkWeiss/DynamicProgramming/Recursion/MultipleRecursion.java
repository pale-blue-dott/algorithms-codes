class MultipleRecursion{
	public static void main(String[] args){
		System.out.println(nthFibonacci(4));
	}

	public static int nthFibonacci(int n){
		if(n<=1){
			return n;  // 
		}
		return nthFibonacci(n-1)+nthFibonacci(n-2); // in this problem, this case gives the soltuion.
	}
}

