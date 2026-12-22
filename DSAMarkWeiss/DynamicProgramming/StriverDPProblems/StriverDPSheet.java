
import java.util.*;

class StriverDPSheet{
	public static void main(String[] args){
		//System.out.println(fibonacciDP(5, new ArrayList<>()));
		//System.out.println(countStairSteps(3));
		int[] arr={10, 20, 30, 10};
		int[] dp={0,0,0,0};
		//System.out.println(frogJump(3, arr, dp));
		//System.out.println(frogJumpKSteps(3, arr, dp, 3));
		int[] arr2={2,1,4,9,8,10,15};
		int[][] myMaze={{1,2,10,4}, {100, 3,2,1}, {1,1,20,2},{1,2,2,1}};
		//System.out.println(ninjaTraining(arr3, 0, 0, -1));
		

		//System.out.println(maximumNonAdjSum(arr2, 0, new int[6]));
		//System.out.println(houseRobber(arr3, 0, new int[arr3.length]));
		//System.out.println(countUniquePathsWithObs(new int[][]{{0,0,0},{0,0,0},{0,-1,0}}, 0, 0));
		//System.out.println(minimumSumPath(new int[][]{{5,9,6},{11,5,2}}, 0, 0));
		//System.out.println(triVarPath(new int[][]{{1}, {2, 3}, {3, 6, 7}, {8,9,6,10}}, 0, 0));
		/*
		int answer=0;
		for(int i=0; i<myMaze[0].length; i++){
			answer=Math.max(minMaxFallingPathSum(myMaze, 0, i), answer);
		}
		System.out.println(answer);	
		*/

		System.out.println(minMaxFallingPathSum(myMaze, 0, 0));

	}


	public static int minMaxFallingPathSum(int[][] maze, int row, int col){  // in dynamic programming, every subproblem knows of what is its solution.
		if(row==maze.length){
			return 0;
		}
		   if(row == 0 && col < maze[0].length-1){
        return Math.max(
            minMaxFallingPathSum(maze, row, col + 1),
            maze[row][col]+minMaxFallingPathSum(maze, row + 1, col) 
        );
    }
		//int downpath=maze[row][col]+minMaxFallingPathSum(maze, row+1, col);
		int diagRPath=0;
		if(col<maze[row].length-1){
			diagRPath=maze[row][col]+minMaxFallingPathSum(maze, row+1, col+1);
		}
		int diagLPath=0;
		if(col>0){
			diagLPath=maze[row][col]+minMaxFallingPathSum(maze, row+1, col-1);
		}

		return Math.max( diagRPath,diagLPath);
	}

	public static int triVarPath(int[][] maze, int row, int col){  // in dynamic programming, every subproblem knows of what is its solution.
		if(row==maze.length){
			return 0;
		}
		int downpath=maze[row][col]+triVarPath(maze, row+1, col);
		int diagPath=Integer.MAX_VALUE;
		if(col<maze[row].length){
			diagPath=maze[row][col]+triVarPath(maze, row+1, col+1);
		}
		return Math.min(downpath, diagPath);
	}

	public static int minimumSumPath(int[][] maze, int row, int col){
		if(row==maze.length-1 && col==maze[row].length-1){
			return maze[row][col];
		 }
		 int moveDown=Integer.MAX_VALUE;
		 if(row<maze.length-1){
		 	moveDown=maze[row][col]+minimumSumPath(maze, row+1, col);
		 }
		 int moveRight=Integer.MAX_VALUE;
		 if(col<maze[row].length-1){
		 	moveRight=maze[row][col]+minimumSumPath(maze,row, col+1);
		 }
		 return Math.min(moveDown, moveRight);
	}

	public static int countUniquePathsWithObs(int[][] maze, int row, int col){
		 if(row== maze.length-1 && col==maze[row].length-1){
		 	return 1;
		 }

		 int firstPath=0;
		 if(row<maze.length-1 && maze[row+1][col]!=-1){
		 	firstPath=countUniquePathsWithObs(maze, row+1, col);
		 }
		 int secondPath=0;
		 if(col<maze[row].length-1 && maze[row][col+1]!=-1){
		 	secondPath=countUniquePathsWithObs(maze, row, col+1);
		 }
		 
		 return firstPath+secondPath;
	}

