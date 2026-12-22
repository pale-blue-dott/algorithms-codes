import java.util.Arrays;


class Arrays4{
	public static void main(String[] args){
		System.out.println(Arrays.toString(longestSubarrayWithSumK2(new int[]{1,2,3,4,5,6,7}, 7)));
	}

	public static int[] longestSubarrayWithSumK2(int[] arr, int k){
		int sum=0;
		for(int i=0; i<arr.length; i++){
			sum+=arr[i];
		}

		int i=0; int j=arr.length-1;
		while(sum>k){
			sum-=sum[j--];
			
		}
	}

	public static int[] longestSubarrayWithSumK(int[] arr, int k){
		int lSoFar=0;
		int start=0;
		int end=0;

		for(int i=0; i<arr.length; i++){
			int sum=0;
			for(int j=i; j<arr.length; j++){
				sum+=arr[j];
				if(sum==k && (j-i+1)>lSoFar){
					lSoFar=j-1+1;
					start=i; end=j;
				}else if(sum>k){
					break;
				}
			}
		}
		return new int[]{start,end};
	}
}