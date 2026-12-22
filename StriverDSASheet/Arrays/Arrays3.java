import java.util.*;


class Arrays3{
	public static void main(String[] args){
		//System.out.println(findMissingNumber(new int[]{1,2,4,3}));
		//System.out.println(maximumConsecutiveOnes(new int[]{1,1,1,2,4,3,1,1,1,1,1,1,6,5,32,11,124,1,1,1,1,1,1,1}));
		//System.out.println(noThatAppearsOnce(new int[]{1,0,1,2,3,0,2,3,4}));
		//System.out.println(noThatAppearsOnce(new int[]{5,5,2}));

	}

	public static int noThatAppearsOnce(int[] arr){
		List<Integer> list=new ArrayList<>();
		for(int i=0; i<arr.length-1; i++){
			boolean found=false;
			if(list.contains(arr[i])){
				continue;
			}
			for(int j=i+1; j<arr.length; j++){
				if(arr[i]==arr[j]){
					list.add(arr[i]);
					found=true;
					break;
				}
			}
			if(found==false){
				return arr[i];
			}
		}
		if(!list.contains(arr[arr.length-1])){
			return arr[arr.length-1];
		}
		return -1;
	}

	public static int maximumConsecutiveOnes(int[] arr){
		int maxGCount=0;
		int maxLCount=1;
		for(int i=1; i<arr.length; i++){
			if(arr[i]==1 && arr[i]==arr[i-1]){
				++maxLCount;
			}
			if(arr[i]!=1){
				maxGCount=Math.max(maxGCount, maxLCount);
				maxLCount=1;
			}

		}
		return Math.max(maxGCount, maxLCount);
	}

	public static int findMissingNumber(int[] arr){
		for(int i=1; i<arr.length+2; i++){
			boolean found=false;
			for(int j=0; j<arr.length; j++){
				if(arr[j]==i){
					found=true;
					break;
				}
				if(j==arr.length-1 && found==false){
					return i;
				}
				if(j==arr.length-1 && arr[j]!=i){
					return i;
				}
			}
			
		}
		return -1;
	}
}
