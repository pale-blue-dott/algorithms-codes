import java.util.Arrays;

class RecursiveSortings{
	public static void main(String[] args){
		System.out.println(Arrays.toString(mergeSort(new int[] {3,2,1,5,6, 80, 870, 90, 80, 97,96, 0}, 0, 11)));
	}

	
	

	public static int[] mergeSort(int[] arr, int start, int end){
		if(start==end){
			return new int[] {arr[start]};
		}
		int[] left=mergeSort(arr, start, (start+end)/2);     //subproblem start getting solved only after the base problem 
		int[] right=mergeSort(arr, ((start+end)/2)+1, end);  //  has been solved and control never shift to solved subproblems again.
		int[] temp=new int[left.length+right.length];
		int i=0; int j=0; int k=0;
		while(i<left.length && j<right.length){
			if(left[i]<right[j]){
				temp[k++]=left[i++];
			}else{
				temp[k++]=right[j++];
			}
		}
		while(i<left.length){
			temp[k++]=left[i++];
		}
		while(j<right.length){
			temp[k++]=right[j++];
		}
		return temp;

	}
	
}