class DynamicProgramming{


	public static void main(String[] args){
		int[] arr=new int[8];
		System.out.println(fibonacciOfN(8, arr));
		String[] name=new String[5];
		name[0]="ankit";
		System.out.println(name[0]);
	}

	public static int fibonacciOfN(int n, int[] dp){
		if(n<=1){
			dp[n]=n;
			return n;
		}
		if(dp[n-1]>0 && dp[n-1]>0){
			dp[n]=dp[n-1]+dp[n-2];
			return dp[n];
		}else{
			return fibonacciOfN(n-1, dp)+fibonacciOfN(n-2, dp);
		}
	}


}