class DpProblems8To{
	public static void main(String[] args){
		//System.out.println(uniquePaths(new int[][]{{1,2,3},{4,5,6}, {7,8,9}}, 0, 0));
		//System.out.println(mazeObstacles(0, 0, new int[][]{{1,2,3},{4,-1,6}, {7,8,9}}));
		//System.out.println(minSumPath(0,0,new int[][] {{5,1,1},{0,5,2}}));
		//System.out.println(minimumPathSum(0,0, new int[][]{{0,},{1,2},{3,4,5},{6,7,8}}));
		//System.out.println(minimumPathSum2(0,0, new int[][] {{5,1,1},{0,5,80}}));
		System.out.println(getMaxPathSum(0,0,new int[][]{{1,2,10,4},{100,3,2,1},{1,1,20,2},{1,2,2,1}}));

	}

	public static int getMaxPathSum(int row, int col, int[][] maze){
		int sum=Integer.MIN_VALUE; int down=Integer.MIN_VALUE; int leftD=Integer.MIN_VALUE; int rightD=Integer.MIN_VALUE;
		int ans=0;
		if(row==maze.length-1){
			return maze[row][col];
		}
		if(row==0){
			for(int i=0; i<maze[0].length; i++){
				down=maze[0][i]+getMaxPathSum(row+1, col, maze);
				leftD=maze[0][i]+getMaxPathSum(row+1, col-1, maze);
				rightD=maze[0][i]+getMaxPathSum(row+1, col+1, maze);
				ans=Math.max(down,leftD);
				if(ans>rightD){
					sum=Math.max(sum,ans);
				}else{
					sum=Math.max(sum,rightD);
				}
			}
		}
		if(col>0 && row<maze.length-1){
			leftD=maze[row][col]+getMaxPathSum(row+1, col-1, maze);
		}
		//System.out.println(sum);
		if(col<maze[row].length-1 && row<maze.length-1){
			rightD=maze[row][col]+getMaxPathSum(row+1, col+1, maze);
		}
		if(row<maze.length-1){
			down=maze[row][col]+getMaxPathSum(row+1, col, maze);
		}
		return sum;

		
	}

	public static int minimumPathSum(int row, int col, int[][] triangle){
		int smallest=Integer.MAX_VALUE;
		if(row==triangle.length-1){
			for(int i=0; i<triangle[triangle.length-1].length; i++){
				if(smallest>triangle[triangle.length-1][i]){
					smallest=triangle[triangle.length-1][i];
				}
			}
			return smallest;
		}
		int sum=Integer.MAX_VALUE;
		int step1=0; int step2=0;					 // 2-> hence we define those variable before the if() condition
		if(row<triangle[row].length){				 //     that will be updated inside the if(){ ... } but will be used outside if(){ ... }
			step1=triangle[row][col]+minimumPathSum(row+1, col, triangle);     //1-> variables defined inside if condition
			step2=triangle[row][col]+minimumPathSum(row+1, col+1, triangle);	//    are not available outside if the condition
		}
		sum=Math.min(sum,Math.min(step1,step2));
		return sum;

	}

	public static int minSumPath(int row, int col, int[][]maze){
		int sum=Integer.MAX_VALUE;
		if(row==maze.length-1 && col==maze[row].length-1){
			return maze[row][col];
		}
		int val1=Integer.MAX_VALUE; int val2=Integer.MAX_VALUE;
		if(col<maze[row].length-1){
			val1=maze[row][col]+minSumPath(row, col+1, maze);
		}
		if(row<maze.length-1){
			val2=maze[row][col]+minSumPath(row+1, col, maze);
		}
		int sum1=Math.min(val1,val2);
		sum=Math.min(sum,sum1);
		return sum;
	}

	public static int mazeObstacles(int n, int m, int[][] maze){
		if(n==maze.length-1 && m==maze[n].length-1){
			return 1;
		}
		if(maze[n][m]!=-1){
			int down=0;
			int right=0;
			if(n<maze.length-1){
				 down=mazeObstacles(n+1, m, maze);
			}
			if(m<maze[n].length-1){
				 right=mazeObstacles(n, m+1, maze);
			}
			return right+down;
		}
		return 0;  // 1-> if(maze[x][y]==-1) can access this statement, since it is return statement,
		           // 2-> not furthur subproblems will be instantiated from here, and value 0 doesn't affect overall solution  
	}

	public static int uniquePaths(int[][] maze, int row, int col){
		if(row==maze.length-1 && col==maze[row].length-1){
			return 1;
		}
		int down=0;             // 4-> hence, we initiate the value for both subproblem so that either or both value can be replaced for each subproblem
		int right=0;
		if(row<maze.length-1){   // 1-> some subproblems will decompose into down subproblem only
			down=uniquePaths(maze, row+1, col);
		}
		if(col<maze[row].length-1){  // 2-> some subproblems will decompose into right subproblem only
			right=uniquePaths(maze, row, col+1);
		}
		return down+right;     // 3-> we need value of both down and right subproblems to have solution
	}

}