	public static int countUniquePaths(int row, int col){
		 if(row== 1 && col==1){
		 	return 1;
		 }
		 int firstPath=0;
		 if(row>1){
		 	firstPath=countUniquePaths(row-1, col);
		 }
		 int secondPath=0;
		 if(col>1){
		 	secondPath=countUniquePaths(row, col-1);
		 }
		 
		 return firstPath+secondPath;
	}

	public static int ninjaTraining(int[][] trainning, int day, int activity, int lastActivity){ // very very important question for visualizing how recursion works

		if(day==trainning.length){
			return 0;
		}
		if(activity==trainning[0].length){
			return ninjaTraining(trainning, day + 1, 0, lastActivity); // if return 0, recursion stops right here and does not proceed furthur to next day
		}
		int sum1=0;
		if(activity != lastActivity){
			sum1=trainning[day][activity]+ninjaTraining(trainning, day+1, activity, activity); // first value will be generated only after the smallest subproblem is solved
		}                                                  /// when we change day, in that case we need to update current day activity in next subproblem arg
		
		int sum2=0+ninjaTraining(trainning, day, activity+1, lastActivity); // or a base condition has been hit  /// when we switch activity then we need not bother 
		int sol= Math.max(sum1, sum2);         
		return sol;

	}

	public static int houseRobber(int[] arr, int i, int[] mem){

		if(i>=arr.length){
			return 0;
		}
		if(mem[i]!=0){
			return mem[i];
		}
		int sum1=arr[i]+houseRobber(arr, i+2, mem);
			
		int sum2=houseRobber(arr, i+1, mem);
		if(i==0){
			int sum3=sum1=arr[0];
			int sum4=sum1-arr[arr.length-1];
			sum1=Math.max(sum3, sum4);
		}
		return mem[i]=Math.max(sum1, sum2);
		
	}

	public static int maximumNonAdjSum(int[] arr, int i, int[] mem){
		if(i>=arr.length){
			return 0;
		}
		if(mem[i]!=0){
			return mem[i];
		}
		int sum1=arr[i]+maximumNonAdjSum(arr, i+2, mem);
			
		int sum2=maximumNonAdjSum(arr, i+1, mem);
		return mem[i]=Math.max(sum1, sum2);
		
	}	

	public static int frogJumpKSteps(int n, int[] arr, int[] dp, int k){
		if(n==0){
			return 0;
		}

		if(dp[n]!=0){
			return dp[n];
		}

		int energyLost=Integer.MAX_VALUE;

		for(int i=1; i<=k; i++){
			int leap=0;
			if(n>=k){
				leap=frogJump(n-i, arr, dp)+Math.abs(arr[n]-arr[n-i]);
			}
			energyLost=Math.min(energyLost, leap);
		}
	
		dp[n]=energyLost;
		return energyLost;
	}


	public static int frogJump(int n, int[] arr, int[] dp){
		if(n==0){
			return 0;
		}

		if(dp[n]!=0){
			return dp[n];
		}


		int first=frogJump(n-1, arr, dp)+Math.abs(arr[n]-arr[n-1]);
		int second=Integer.MAX_VALUE;
		if(n>=2){
			second=frogJump(n-2, arr, dp)+Math.abs(arr[n]-arr[n-2]);
		}

		int value=Math.min(first, second);
		dp[n]=value;
		
		return value;
	}
	
	/*

	public static int fibonacciDP(int n, List<Integer> list){
		
		if(n<=1){
			list.add(n);
			//System.out.println(list);
			return n;
		}
		if(list.size()>n){
			return list.get(n);
		}
		list.add(fibonacciDP(n-2, list)+fibonacciDP(n-1, list));
		
		return list.get(list.size()-1);
	}
	*/
	
	public static int countStairSteps(int n){
		if(n==0){
			return 1;
		}
		int count=0;
		if(n>0){       // in recursion, all subproblem not falling into if statement, wont enter if block(these subproblems wont return the return type if not handled wisely),
			int a=countStairSteps(n-1);  // hence default instruction/return type should be provided  
			int b=countStairSteps(n-2);
			count=a+b;
		}
		return count; // for such problemss such that it does not affect the overall result. (subproblems with n<=0) will return 0, not affecting the overall result
	}

	public static int fibonacciDP(int n, List<Integer> list) {
    	if (n <= 1) return n;              // don't touch the list here
    	if (list.size() > n) return list.get(n);  // already computed
    	int result = fibonacciDP(n - 1, list) + fibonacciDP(n - 2, list);
    	list.add(result);
    	return result;
	}

	
}


