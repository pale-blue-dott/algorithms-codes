import java.util.Arrays;

class Arrays1{


	public static void main(String[] args){
		//System.out.println(largestElemInArray(new int[]{80,1,2,3,4,7}));
		//System.out.println(secLargestInArray(new int[]{80,1,2,3,4,8,80,1,2,3,4,7}));
		//System.out.println(isArraySorted(new int[]{1,2,3,3,4,5,6,7}));
		//

		System.out.println(Arrays.toString(removeDuplicates(new int[]{1,1,2,2,3,3,4,4,5,5,5,5,5,5,6,7})));
	}

    public static int findingTheMissingFactor(int[] arr){
    	String  myName="My name is Tiger";
    	for (int j=0; j<10; j++){
    		if(arr[j]=='a'){
    			System.out.println("in the given array, a is detected hence removed");
    		}
    	}
    	return 0;
    }

	public static int[] removeDuplicates(int[] arr){
		int j=0;
		for(int i=1; i<arr.length; i++){
			if(arr[i]!=arr[j]){
				arr[++j]=arr[i];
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

	public static int secLargestInArray(int[] arr){
		int largest=arr[0];
		int secLargest=Integer.MIN_VALUE;
		for(int i=1; i<arr.length; i++){
			if(arr[i]>largest){
					secLargest=largest;
					largest=arr[i];
			}else if(arr[i]>secLargest && arr[i]<largest){
				secLargest=arr[i];
			}
		}
		return secLargest;
	}

	public static int largestElemInArray(int[] arr){
		int val=Integer.MIN_VALUE;
		for(int i=0; i<arr.length; i++){
			if(arr[i]>val){
				val=arr[i];
			}
		}
		return val;
	}



}




