import java.util.Arrays;

class SubArrayWithSumK{
	public static void main(String[] args){
		System.out.println(Arrays.toString(longestSubArrayWithSumK2(new int[] {1,2,3,4,4,7,7,8,9}, 14)));

	}

	public static int[] longestSubArrayWithSumK2(int[] arr, int k){
		int j=0;
		int i=0;
		int[] sol={0,0};
		int sum=0;
		while(j<arr.length && i<=j){
			sum+=arr[j];
			if(sum>k){
				sum-=arr[i];
				i++;
			}else if(sum==k){
				if((j-i+1)>(sol[1]-sol[0])){
					sol[0]=i;
					sol[1]=j;
					j++;
				}
			}else{
				//sum+=arr[j];
				j++;
			}

		}
		return sol;
	}

	public static int[] longestSubArrayWithSumK(int[] arr, int n){
		int[] subArray={0,0,0};
		int sum=0;
		for(int i=0; i<arr.length; i++){       // introduce nested loop, first loop picks the starting point of solution array
			sum=0;
			for(int j=i; j<arr.length; j++){   // nested array counts the sum so far
				sum+=arr[j];
				if(sum==n){                    // if sum==n && length of (j-i)>solArray[1]-solArray[1], update the solArray 
					if((subArray[1]-subArray[0])<(j-i)){
						subArray[0]=i;
						subArray[1]=j;
						subArray[2]=j-i+1;
					}
				}else if(sum>n){
					break;
				}
			}
		}
		return subArray;
	}
}