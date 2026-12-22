class StriverSubsetDp{
	public static void main(String[] args){
		//System.out.println(subseqEqualsK(new int[]{1,2,3,4}, 0, 5));
		System.out.println(canPartitionSubsetsEqually(new int[]{2,3,3,3,4,5}, 20 , 0));

		
	}

	public static int partitionSubsetWithLeastDiff(int[] arr, int i){
		int value=0;
		for(int j: arr){
			sum+=j;
		}
		value=sum;
		if(canPartitionSubsetsEqually(arr, 0, value)){
			return 0;
		}


	}


	public static int minsubsetPartition(int[] arr, int i, int k){
		if(i>=arr.length){
			return 0;
		}
		int s1=arr[i]+minsubsetPartition(arr. i+1, k-arr[i]);
		int s2=0;
	}

	public static boolean canPartitionSubsetsEqually(int[] arr, int k, int i){
		int n=k/2;
		if(n%2!=0){
			return false;
		}
		return subseqEqualsK(arr, n, 0);		
	}


	public static boolean subseqEqualsK(int[] arr, int i,  int k){
		if(k==0){
			return true;
		}
		if(i==arr.length){
			return false;
		}
		if(k<0){
			return false;
		}	
		boolean takeIt=subseqEqualsK(arr, i+1, k-arr[i]);
		boolean dontTakeIt=subseqEqualsK(arr, i+1, k);
		if(takeIt || dontTakeIt){
			return true;
		}
		return false;
	}



}