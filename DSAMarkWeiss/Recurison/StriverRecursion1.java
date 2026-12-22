class StriverRecursion1{
	public static void main(String[] args){
		//printNameNtimes(5, "Ankit");
		//print1ToN(5);
		//printNTo1(6);
	}

	public static void printNTo1(int n){
		if(n==1){
			System.out.println(n);
			return;
		}
		System.out.println(n);
		printNTo1(n-1);
		

	}

	public static void print1ToN(int n){
		if(n==1){
			System.out.println(n);
			return;
		}
		print1ToN(n-1);
		System.out.println(n);

	}

	public static void printNameNtimes(int n, String name){
		if(n==0){
			return;
		}
		System.out.println(name);
		printNameNtimes(n-1, name);
	}
}