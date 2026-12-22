import java.util.Arrays;

class TwoSumProblems{
	public static void main(String[] args){
		System.out.println(twoSum2(new int[]{1,2,3,4,5}, 7));
	}

	public static boolean twoSum2(int[] arr, int sum){
		Arrays.sort(arr);
		int i=0; int j=arr.length-1;
		while(true && i<arr.length){
			if(arr[i]+arr[j]==sum){
				return true;
			}else if((arr[i]+arr[j])<sum){
				i++;
			}else if(arr[i]+arr[j]>sum){
				j--;
			}else{  // while using loops especially, the conditions that may arise exceptions must be handled before anything 
				break;
			}
		}
		return false;
	}

	public static boolean twoSum(int[] arr, int sum){
		boolean flag=false;
		for(int i=0; i<arr.length; i++){
			for(int j=i+1; j<arr.length; j++){
				if(arr[i]+arr[j]==sum){
					return true;
				}
			}
		}
		return flag;
	}
}