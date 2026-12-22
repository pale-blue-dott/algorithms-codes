import java.util.*;
import java.util.Arrays;


class Arrays1{
	public static void main(String[] args){
		//System.out.println(largestElem(new int[]{8,1,2,3}));
		//System.out.println(secondLargest(new int[]{9,9,9,9,9,1,2,3}));
		//System.out.println(isArraySorted(new int[]{1,2,3,4,5,4}));
		//System.out.println(Arrays.toString(removeDuplicatesFromArray(new int[]{0,1,2,3,4,4,4,5})));
		System.out.println(Arrays.toString(removeDuplicatesFromArray2(new int[]{0,1,2,3,4,4,4,5,6})));

	}

	public static int[] removeDuplicatesFromArray2(int[] arr){
		int pointer=0;
		for(int i=1; i<arr.length; i++){
			if(arr[i]!=arr[pointer]){
				arr[++pointer]=arr[i];
			}
		}
		return arr;
	}

	public static int[] removeDuplicatesFromArray(int[] arr){
		List<Integer> register = new ArrayList<>();
		for(int i=0; i<arr.length; i++){
			if(!register.contains(arr[i])){
				register.add(arr[i]);
			}
		}
		System.out.println(register);
		for(int i=0; i<register.size(); i++){
			arr[i]=register.get(i);
		}

		return arr;
	}

	public static boolean isArraySorted(int[] arr){
		int checker=arr[0];
		for(int i=1; i<arr.length; i++){
			if(checker>arr[i]){
				return false;
			}
			checker=arr[i];
		}
		return true;
	}

	public static int secondLargest(int[] arr){
		int secLargest=Integer.MIN_VALUE;;
		int largest=arr[0];

		for(int i=0; i<arr.length; i++){
			if(arr[i]>largest){
				secLargest=largest;
				largest=arr[i];
			}else if(arr[i]>secLargest && arr[i]<largest){
				secLargest=arr[i];
			}
		}
		return secLargest;
	}

	public static int largestElem(int[] arr){
		int largest=0;
		for(int i=0; i<arr.length; i++){
			if(arr[i]>arr[largest]){
				largest=i;
			}
		}
		return arr[largest];
	}
}