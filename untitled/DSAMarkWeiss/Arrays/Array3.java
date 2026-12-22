class Array3{
	public static void main(String[] args){
		//System.out.println(missingNumber2(new int[]{4,2,3,5}));
		//System.out.println(maximumConsecutiveOnes(new int[]{1,1,1,1,1,2,3,4,2,1,1,1,1,0,0,0,1}));
		System.out.println(numberThatAppearsOnce(new int[]{1,2,3,4,5,0,0,1,2,3,4,5,6}));

	}


	public static int numberThatAppearsOnce(int[] arr){
		int count=0; 
		int index=-1;
		for(int i=0; i<arr.length; i++){
			count=0;
			for(int j=0; j<arr.length; j++){
				if(arr[i]==arr[j]){
					count++;
					index=arr[j];
				}				
			}
			if(count==1){
				return index;
			}
		}
		return -1;
	}

	public static int maximumConsecutiveOnes(int[] arr){
		int maxConsecutives=0;
		int localConsecutives=0;
		for(int i=0; i<arr.length; i++){
			if(arr[i]==1){
				localConsecutives++;
			}else if(i==arr.length || i<arr.length){      // if 0's continuity is broken, take a note as any continuity can be 
				if(localConsecutives>maxConsecutives){    // the solution.
					maxConsecutives=localConsecutives;
					localConsecutives=0;
				}
			}
		}
		return maxConsecutives;
	}

	public static int missingNumber2(int[] arr){
		int n=arr.length+1;
		int sum=(n*(n+1))/2;
		int total=0;
		for(int i=0; i<arr.length; i++){
			total+=arr[i];
		}
		return sum-total;
	}

	public static int missingNumber(int[] arr){
		boolean flag;
		for(int key=1; key<=arr.length+1; key++){
			flag=false;
			for(int i=0; i<arr.length; i++){
				if(arr[i]==key){
					flag=true;
					break;
				}else if(i==arr.length-1 && flag==false){
					return key;
				}
			}
		}
		return -1;
	}
}
