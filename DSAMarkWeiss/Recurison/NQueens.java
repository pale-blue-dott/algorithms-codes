import java.util.*;

class NQueens{
	public static void main(String[] args){
		int[][] board = new int[4][4];
		showChessBoard(nQueens(board, 0, 0));
	}


	public static int[][] nQueens(int[][] board, int i, int j){    
		if(i==board.length){
			return board;
		}
		for(int k=0; k<board[i].length; k++){
			if(!attack(board, i, k)){
				board[i][k]=1; // if current row contains non attacking position, mark the posi with 1(update the board)
				int[][] result=nQueens(board, i+1, 0); // will return null if no non attacking posi exists in (i+1)th row, updated posi with 1 otherwise
				if(result!=null){  
					return result;
				}
				board[i][k]=0; // if next row/subproblem returned null, unmark the board from the current loop
			}	
		}
		return null; // if entire loop ends without getting any non attacking posi, return null 
	}

	
/*
	public static boolean attack(int[][] board, int i, int j){
		if(i<0 || j<0 || j >= board[0].length){
			return false;
		}
		if(board[i][j]==1){
			return true;
		}
		boolean up=attack(board, i-1, j);
		boolean lDiag=attack(board, i-1, j-1);
		boolean rDiag=attack(board, i-1, j+1);

		if(up || lDiag || rDiag){
			return true;
		}
		return false;
	}
	*/

	public static boolean attack(int[][] board, int i, int j) {
    	// Check vertically upward
    	for(int r = i-1; r >= 0; r--) {
        	if(board[r][j] == 1)
            	return true;
    	}
    	// Check upper-left diagonal
    	for(int r = i-1, c = j-1; r >= 0 && c >= 0; r--, c--) {
        	if(board[r][c] == 1)
            	return true;
    	}
    	// Check upper-right diagonal
    	for(int r = i-1, c = j+1; r >= 0 && c < board[0].length; r--, c++) {
        	if(board[r][c] == 1)
            	return true;
 	   }
    	return false;
	}

	public static void showChessBoard(int[][] board){
		for(int[] row: board){
			System.out.println(Arrays.toString(row));
		}
	} 

}