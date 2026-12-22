import java.util.Arrays;

class Array{
	public static void main(String[] args){
		//System.out.println(largestElement(new int[] {233,45,1,76,8,9,236,12,101}));
		//System.out.println(secondLargest(new int[] {2333,45,1,76,8,9,236,12,101}));
		//System.out.println(isArraySorted(new int[] {1,2,3,4,5,3}));
		//System.out.println(Arrays.toString(removeDuplicatesFromSortedArray(new int[] {1,1,1,1,2,2,2,2,3,3,4,5,5})));
		swapArrByone(new int[] {1,2,3,4,5,6});

	}

	public static void swapArrByone(int[] arr){
		int save=arr[arr.length];

		for(int i=arr.length-1; i>0; i--){
			int temp=arr[i-1];
			System.out.println(save + " "+temp);
			arr[i-1]=save;
			save=temp;
		}
		System.out.println(Arrays.toString(arr));
	}

	public static int[] removeDuplicatesFromSortedArray(int[] arr){
		int i=0;
		for(int j=1; j<arr.length; j++){
			if(arr[i]!=arr[j]){
				arr[i+1]=arr[j];
				i++;
			}
		}
		return arr;
	}

	public static boolean isArraySorted(int[] arr){
		for(int i=0; i<arr.length-1; i++){
			if(arr[i]>arr[i+1]){
				return false;
			}
		}
		return true;
	}

	public static int secondLargest(int[] arr){
		int largest=arr[0], secondLargest=arr[0];
		for(int i=1; i<arr.length; i++){
			if(arr[i]>largest){
				secondLargest=largest;
				largest=arr[i];
			}else if(arr[i]>secondLargest){
				secondLargest=arr[i];
			}
		}
		return secondLargest;
	}

	public static int largestElement(int[] arr){
		int largest=arr[0];
		for(int i=1; i<arr.length; i++){
			if(arr[i]>largest){
				largest=arr[i];
			}
		}
		return largest;
	}

	
}