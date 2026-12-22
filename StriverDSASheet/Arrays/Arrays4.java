import java.util.*;

class Arrays4{
	public static void main(String[] args){
		//System.out.println(Arrays.toString(longestSubarrayWithSum(new int[]{1,2,3,1,1,1,1,1,1,1}, 5 )));
		//System.out.println(Arrays.toString(sort012s(new int[]{2,1,0,0,0,1,2,0,0,0,1,1,2})));
		System.out.println(majorityElements(new int[]{1,2,2,1,0,0})); //1,2,2,1,0,0,0,1,2,0,0,0,1,1,2
	}

	public static int majorityElements(int[] arr){
		int majority=arr[0];
		int count=1;
		for(int i=1; i<arr.length; i++){
			if(count==0){
				majority=arr[i];
			}
			if(arr[i]!=majority){
				--count;
			}else{
				++count;
			}
			//System.out.println(majority);
			
		}
		if(count==0){
			majority=-1;
		}
		return majority;
	}


	public static int[] sort012s(int[] arr){
		int zeros=-1;
		int ones=-1;
		int twos=-1;
		for(int i=0; i<arr.length; i++){

			if(arr[i]==0){
				arr[++zeros]=0;
				fill(arr, ++ones, 1);
				fill(arr, ++twos, 2);
			}else if(arr[i]==1){
				arr[++ones]=1;
				fill(arr, ++twos, 2);
			}else{
				arr[++twos]=2;
			}
		}
		return arr;
	}

	private static void fill(int[] arr, int k, int m){
		arr[k]=m;
	}


	public static int[] longestSubarrayWithSum(int[] arr, int k){
		int[] gSubarr=new int[2];
		int[] lSubarr=new int[2];
		int gLen=0;


		for(int i=0; i<arr.length; i++){
			int sum=0;
			for(int j=i; j<arr.length; j++){
				sum+=arr[j];
				if(sum==k){

					if((j-i+1)>gLen){
						gSubarr[0]=i;
						gSubarr[1]=j;
						gLen=j-i+1;
					}
					System.out.println(i +":"+j+":"+gLen);
				}else if(sum>k){
					break;
				}
				
			}
		}
		return gSubarr;
	}
}