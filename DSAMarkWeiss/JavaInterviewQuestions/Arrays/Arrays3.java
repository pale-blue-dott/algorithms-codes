import java.util.*;

class Arrays3{
	public static void main(String[] args){
		//System.out.println(findMissingNumber(new int[]{1,2,4,5}));
		//System.out.println(maximumConsecutiveOnes2(new int[]{1,1,1,0,1,1,1,0,1,1,1,1}));
		System.out.println(numberThatAppearsOnce2(new int[] {1,2,3,4,1,3,4,5,5}));
		
	}

	public static int numberThatAppearsOnce2(int[] arr){
		HashMap<Integer, Integer> map=new HashMap<>();
		for(int elem:arr){
			map.put(elem,0);
		}
		for(int i=0; i<arr.length; i++){
			int val=map.get(arr[i]);
			map.put(arr[i],++val);
		}
		for(int x:map.keySet()){
			if(map.get(x)==1){
				return x;
			}
		}
		return -1;

	}

	public static int numberThatAppearsOnce(int[] arr){
		for(int elem:arr){
			int count=0;
			for(int nElem:arr){
				if(elem==nElem){
					++count;
					if(count==2){
						break;
					}
				}
			}
			if(count==1){
				return elem;	
			}
			
		}
		return -1;
	}

	public static int maximumConsecutiveOnes2(int[] arr){
		int maxOne=0;
		int maxHigh=0;
		for(int i=0; i<arr.length; i++){
			if(arr[i]==1){
				++maxOne;
				if(maxOne>maxHigh){
					maxHigh=maxOne;
				}
			}else{
				maxOne=0;
			}
			
		}
		return maxHigh;
	}

	public static int maximumConsecutiveOnes(int[] arr){
		int maxOne=1;
		int maxHigh=0;
		for(int i=1; i<arr.length; i++){
			if(arr[i]==arr[i-1] && arr[i]==1){
				++maxOne;
				if(maxOne>maxHigh){
					maxHigh=maxOne;
				}
			}else{
				maxOne=1;
			}
		}
		return maxHigh;
	}

	public static int findMissingNumber(int[] arr){
		//always look for the exceptional cases, where i my approch would fail.
		
		for(int i=1; i<=arr.length+1; i++){
			if(i==arr.length+1){
				return i;
			}
			for(int j=0; j<arr.length; j++){
				if(i==arr[j]){
					break;
				}
				else if(j==arr.length-1){
					return i;
				}

			}

		}
		return -1;
	}
}