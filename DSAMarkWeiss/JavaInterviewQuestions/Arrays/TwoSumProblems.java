import java.util.Arrays;

class TwoSumProblems{
	public static void main(String[] args){
		System.out.println(Arrays.toString(twoSum21(new int[]{1,3,4,5,6,7,8}, 15)));
	}

	public static boolean twoSum(int[] arr, int k){
		for(int i=0; i<arr.length; i++){
			int key=k-arr[i];
			for(int j=i+1; j<arr.length; j++){
				if(arr[j]==key){
					return true;
				}
			}
		}
		return false;
	}

	public static int[] twoSum21(int[] arr, int k){
		Arrays.sort(arr);
		int i=0; int j=arr.length-1;
		int sum=arr[i]+arr[j];
		while(i<k){
			if(sum==k){
				return new int[]{i,j};
			}else if(sum<k){
				sum=sum-arr[i]+arr[++i];
			}else{
				sum=sum-arr[j]+arr[--j];
			}
		}
		return new int[]{-1,-1};

	}

	public static int[] twoSum2(int[] arr, int k){
		for(int i=0; i<arr.length; i++){
			int key=k-arr[i];
			for(int j=i+1; j<arr.length; j++){
				if(arr[j]==key){
					return new int[]{i,j};
				}
			}
		}
		return new int[]{-1,-1};
	}
}