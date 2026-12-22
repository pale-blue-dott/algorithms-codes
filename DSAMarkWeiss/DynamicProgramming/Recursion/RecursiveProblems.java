class RecursiveProblems{
	public static void main(String[] args){
		//printNameNTimes(0);
		//printNumbersTillN(0,3);
		//printFromNTill0(5);
		//printFrom1ToN(8);
		//printFromNTo0(0,9);
		System.out.println(factorial(4));

	}

	public static void printFromNTo0(int count ,int n){
		if(count>n){                // we must know how to solve the base problem otherwise recursion never ends
			return;
		}
		printFromNTo0(count+1, n);  // we are instructing to solve the subproblem first
		System.out.println(count);  // then we solve the problem.
	}

	public static void printFrom1ToN(int n){
		if(n<=0){
			return;
		}
		printFrom1ToN(n-1);
		System.out.println(n);
	}

	public static void printFromNTill0(int n){
		if(n<0){
			return;
		}
		System.out.println(n);    // in this problem we are solving the problem first
		printFromNTill0(n-1);     // then we are solving the subproblem
	}

	public static void printNumbersTillN(int count, int n){
		if(count>n){
			return;
		}
		System.out.println(count);
		printNumbersTillN(count+1, n);
	}

	public static void printNameNTimes(int n){
		if(n==5){
			return;
		}
		System.out.println("ankit");
		printNameNTimes(n+1);
	}

	public static int factorial(int n){
		if(n==1){
			return 1;
		}
		 return n+factorial(n-1);
	}
}