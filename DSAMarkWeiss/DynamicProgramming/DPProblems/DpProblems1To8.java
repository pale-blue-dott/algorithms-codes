import java.lang.Math;

class DpProblems1To8{
	public static void main(String[] args){
		//System.out.println(countNumberOfWaysToReachTop(4,0));	
		//System.out.println(frogJump(5,new int[]{30,10,60,10,60,50}));	
		//System.out.println(frogJumpWithKSteps(5, new int[]{30,10,60,10,60,50}));
		//System.out.println(maximumNonAdjacentSum(new int[]{1,12,3}, 0));
		//System.out.println(houseRobber(new int[]{2,3,2,5}, 3));
		//System.out.println(ninjaTrainning(0,0,-1,new int[][]{{1,2,5}, {3,1,1}, {3,3,3}}));


	}

	public static int ninjaTrainning(int row, int col, int last, int[][] performance){ // very very important
		int sum=Integer.MIN_VALUE;
		for(int i=0; i<3; i++){
			if(row==performance.length){
				return 0;
			}
			if(i!=last){
				// performance[row][j]+ninjaTrainning(row+1, i, performance) -> image the expression be like expression + no. of subproblems the problem furthur breaks into
				// since each function breaks into 3 subproblems, expression will result into three recursive expressions
				// performace[row][j]+exp+subproblem1; performace[row][j]+exp+subproblem2; performace[row][j]+exp+subproblem3
				sum=Math.max(sum, performance[row][i]+ninjaTrainning(row+1, i, i, performance));
			}
			// if(i==last){ do_nothing; current i exits loop. }
			
		}
		return sum;
	}


	public static int houseRobber(int[] money, int n){  //solve this problem
		if(n<1){
			return 0;
		}
		int altHouse1=money[n]+houseRobber(money, n-2);
		int altHouse2=houseRobber(money, n-1);
		if(n==money.length-1){
			return Math.max(altHouse1+money[0], altHouse2+money[money.length-1]);
		}
		return Math.max(altHouse1, altHouse2);
		
	}


	public static int maximumNonAdjacentSum(int[] nums, int n){
		if(n>=nums.length){
			return 0;
		}
		int sum=Integer.MIN_VALUE;
		for(int i=n; i<nums.length; i++){  // {1,12,3} : 2 subproblems will be created, subproblem with greater vlue will be returned
			
			//System.out.println(sum);
			sum=Math.max(sum,nums[i]+maximumNonAdjacentSum(nums, i+2));
		}
		return sum;
	}


	public static int frogJumpWithKSteps(int n, int[] energy){ // we use for loop in recursion problem when we need variable no of subproblems every subproblem 
		if(n==0){                                              // to get solution of nth subproblem, we have to solve n-1 subproblems for every subrpobelm

			return 0;
		}
		int ans=Integer.MAX_VALUE;
		for(int i=1; i<energy.length; i++){
			if(n-i>=0){                      // frog can jump 1<=i<element.length steps
				ans=Math.min(ans, frogJumpWithKSteps(n-i, energy)+Math.abs(energy[n]-energy[n-i])); // as the for loop executes and each subproblem is solved one by one, 
			}                                                                                       // update the least value inside the variable ans
		}
		return ans;
	}

	public static int frogJump(int n, int[] energy){  // every subproblem will create constant "c" number of subproblems 
		if(n==0){
			return 0;
		}
		int firstJump=frogJump(n-1, energy)+Math.abs(energy[n]-energy[n-1]); // frog can jump one step
		int secondJump=0;
		if(n>=2){
			secondJump=frogJump(n-2, energy)+Math.abs(energy[n]-energy[n-2]);  // frog can jum two step if it has space
		}
		return(Math.min(firstJump, secondJump));
	}




	public static int countNumberOfWaysToReachTop(int n, int count){
		if(n==0){
			return 1;
		}
		if(n<0){
			return 0;
		}
		int first=countNumberOfWaysToReachTop(n-1, count);
		int second=countNumberOfWaysToReachTop(n-2,count);
		return first+second;
	}

	public static int rodCutting(int currLength, int length, int[] price, int maxRev){
		if(currLength==length+1){
			return maxRev;
		}
		int full=price[currLength];
		int pieces=rodCutting(currLength, length-currLength, price, maxRev);
		return rodCutting(currLength+1, length, price, Math.max(full, pieces));


	}
}