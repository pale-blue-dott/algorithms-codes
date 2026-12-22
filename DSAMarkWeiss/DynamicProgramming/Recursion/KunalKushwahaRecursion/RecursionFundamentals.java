
import java.util.Arrays;

class RecursionFundamentals{
	public static void main(String[] args){
		//triangle2(5,5);
		//lateTriangle(3,0, 0);
		int[] array=new int[] {3,2,1,7,9,8,2,5};
		//bubbleSort(array, 0, 2);     //solve this problem
		//selectionSort(array, 0, 6, 0);
		//System.out.println(Arrays.toString(array));

		
	}

	

	public static void selectionSort(int[] arr, int i, int j, int largest){
		if(j==0){
			return;
		}
		if(i>j){
			swap(arr, largest, j);
			selectionSort(arr, 0, j-1, largest);
		}else if(i<=j){
			if(arr[i]>arr[largest]){
				largest=i;
			}
			selectionSort(arr, i+1, j, largest);
		}
	}

	public static void bubbleSort(int[] arr, int index, int current){
		if(current==0){
			return;
		}

		if(index==current){
			bubbleSort(arr, 0, current-1);
		}
		if(arr[index]>arr[index+1]){
			swap(arr, index, index+1);
			
		}
		bubbleSort(arr, index+1, current);

	}

	private static void swap(int[] arr, int i, int j ){
		int temp=arr[i];
		arr[i]=arr[j];
		arr[j]=temp;
	}

	public static void lateTriangle(int row, int col, int count){ //*** Very Very Very Important
		if(col==row && col!=0){      // probelm->subproblem, after subproblem is resolved subproblem->problem
			return;                  // no matter what, after a subproblem is solved, it will always move toward problem that called it.
		}else if(row==0 && col==0){
			System.out.print(row+","+col+"-->");
			return;
		}
		//System.out.print(count);
		lateTriangle(row, col+1, count+1); //3. control was moving towards main problem, after striking return in base problem
		System.out.print(count);    // 1.understanding where the control of execution in every subproblem was, ...
		if(row!=0 && col==0){       // before entering its subsequent subproblem is essence of recursion.  4. but another recursion started as control came into case (row!=0 && col==0)
			System.out.println();  
			lateTriangle(row-1,0, count+1); // 2.this recursion took place while control was returning toward main problem after hitting(one of)base condition.
			System.out.print(row+","+col+"-->");
		}
	}

	public static void triangle2(int row, int col){
		if(row==0 && col==0){
			System.out.println();
			return;
		}else if(col==0){
			System.out.println();
			triangle2(row-1, row-1);
		}else{                     //else condition is must because, after executing the base condition and returning,
			System.out.print("*"); // control shifts to subproblem just before base problem, and statement after subproblem
			triangle2(row, col-1);  // function call will start execute i.e. line no 16, if else is omitted
		}
			
		//return;
	}

	public static void triangle1(int n){
		if(n==0){
			return;
		}
		printTriangle(n);
		triangle1(n-1);
	}

	private static void printTriangle(int n){
		if(n==0){
			System.out.println();
			return;
		}
		System.out.print("*");
		printTriangle(n-1);
	}
}